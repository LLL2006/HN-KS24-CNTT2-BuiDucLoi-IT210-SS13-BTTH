package com.re.ss13btth.repository.impl;


import com.re.ss13btth.model.entity.Appointment;
import com.re.ss13btth.repository.AppointmentRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AppointmentRepositoryImpl implements AppointmentRepository {

    private final SessionFactory sessionFactory;

    public AppointmentRepositoryImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    private Session getSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public List<Appointment> findAllWaiting() {
        return getSession()
                .createQuery("FROM Appointment WHERE status = 0 ORDER BY appointmentTime ASC", Appointment.class)
                .getResultList();
    }

    @Override
    public void save(Appointment a) {
        getSession().persist(a);
    }

    @Override
    public void update(Appointment a) {
        getSession().merge(a);
    }

    @Override
    public Appointment findById(Long id) {
        return getSession().find(Appointment.class, id);
    }
}