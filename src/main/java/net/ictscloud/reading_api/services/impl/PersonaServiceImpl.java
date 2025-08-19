package net.ictscloud.reading_api.services.impl;

import net.ictscloud.reading_api.entities.PersonaEntity;
import net.ictscloud.reading_api.repositories.PersonaRepository;
import net.ictscloud.reading_api.services.contracts.BaseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PersonaServiceImpl implements BaseService<PersonaEntity> {

    private final PersonaRepository personaRepository;

    public PersonaServiceImpl(PersonaRepository personaRepository){
        this.personaRepository = personaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<PersonaEntity> findAll() throws Exception {
        try {
            List<PersonaEntity> entities = personaRepository.findAll();
            return entities;
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    @Transactional(readOnly = true)
    public PersonaEntity findById(Long id) throws Exception {
        try {
            Optional<PersonaEntity> entityOptional = personaRepository.findById(id);
            return entityOptional.get();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    @Transactional
    public PersonaEntity save(PersonaEntity entity) throws Exception {
        try {
            entity = personaRepository.save(entity);
            return entity;
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    @Transactional
    public PersonaEntity update(Long id, PersonaEntity entity) throws Exception {
        try {
            Optional<PersonaEntity> entityOptional = personaRepository.findById(id);
            PersonaEntity entityUpdate = entityOptional.get();
            entityUpdate = personaRepository.save(entity);
            return entityUpdate;
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }


    @Override
    @Transactional
    public boolean delete(Long id) throws Exception {
        try {
            if(personaRepository.existsById(id)){
                personaRepository.deleteById(id);
                return true;
            } else {
                throw new Exception();
            }
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
