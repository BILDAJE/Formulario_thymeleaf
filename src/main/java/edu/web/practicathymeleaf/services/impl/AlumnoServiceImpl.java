
package edu.web.practicathymeleaf.services.impl;

import org.springframework.stereotype.Service;

import edu.web.practicathymeleaf.entities.Alumno;
import edu.web.practicathymeleaf.repositories.AlumnoRepository;
import edu.web.practicathymeleaf.services.AlumnoService;
import edu.web.practicathymeleaf.validators.DocumentoValidator;

@Service
public class AlumnoServiceImpl implements AlumnoService {

    private final AlumnoRepository alumnoRepository;

    private final DocumentoValidator documentoValidator;

    public AlumnoServiceImpl(AlumnoRepository alumnoRepository) {
        this.alumnoRepository = alumnoRepository;
        this.documentoValidator = new DocumentoValidator();
    }

    @Override
    public Alumno guardarAlumno(Alumno alumno) {

        if (!documentoValidator.validarDocumento(alumno.getDocumentoIdentidad())) {
            throw new IllegalArgumentException("El DNI o NIE introducido no es válido.");
        }

        return alumnoRepository.save(alumno);
    }

}
