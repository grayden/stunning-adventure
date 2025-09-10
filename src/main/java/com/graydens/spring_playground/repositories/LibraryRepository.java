package com.graydens.spring_playground.repositories;

import org.springframework.data.repository.CrudRepository;

import com.graydens.spring_playground.entities.Library;

public interface LibraryRepository extends CrudRepository<Library, Long> {
  
}
