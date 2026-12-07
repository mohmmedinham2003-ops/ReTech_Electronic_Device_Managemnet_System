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

        return loginEntity != null;
    }
}
