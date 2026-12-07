package repository;

import controller.db.HibernateUtil;
import dto.LoginDto;
import entity.LoginEntity;
import org.hibernate.Session;


public class LoginRepository {
    Session session = HibernateUtil.getSession();

    public LoginEntity checkCredential(LoginDto loginDto){
        String HQL = "FROM userAdmin WHERE username = :loginDto AND password = :loginDto";
        LoginEntity loginEntity= (LoginEntity) session.createQuery(HQL, LoginEntity.class);
        return loginEntity;

    }
}
