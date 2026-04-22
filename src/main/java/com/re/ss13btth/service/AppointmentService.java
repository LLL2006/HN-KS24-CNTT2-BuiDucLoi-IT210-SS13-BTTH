package com.re.ss13btth.service;



import com.re.ss13btth.model.entity.Appointment;
import com.re.ss13btth.repository.AppointmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AppointmentService {

    private final AppointmentRepository repo;

    public AppointmentService(AppointmentRepository repo) {
        this.repo = repo;
    }

    public List<Appointment> getAllWaiting() {
        return repo.findAllWaiting();
    }

    public void save(Appointment a) {
        repo.save(a);
    }

    public void callPatient(Long id) {
        Appointment a = repo.findById(id);
        if (a != null) {
            a.setStatus(1);
            repo.update(a);
        }
    }
}
