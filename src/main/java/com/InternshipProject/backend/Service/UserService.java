package com.InternshipProject.backend.Service;


import com.InternshipProject.backend.Model.User;
import com.InternshipProject.backend.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    UserRepo uRepo;

    public User userRegister(User user) {
        uRepo.save(user);
        return user;
    }

    public List<User> getAllUser() {
        List<User>users=  uRepo.findAll();
        return users;
    }

    public User getUser(User user) {
//        List<User> users=getAllUser();
//        for(User us:users){
//            if(us.getUsername().equals(user.getUsername())){
//                return us;
//            }
//        }
//        return null;
        return uRepo.findByUsername(user.getUsername());
    }
}
