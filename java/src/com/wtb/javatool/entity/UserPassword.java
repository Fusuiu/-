package com.wtb.javatool.entity;

import lombok.Data;

@Data
public class UserPassword {
    
    private String username;
    private String password;
    private String databaseName;
}