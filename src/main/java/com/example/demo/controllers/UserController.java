package com.example.demo.controllers;

import com.example.demo.models.UserModel;
import jakarta.validation.Valid;
import org.apache.catalina.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("user") // napravili smo rutu

public class UserController {
    @CrossOrigin("*")
    @GetMapping("get-first-name") // napracili jednu pod-rutu
    public String getFirstName() { return "Bojan"; } // ovo smo stavili na rutu koja je gore podesena

    @GetMapping("get-first-name-list") // napracili 2. pod-rutu
    public List<String> getFirstNameList() { return List.of("Bojan", "Papaz", "ISA_2025"); }

    @PostMapping("create-user")
    public boolean createUser(String firstName, String lastName) {
        //UserModel user = new UserModel();
        //user.setFirstName(firstName);
        //user.setLastName(lastName);       moze i ovako ali je sl nacin bolji
        return  true;
    }

    @PostMapping("create-user-body")
        public ResponseEntity<?> createUserBody(@RequestBody @Valid UserModel userModel, BindingResult result)  {
        if (result.hasErrors()) {
            return new ResponseEntity<>("Neuspesno registrovan! ", HttpStatus.INTERNAL_SERVER_ERROR);
        }

        return new ResponseEntity<UserModel>(userModel, HttpStatus.CREATED);
    }


}