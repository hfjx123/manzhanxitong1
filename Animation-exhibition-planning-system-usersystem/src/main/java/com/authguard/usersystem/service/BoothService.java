package com.authguard.usersystem.service;

import com.authguard.usersystem.entity.Booth;

import java.util.List;

public interface BoothService {
    List<Booth> findAll();
}