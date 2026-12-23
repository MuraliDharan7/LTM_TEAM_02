package com.edutech.progressive.service.impl;

import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.repository.CricketerRepository;
import com.edutech.progressive.service.CricketerService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.Comparator;
import java.util.List;

@Service
public class CricketerServiceImplJpa implements CricketerService {

    private final CricketerRepository cricketerRepository;

    @Autowired
    public CricketerServiceImplJpa(
            CricketerRepository cricketerRepository) {

        this.cricketerRepository = cricketerRepository;
    }

    @Override
    public List<Cricketer> getAllCricketers()
            throws SQLException {

        return cricketerRepository.findAll();
    }

    @Override
    public Integer addCricketer(Cricketer cricketer)
            throws SQLException {

        Cricketer savedCricketer =
                cricketerRepository.save(cricketer);

        return savedCricketer.getCricketerId();
    }

    @Override
    public List<Cricketer> getAllCricketersSortedByExperience()
            throws SQLException {

        List<Cricketer> cricketers =
                cricketerRepository.findAll();

        cricketers.sort(
                Comparator.comparing(Cricketer::getExperience)
        );

        return cricketers;
    }

    @Override
    public void updateCricketer(Cricketer cricketer)
            throws SQLException {

        cricketerRepository.save(cricketer);
    }

    @Override
    public void deleteCricketer(int cricketerId)
            throws SQLException {

        cricketerRepository.deleteById(cricketerId);
    }

    @Override
    public Cricketer getCricketerById(int cricketerId)
            throws SQLException {

        return cricketerRepository.findByCricketerId(cricketerId);
    }

    @Override
    public List<Cricketer> getCricketersByTeam(int teamId) {

        return cricketerRepository.findByTeam_TeamId(teamId);
    }
}