package com.application.maker.maker.persistence.impl;

import com.application.maker.maker.persistence.Dao.IFAbricDAO;
import com.application.maker.maker.persistence.entity.Fabric;
import com.application.maker.maker.repository.FabricRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class FabricDAOImpl implements IFAbricDAO {

    @Autowired
    private FabricRepository repository;

    @Override
    public List<Fabric> findAll() {
        return (List<Fabric>) repository.findAll();
    }

    @Override
    public Optional<Fabric> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public void save(Fabric fabric) {
        repository.save(fabric);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
