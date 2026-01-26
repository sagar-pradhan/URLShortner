package com.start.urlshortner.service.user;

import com.start.urlshortner.model.User;
import com.start.urlshortner.request.CreateUserRequest;

public interface IUserService {

    public User registerUserByUsername(CreateUserRequest request);
}
