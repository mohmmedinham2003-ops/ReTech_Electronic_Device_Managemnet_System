package controller.db;

import entity.CustomerEntity;
import entity.DeviceIntakeEntity;
import entity.LoginEntity;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    private static HibernateUtil instance;
    private static Session session;

    private HibernateUtil(){
        Configuration configure = new Configuration().configure()
                .addAnnotatedClass(LoginEntity.class)
                .addAnnotatedClass(CustomerEntity.class)
                .addAnnotatedClass(DeviceIntakeEntity.class);
        SessionFactory sessionFactory = configure.buildSessionFactory();
        session = sessionFactory.openSession();
    }

    public static HibernateUtil getInstance(){
        if (instance == null){
            instance = new HibernateUtil();
        }
        return instance;
    }
    public static Session getSession(){return session;}
}
