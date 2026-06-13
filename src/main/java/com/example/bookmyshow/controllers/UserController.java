package com.example.bookmyshow.controllers;

import com.example.bookmyshow.dtos.ResponseStatus;
import com.example.bookmyshow.dtos.SignUpRequestDTO;
import com.example.bookmyshow.dtos.SignUpResponseDTO;
import com.example.bookmyshow.models.User;
import com.example.bookmyshow.service.UserService;
import org.springframework.stereotype.Controller;

@Controller
public class UserController {


    private UserService userService;

    UserController(UserService userService){
        this.userService = userService;
    }

    public SignUpResponseDTO signUp(
            SignUpRequestDTO request
    ){
        SignUpResponseDTO response = new SignUpResponseDTO();

        try{
            User user = userService.singUp(request.getEmail(),
                    request.getPassword());

            response.setStatus(ResponseStatus.SUCCESS);
            response.setMessage("User Successfully Signed Up");

        }catch(Exception ex){
            response.setStatus(ResponseStatus.FAILED);
            response.setMessage(ex.getMessage());
        }

        return response;
    }
}