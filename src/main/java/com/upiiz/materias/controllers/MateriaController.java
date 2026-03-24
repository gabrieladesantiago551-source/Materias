package com.upiiz.materias.controllers;
import com.upiiz.materias.dto.MateriaDTO;
import com.upiiz.materias.services.MateriaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/materias")
public class MateriaController {

    private final MateriaService service;

    public MateriaController(MateriaService service) {
        this.service = service;
    }

    // LISTADO
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("materias", service.listar());
        return "listado";
    }

    // FORMULARIO NUEVA
    @GetMapping("/nueva")
    public String mostrarFormularioNueva(Model model) {
        model.addAttribute("materia", new MateriaDTO());
        return "nueva";
    }

    // GUARDAR
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute MateriaDTO dto) {
        service.crear(dto);
        return "redirect:/materias";
    }

    // EDITAR
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        var materia = service.obtenerPorId(id);

        MateriaDTO dto = new MateriaDTO();
        dto.setNombre(materia.getNombre());
        dto.setCreditos(materia.getCreditos());

        model.addAttribute("id", id);
        model.addAttribute("materia", dto);

        return "editar";
    }

    // ACTUALIZAR
    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Long id, @ModelAttribute MateriaDTO dto) {
        service.actualizar(id, dto);
        return "redirect:/materias";
    }

    // CONFIRMAR ELIMINACIÓN
    @GetMapping("/eliminar/{id}")
    public String confirmarEliminacion(@PathVariable Long id, Model model) {
        model.addAttribute("materia", service.obtenerPorId(id));
        return "eliminar";
    }

    // ELIMINAR
    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "redirect:/materias";
    }
}