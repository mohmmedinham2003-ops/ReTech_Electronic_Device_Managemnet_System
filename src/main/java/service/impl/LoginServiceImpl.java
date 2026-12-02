package service.impl;

import dto.LoginDto;
import entity.LoginEntity;
import org.springframework.stereotype.Service;
import repository.LoginRepository;
import service.LoginService;

@Service
public class LoginServiceImpl implements LoginService {
    LoginRepository loginRepository = new LoginRepository();

    public boolean loginUser(LoginDto loginDto) {
        LoginEntity loginEntity = loginRepository.checkCredential(loginDto);
        if (loginEntity.getUserName().equals(loginDto) & loginEntity.getPassword().equals(loginDto)){
            return true;
        }
    return false;
    }
}
