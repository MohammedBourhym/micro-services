package org.example.keynoteservice.repository;

import org.example.keynoteservice.model.KeyNote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;


@RepositoryRestResource
public interface KeyNoteRepository extends JpaRepository<KeyNote, Long> {

}
