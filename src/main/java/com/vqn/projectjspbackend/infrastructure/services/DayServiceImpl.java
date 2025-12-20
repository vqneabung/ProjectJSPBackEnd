package com.vqn.projectjspbackend.infrastructure.services;

import com.vqn.projectjspbackend.application.dtos.request.DayRequest;
import com.vqn.projectjspbackend.application.interfaces.repositories.DayRepository;
import com.vqn.projectjspbackend.application.interfaces.services.DayService;
import com.vqn.projectjspbackend.domain.entities.Day;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class DayServiceImpl implements DayService {

    private final DayRepository dayRepository;
    private final ModelMapper modelMapper;

    public DayServiceImpl(DayRepository dayRepository, ModelMapper modelMapper) {
        this.dayRepository = dayRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<Day> getAll() {
        return dayRepository.findAll();
    }

    @Override
    public Optional<Day> findById(String id) {
        return dayRepository.findById(UUID.fromString(id));
    }

    @Override
    public Optional<Day> save(DayRequest dayRequest) {
        Day day = modelMapper.map(dayRequest, Day.class);
        Day savedDay = dayRepository.save(day);
        return Optional.of(savedDay);
    }

    @Override
    public Optional<Day> update(String id, DayRequest dayRequest) {
        Optional<Day> existingDayOpt = dayRepository.findById(UUID.fromString(id));
        if (existingDayOpt.isPresent()) {
            Day existingDay = existingDayOpt.get();
            modelMapper.map(dayRequest, existingDay);
            Day updatedDay = dayRepository.save(existingDay);
            return Optional.of(updatedDay);
        }
        return Optional.empty();
    }
}
