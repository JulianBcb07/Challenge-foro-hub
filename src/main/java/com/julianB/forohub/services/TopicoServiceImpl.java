package com.julianB.forohub.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import com.julianB.forohub.models.Topico;
import com.julianB.forohub.models.dto.TopicoDTO;
import com.julianB.forohub.repositories.TopicoRepository;
import com.julianB.forohub.utils.SortType;
import com.julianB.forohub.utils.exceptions.TopicoNotFoundException;


@Service
@RequiredArgsConstructor
public class TopicoServiceImpl implements ITopicoService {

    private final TopicoRepository repository;

    private static final String FIELD_BY_SORT = "fechaCreacion";

    @Override
    public Page<Topico> findAll(Integer page, Integer size, SortType sortType) {

        SortType type = (sortType == null) ? SortType.NONE : sortType;

        PageRequest pageRequest = switch (type) {
            case LOWER -> PageRequest.of(page, size, Sort.by(FIELD_BY_SORT).descending());
            case UPPER -> PageRequest.of(page, size, Sort.by(FIELD_BY_SORT).ascending());
            default -> PageRequest.of(page, size);
        };

        return repository.findAll(pageRequest);
    }

    @Override
    public Topico findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new TopicoNotFoundException("No existe el tópico con id: " + id));
    }

    @Override
    @Transactional
    public Topico save(TopicoDTO topico) {

        var topicoNuevo = new Topico(
                null,
                topico.titulo(),
                topico.mensaje(),
                topico.fechaCreacion(),
                topico.autor(),
                topico.curso()
        );
        return repository.save(topicoNuevo);
    }

    @Override
    @Transactional
    public Topico update(Long id, TopicoDTO topico) {

        var topicoUpdate = repository.findById(id)
                .orElseThrow(() -> new TopicoNotFoundException("No existe el tópico con id: " + id));

        topicoUpdate.setAutor(topico.autor());
        topicoUpdate.setTitulo(topico.titulo());
        topicoUpdate.setCurso(topico.curso());
        topicoUpdate.setMensaje(topico.mensaje());

        return topicoUpdate;
    }

    @Override
    @Transactional
    public void deleteById(Long id) {

        if (!repository.existsById(id)) {
            throw new TopicoNotFoundException("No se puede eliminar: No existe el tópico " + id);
        }
        repository.deleteById(id);
    }
}
