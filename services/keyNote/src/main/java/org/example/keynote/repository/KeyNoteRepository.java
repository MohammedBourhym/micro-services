package org.example.keynote.repository;

import org.example.keynote.model.KeyNote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;


@RepositoryRestResource
public interface KeyNoteRepository extends JpaRepository<KeyNote, Long> {

}
