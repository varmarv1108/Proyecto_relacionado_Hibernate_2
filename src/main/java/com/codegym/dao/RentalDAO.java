package com.codegym.dao;

import com.codegym.domain.Rental;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

public class RentalDAO extends GenericDAO<Rental> {

    public RentalDAO(SessionFactory sessionFactory) {
        super(Rental.class, sessionFactory);
    }

    public Rental getUnreturnedRental(){
        Query<Rental> query = getCurrentSession().createQuery("select r from Rental r where r.returned is null", Rental.class);
        query.setMaxResults(1);
        return query.getSingleResult();
    }
}
