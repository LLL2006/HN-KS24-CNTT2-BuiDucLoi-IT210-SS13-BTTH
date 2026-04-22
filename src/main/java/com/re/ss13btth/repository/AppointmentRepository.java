package com.re.ss13btth.repository;


import com.re.ss13btth.model.entity.Appointment;

import java.util.List;

public interface AppointmentRepository {
    List<Appointment> findAllWaiting();
    void save(Appointment a);
    void update(Appointment a);
    Appointment findById(Long id);
}