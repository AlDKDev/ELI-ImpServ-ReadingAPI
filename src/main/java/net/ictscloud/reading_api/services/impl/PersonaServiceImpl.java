package net.ictscloud.reading_api.services.impl;

import net.ictscloud.reading_api.entities.PersonaEntity;
import net.ictscloud.reading_api.repositories.PersonaRepository;
import net.ictscloud.reading_api.services.contracts.BaseService;

import java.util.List;

public class PersonaServiceImpl implements BaseService<PersonaEntity> {

    private final PersonaRepository personaRepository;

    public PersonaServiceImpl(PersonaRepository personaRepository){
        this.personaRepository = personaRepository;
    }

    @Override
    public List<PersonaEntity> findAll() throws Exception {
        return List.of();
    }

    @Override
    public PersonaEntity findById(Long id) throws Exception {
        return null;
    }

    @Override
    public PersonaEntity save(PersonaEntity entity) throws Exception {
        return null;
    }

    @Override
    public PersonaEntity update(Long id, PersonaEntity entity) throws Exception {
        return null;
    }

    @Override
    public boolean delete(Long id) throws Exception {
        return false;
    }
}
