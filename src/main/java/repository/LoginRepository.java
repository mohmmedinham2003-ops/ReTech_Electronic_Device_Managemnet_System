package repository;

import controller.DBConnectionHibernate;
import dto.LoginDto;
import entity.LoginEntity;
import org.hibernate.Session;

import static controller.DBConnectionHibernate.getSession;

public class LoginRepository {

    public LoginEntity checkCredential(LoginDto loginDto){
        Session session = getSession();
        String HQL = "FROM userAdmin WHERE username = :loginDto AND password = :loginDto";
        LoginEntity loginEntity= (LoginEntity) session.createQuery(HQL, LoginEntity.class);
        return loginEntity;

    }
}
