package com.example.demo.controllers;

import com.example.demo.entities.User;
import com.example.demo.mappers.UserMapper;
import com.example.demo.models.UserModel;
import com.example.demo.models.UserPageModel;
import com.example.demo.repositories.IUserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
// abrakadabra
import java.util.List;

@RestController
@RequestMapping("user") // napravili smo rutu
@RequiredArgsConstructor

public class UserController {

    private final IUserRepository userRepository;

    @CrossOrigin("*")
    @GetMapping("get-first-name") // napracili jednu pod-rutu
    public String getFirstName() { return "Bojan"; } // ovo smo stavili na rutu koja je gore podesena

    @GetMapping("get-first-name-list") // napracili 2. pod-rutu
    public List<User> getFirstNameList() {
        var results = userRepository.findAll();
        //var resultTest = userRepository.findByEmail("bpapaz@singidunum.ac.rs");
        return  results;
    }

    @GetMapping("get-user-list")
    public List<UserModel> getUserList() {
        return UserMapper.toModelList(userRepository.findAll());
    }

    @GetMapping("get-user-page-list")
    public UserPageModel getUserPageList(Integer pageNumber, Integer pageSize) {
        return UserMapper.toModelPagedList(userRepository.findAll(PageRequest.of(pageNumber, pageSize)));
    }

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
        var entity = UserMapper.toEntity(userModel);
        userRepository.save(entity);

        return new ResponseEntity<UserModel>(userModel, HttpStatus.CREATED);
    }


}