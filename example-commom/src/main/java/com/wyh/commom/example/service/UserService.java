package com.wyh.commom.example.service;

import com.wyh.commom.example.model.User;

public interface UserService {
    User getUser(User user);

    default short getNumber(){
        return 1;
    }
}
