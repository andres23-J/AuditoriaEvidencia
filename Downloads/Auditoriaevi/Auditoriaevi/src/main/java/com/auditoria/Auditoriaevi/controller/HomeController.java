package com.auditoria.Auditoriaevi.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.auditoria.Auditoriaevi.model.Usuario;
import com.auditoria.Auditoriaevi.model.Auditoria;
import com.auditoria.Auditoriaevi.repository.UsuarioRepository;
import com.auditoria.Auditoriaevi.repository.AuditoriaRepository;

@Controller
public class HomeController {

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Autowired
    private AuditoriaRepository auditoriaRepo;

    @GetMapping("/registro")
    public String registro(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "registro";
    }

    @PostMapping("/guardarUsuario")
    public String guardarUsuario(@ModelAttribute Usuario usuario, RedirectAttributes redirectAttributes, Model model) {
        if (usuario.getUsername() == null || usuario.getUsername().isBlank()) {
            model.addAttribute("errorMessage", "Debe ingresar un usuario válido.");
            model.addAttribute("usuario", usuario);
            return "registro";
        }

        if (usuarioRepo.findByUsername(usuario.getUsername()).isPresent()) {
            model.addAttribute("errorMessage", "El nombre de usuario ya existe.");
            model.addAttribute("usuario", usuario);
            return "registro";
        }

        usuarioRepo.save(usuario);
        redirectAttributes.addFlashAttribute("successMessage", "Usuario registrado correctamente. Ahora puede iniciar sesión.");
        return "redirect:/";
    }

    @PostMapping("/login")
    public String login(@RequestParam("username") String username,
                        @RequestParam("password") String password,
                        RedirectAttributes redirectAttributes,
                        HttpSession session) {
        Usuario usuario = usuarioRepo.findByUsername(username).orElse(null);
        if (usuario != null && usuario.getPassword() != null && usuario.getPassword().equals(password)) {
            session.setAttribute("loggedUser", username);
            return "redirect:/auditoria";
        }
        redirectAttributes.addFlashAttribute("errorMessage", "Usuario o contraseña incorrectos.");
        return "redirect:/";
    }

    @GetMapping("/auditoria")
    public String auditoria(HttpSession session, Model model, RedirectAttributes redirectAttributes) {
        String loggedUser = (String) session.getAttribute("loggedUser");
        if (loggedUser == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Debe iniciar sesión para acceder a auditoría.");
            return "redirect:/";
        }
        model.addAttribute("loggedUser", loggedUser);
        model.addAttribute("auditoria", new Auditoria());
        model.addAttribute("listaAuditorias", auditoriaRepo.findAll());
        return "auditoria";
    }

    @PostMapping("/guardarAuditoria")
    public String guardarAuditoria(@ModelAttribute Auditoria auditoria, HttpSession session, RedirectAttributes redirectAttributes) {
        String loggedUser = (String) session.getAttribute("loggedUser");
        if (loggedUser == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Debe iniciar sesión para guardar auditorías.");
            return "redirect:/";
        }
        auditoriaRepo.save(auditoria);
        redirectAttributes.addFlashAttribute("successMessage", "Auditoría guardada correctamente.");
        return "redirect:/auditoria";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, HttpSession session, RedirectAttributes redirectAttributes) {
        String loggedUser = (String) session.getAttribute("loggedUser");
        if (loggedUser == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Debe iniciar sesión para eliminar registros.");
            return "redirect:/";
        }
        auditoriaRepo.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Registro eliminado correctamente.");
        return "redirect:/auditoria";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session, RedirectAttributes redirectAttributes) {
        session.invalidate();
        redirectAttributes.addFlashAttribute("successMessage", "Sesión cerrada correctamente.");
        return "redirect:/";
    }
}
