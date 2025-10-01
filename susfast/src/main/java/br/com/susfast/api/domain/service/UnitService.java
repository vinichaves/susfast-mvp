package br.com.susfast.api.domain.service;

import br.com.susfast.api.application.dto.ScheduleCreateRequest;
import br.com.susfast.api.application.dto.ScheduleResponse;
import br.com.susfast.api.application.dto.UnitCreateRequest;
import br.com.susfast.api.application.dto.UnitResponse;
import br.com.susfast.api.domain.model.Unit;
import br.com.susfast.api.domain.model.UnitSchedule;
import br.com.susfast.api.domain.repository.UnitRepository;
import br.com.susfast.api.domain.repository.UnitScheduleRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UnitService {

    private final UnitRepository unitRepo;
    private final UnitScheduleRepository schedRepo;

    @Transactional
    public UnitResponse create(UnitCreateRequest req) {
        Unit unit = Unit.builder()
                .name(req.name())
                .cnpj(req.cnpj())
                .city(req.city())
                .uf(req.uf())
                .telemedicine(req.telemedicine())
                .build();

        unit = unitRepo.save(unit);

        return new UnitResponse(
                String.valueOf(unit.getId()),
                unit.getName(),
                unit.getCity(),
                unit.getUf(),
                unit.isTelemedicine()
        );
    }

    public UnitResponse get(String id) {
        var u = unitRepo.findById(Long.parseLong(id))
                .orElseThrow(() -> new IllegalArgumentException("Unidade não encontrada"));

        return new UnitResponse(
                String.valueOf(u.getId()),
                u.getName(),
                u.getCity(),
                u.getUf(),
                u.isTelemedicine()
        );
    }

    public List<UnitResponse> list(String city, String uf) {
        var list = (city != null && uf != null)
                ? unitRepo.findByCityIgnoreCaseAndUfIgnoreCase(city, uf)
                : unitRepo.findAll();

        return list.stream()
                .map(u -> new UnitResponse(
                        String.valueOf(u.getId()),
                        u.getName(),
                        u.getCity(),
                        u.getUf(),
                        u.isTelemedicine()
                ))
                .toList();
    }

    @Transactional
    public ScheduleResponse addSchedule(String unitId, ScheduleCreateRequest req) {
        var unit = unitRepo.findById(Long.parseLong(unitId))
                .orElseThrow(() -> new IllegalArgumentException("Unidade não encontrada"));

        LocalDate date = LocalDate.parse(req.date(), DateTimeFormatter.ISO_DATE);

        UnitSchedule schedule = UnitSchedule.builder()
                .unit(unit)
                .availableDate(date)
                .capacity(req.capacity())
                .build();

        schedule = schedRepo.save(schedule);

        return new ScheduleResponse(
                String.valueOf(schedule.getId()),
                String.valueOf(unit.getId()),
                req.date(),
                schedule.getCapacity()
        );
    }

    public List<ScheduleResponse> availability(String unitId, String date) {
        LocalDate d = LocalDate.parse(date, DateTimeFormatter.ISO_DATE);

        return schedRepo.findByUnit_IdAndAvailableDate(Long.parseLong(unitId), d)
                .stream()
                .map(s -> new ScheduleResponse(
                        String.valueOf(s.getId()),
                        unitId,
                        date,
                        s.getCapacity()
                ))
                .toList();
    }
}