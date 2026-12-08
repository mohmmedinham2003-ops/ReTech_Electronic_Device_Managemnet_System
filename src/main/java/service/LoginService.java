package service;

import dto.LoginDto;

public interface LoginService {
    boolean loginUser(LoginDto loginDto);
}
