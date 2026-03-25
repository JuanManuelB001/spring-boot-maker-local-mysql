package com.application.maker.maker.persistence.Dao;


import com.application.maker.maker.persistence.entity.Fabric;

import java.util.List;
import java.util.Optional;

public interface IFAbricDAO {

    // CREACION METODOS
    List<Fabric> findAll();

    Optional<Fabric> findById(Long id);

    void save(Fabric fabric);

    void deleteById(Long id);
}
