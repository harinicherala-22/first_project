package MY_PROJECT.JAVA.controller;


import MY_PROJECT.JAVA.Repository.UserRepository;
import MY_PROJECT.JAVA.entity.UserEntity;
import MY_PROJECT.JAVA.exception.UserNotFoundException;
import MY_PROJECT.JAVA.service.Userservice;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/spring")
public class UserController {

    @Autowired
    private Userservice userservice;

    @Autowired
    private UserRepository repository;

    @GetMapping("/getusers")
    public List<UserEntity> getallusers(){
      return  userservice.getallusers();
    }

    @GetMapping("/getusers/{id}")
    public ResponseEntity<UserEntity> getUser(@PathVariable int id) {
        return userservice.getUserById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + id));
    }

    @PostMapping("/saveusers")
    public ResponseEntity<UserEntity> saveUsers(@Valid @RequestBody UserEntity userEntity) {
        UserEntity savedUser = userservice.saveUser(userEntity);
            return ResponseEntity.ok(savedUser);
        }

    @PutMapping("/edituser/{id}")
    public ResponseEntity<UserEntity> editUsers(@Valid @RequestBody UserEntity user,
                                                @PathVariable int id)
    {
       UserEntity updateduser=userservice.editUser(user,id);
       return ResponseEntity.ok(updateduser);
    }

    @DeleteMapping("deleteuser/{id}")
    public ResponseEntity<String> deleteuser(@PathVariable int id)
    {
        userservice.deleteUser(id);
        return ResponseEntity.ok("user with" +id+ "deleted");
    }
    @DeleteMapping("/deleteallusers")
    public ResponseEntity<String> deleteallusers()
    {
        userservice.deleteAllUsers();
        return ResponseEntity.ok("all users got deleted.");
    }



}
