package com.example.latihanspringboot.Controller;

import com.example.latihanspringboot.Models.User;
import com.example.latihanspringboot.Repo.KategoriRepo;
import com.example.latihanspringboot.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
public class UserControllers {
    @Autowired
    private UserRepo userRepo;

    @GetMapping("/user")
    private String index(){
        return "Halo Selamat Datang Di Menu User";
    }

    @GetMapping("/user/userlist")
    public ResponseEntity<Map<String, Object>> getUser(){
        Map<String, Object> response = new HashMap<>();

        List<User> users = userRepo.findAll();

        response.put("status", "success");
        response.put("message", "User list retrieved succesfully");
        response.put("data", users);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/user/save")
    public ResponseEntity<Map<String, Object>> saveUser(@RequestBody User user){
        Map<String, Object> response = new HashMap<>();

        userRepo.save(user);

        response.put("status", "success");
        response.put("message", "User saved succesfully");

        return ResponseEntity.ok(response);
    }

    @PutMapping("/user/update/{id}")
    public ResponseEntity<Map<String, Object>> updateUser(@PathVariable Long id , @RequestBody User user){
        Map<String, Object> response = new HashMap<>();

        user.setId(id);
        userRepo.save(user);

        response.put("status", "success");
        response.put("message", "User updated successfully");

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/user/delete/{id}")
    public ResponseEntity<Map<String, Object>> deleteUser(@PathVariable Long id){
        Map<String, Object> response = new HashMap<>();
        Optional<User> deleteuser = userRepo.findById(id);

        userRepo.delete(deleteuser.get());

        response.put("status", "success");
        response.put("message", "User deleted successfully");
        response.put("data", id);

        return ResponseEntity.ok(response);
    }

//    @DeleteMapping("/user/delete/{id}")
//    public ResponseEntity<Map<String, Object>> deleteUser(@PathVariable Long id){
//        Map<String, Object> response = new HashMap<>();
//        if(userRepo.existsById(id)){
//            userRepo.deleteById(id);
//            response.put("status", "success");
//            return ResponseEntity.ok(response);
//        }
//        response.put("status", "error");
//        return ResponseEntity.status(404).body(response);
//    }
} //buat update delete


//buat tabel kategori
