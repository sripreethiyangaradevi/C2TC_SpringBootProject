package com.tnsif.ShoppingUser.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tnsif.ShoppingUser.entity.User;

public interface Userrepository extends JpaRepository<User, Integer> {
}


