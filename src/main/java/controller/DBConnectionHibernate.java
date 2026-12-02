package controller;

import entity.LoginEntity;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class DBConnectionHibernate {
    private static DBConnectionHibernate instance;
    private static Session session;

    private DBConnectionHibernate(){
        Configuration configuration = new Configuration().configure()
                .addAnnotatedClass(LoginEntity.class);
        SessionFactory sessionFactory = configuration.buildSessionFactory();

        Session session = sessionFactory.openSession();
    }

    public static DBConnectionHibernate getInstance(){
        if (instance == null){
            instance = new DBConnectionHibernate();
        }
        return instance;
    }

    public static Session getSession(){return session;}

}
