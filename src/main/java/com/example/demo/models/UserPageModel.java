package com.example.demo.models;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder

public class UserPageModel {

    private int totalPages;
    private long totalElements;
    private List<UserModel> users;

}
