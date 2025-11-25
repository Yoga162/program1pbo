package com.example.latihanspringboot.Repo;


import com.example.latihanspringboot.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Long> {

}
