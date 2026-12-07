package service.impl;

import dto.LoginDto;
import entity.LoginEntity;
import repository.LoginRepository;
import service.LoginService;

public class LoginServiceImpl implements LoginService {
    LoginRepository loginRepository = new LoginRepository();

    @Override
    public boolean loginUser(LoginDto loginDto) {
        LoginEntity loginEntity = loginRepository.checkCredential(loginDto);
        if (loginEntity.getUserName().equals(loginDto) & loginEntity.getPassword().equals(loginDto)){
            return true;
        }
        return false;
    }
}
