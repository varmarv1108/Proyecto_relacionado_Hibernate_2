package com.codegym.dao;

import com.codegym.domain.Language;
import org.hibernate.SessionFactory;

public class LanguageDAO extends GenericDAO<Language>{

    public LanguageDAO(SessionFactory sessionFactory) {
        super(Language.class, sessionFactory);
    }
}
