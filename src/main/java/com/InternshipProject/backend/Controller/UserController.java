package com.InternshipProject.backend.Controller;


import com.InternshipProject.backend.Model.APIResponce;
import com.InternshipProject.backend.Model.User;
import com.InternshipProject.backend.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@CrossOrigin
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    UserService uService;

    @GetMapping("")
    public  String greting(){
        return "This is greating page";
    }
    @GetMapping("/userList")
    public ResponseEntity<List<User>> getAllUser(){

        List<User> users=uService.getAllUser();
        return new ResponseEntity<>(users,HttpStatus.OK);
    }



    @PostMapping("/login")
    public ResponseEntity<APIResponce> login(@RequestBody User user){
        User gotUser=uService.getUser(user);
        if(gotUser == null || !gotUser.getPassword().equals(user.getPassword())){
            return new ResponseEntity<>(
                    new APIResponce(false, null, null,"Invalid username or password"),
                    HttpStatus.UNAUTHORIZED
            );
        }
        String token="Dummy Token";
        APIResponce apiresponce=new APIResponce(true,gotUser,token,null);
        return new ResponseEntity<>(apiresponce,HttpStatus.OK);
    }





    @PostMapping("/auth/register")
    public ResponseEntity<APIResponce> userRegister(@RequestBody User user){
        System.out.println(user.toString());
        User savedUser=uService.userRegister( user);

        APIResponce apiResponce=new APIResponce(true,savedUser,null,null);
        return new ResponseEntity<>(apiResponce,HttpStatus.OK);
    }
}
