package com.saint.kris.service;

import com.saint.kris.dao.MediumDao;
import com.saint.kris.entity.Medium;
import com.saint.kris.repository.MediumRepository;
import com.saint.kris.service.facade.MediumServiceFacade;
import org.springframework.stereotype.Service;

@Service
public class MediumService extends MediumServiceFacade<Medium, MediumDao> {
    private  final MediumRepository repository;

    public MediumService(MediumRepository repository) {
        super(repository);
        this.repository = repository;
    }

    @Override
    public Medium add(Integer row, Integer ordinal, byte[] content) {
        return null;
    }
}
