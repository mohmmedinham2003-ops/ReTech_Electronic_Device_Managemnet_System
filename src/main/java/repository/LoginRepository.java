package repository;

import controller.db.HibernateUtil;
import dto.LoginDto;
import entity.LoginEntity;
import org.hibernate.Session;


public class LoginRepository {
    Session session = HibernateUtil.getSession();

    public LoginEntity checkCredential(LoginDto loginDto){
        String HQL = "FROM LoginEntity WHERE userName = :userName AND password = :password";
        return session.createQuery(HQL, LoginEntity.class)
                .setParameter("userName",loginDto.getUserName())
                .setParameter("password",loginDto.getPassword())
                .uniqueResult();


    }
}
