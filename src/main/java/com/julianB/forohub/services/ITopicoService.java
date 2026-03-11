package com.julianB.forohub.services;

import org.springframework.data.domain.Page;
import com.julianB.forohub.models.Topico;
import com.julianB.forohub.models.dto.TopicoDTO;
import com.julianB.forohub.utils.SortType;

public interface ITopicoService {

    String FIELD_BY_SORT = "fechaCreacion";

    Page<Topico> findAll(Integer page, Integer size, SortType sortType);

    Topico findById(Long id);


    Topico save(TopicoDTO topico);

    Topico update(Long id, TopicoDTO topico);


    void deleteById(Long id);

}
