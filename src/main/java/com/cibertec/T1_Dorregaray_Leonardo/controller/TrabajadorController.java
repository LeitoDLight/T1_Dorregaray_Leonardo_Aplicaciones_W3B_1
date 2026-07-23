package com.cibertec.T1_Dorregaray_Leonardo.controller;

import com.cibertec.T1_Dorregaray_Leonardo.model.Trabajador;
import com.cibertec.T1_Dorregaray_Leonardo.service.ITrabajadorService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/trabajadores")
public class TrabajadorController {

    private final ITrabajadorService trabajadorService;

    public TrabajadorController(ITrabajadorService trabajadorService) {
        this.trabajadorService = trabajadorService;
    }

    @GetMapping
    public String listado(@RequestParam(required = false) String texto, Model model) {
        model.addAttribute("trabajadores", trabajadorService.buscar(texto));
        model.addAttribute("texto", texto);
        return "listadoApellido";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("trabajador", new Trabajador());
        return "registroApellido";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("trabajador", trabajadorService.buscarPorId(id).orElse(new Trabajador()));
        return "registroApellido";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("trabajador") Trabajador trabajador,
                          BindingResult bindingResult,
                          RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "registroApellido";
        }
        boolean esNuevo = trabajador.getId() == null;
        trabajadorService.guardar(trabajador);
        redirectAttributes.addFlashAttribute("mensajeExito",
                esNuevo ? "Trabajador registrado correctamente." : "Trabajador actualizado correctamente.");
        return "redirect:/trabajadores";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        trabajadorService.eliminar(id);
        redirectAttributes.addFlashAttribute("mensajeExito", "Trabajador eliminado correctamente.");
        return "redirect:/trabajadores";
    }
}