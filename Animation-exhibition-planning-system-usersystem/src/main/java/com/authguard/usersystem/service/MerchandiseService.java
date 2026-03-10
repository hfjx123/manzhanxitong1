package com.authguard.usersystem.service;

import com.authguard.usersystem.entity.Merchandise;

import java.util.List;

public interface MerchandiseService {
    List<Merchandise> getAvailableMerchandise();
}