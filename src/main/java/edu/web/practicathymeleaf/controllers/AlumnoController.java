
package edu.web.practicathymeleaf.controllers;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import edu.web.practicathymeleaf.dto.AlumnoDTO;
import edu.web.practicathymeleaf.entities.Alumno;
import edu.web.practicathymeleaf.services.AlumnoService;

@Controller
public class AlumnoController {

    private final AlumnoService alumnoService;

    public AlumnoController(AlumnoService alumnoService) {
        this.alumnoService = alumnoService;
    }

    @GetMapping("/alumnos/nuevo")
    public String mostrarFormulario(Model model) {

        model.addAttribute("alumno", new AlumnoDTO());

        return "alumno";
    }

    @PostMapping("/alumnos/guardar")
    public String guardarAlumno(@ModelAttribute("alumno") AlumnoDTO alumnoDTO, Model model) {

        try {

            // Convertimos la fecha recibida a Timestamp
            LocalDateTime fecha = LocalDateTime.parse(alumnoDTO.getFechaNacimiento());
            Timestamp fechaNacimiento = Timestamp.valueOf(fecha);

            // Creamos el objeto Alumno
            Alumno alumno = new Alumno(
                    alumnoDTO.getNombre(),
                    alumnoDTO.getPrimerApellido(),
                    alumnoDTO.getSegundoApellido(),
                    fechaNacimiento,
                    alumnoDTO.getDocumentoIdentidad()
            );

            // Guardamos el alumno mediante el servicio
            alumnoService.guardarAlumno(alumno);

            return "alumno-ok";

        } catch (DateTimeParseException e) {

            model.addAttribute("error", "La fecha de nacimiento no tiene un formato válido.");
            return "alumno";

        } catch (IllegalArgumentException e) {

            model.addAttribute("error", e.getMessage());
            return "alumno";
        }
    }
}
