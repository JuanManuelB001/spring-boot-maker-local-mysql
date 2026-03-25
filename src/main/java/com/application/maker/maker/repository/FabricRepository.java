package com.application.maker.maker.repository;

import com.application.maker.maker.persistence.entity.Fabric;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FabricRepository  extends CrudRepository<Fabric, Long> {
}
