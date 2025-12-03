package com.carrental.carrental.services;

import com.carrental.carrental.model.AppUser;

public interface UserService {
    AppUser registerAdmin(String username, String rawPassword);
    AppUser registerSuperAdmin(String username , String rawPassword);
}
