package MY_PROJECT.JAVA.service;

import MY_PROJECT.JAVA.Repository.RoleRepository;
import MY_PROJECT.JAVA.Repository.UserRepository;
import MY_PROJECT.JAVA.entity.RoleEntity;
import MY_PROJECT.JAVA.entity.UserEntity;
import MY_PROJECT.JAVA.exception.UserAlreadyFoundException;
import MY_PROJECT.JAVA.exception.UserNotFoundException;
import jakarta.annotation.PostConstruct;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class Userservice {


    @Autowired
    private UserRepository repository;

    @Autowired
    private RoleRepository roleRepo;

    public List<UserEntity> getallusers() {
        return repository.findAll();

    }

    public Optional<UserEntity> getUserById(int id) {
        return repository.findById(id);
    }

    public UserEntity saveUser(UserEntity user) {
        if (repository.existsById(user.getId())) {
            throw new UserAlreadyFoundException("User already exists with ID: " + user.getId());
        }

//        List<RoleEntity> validatedRoles = user.getRoles().stream()
//                .map(role -> roleRepo.findByRolename(role.getRolename())
//                        .orElseThrow(() -> new RuntimeException("Role not found with ID: " + role.getId())))
//                .collect(Collectors.toList());
//        user.setRoles(validatedRoles);

        UserEntity entity=repository.save(user);
        return  entity;
    }



    public UserEntity editUser(UserEntity user,int id){
        Optional<UserEntity> optionaluser=repository.findById(id);
        if(!optionaluser.isPresent())
        {
            throw new UserNotFoundException("user not found to edit "+ id);
        }
        else{
            UserEntity usertoedit=optionaluser.get();
            usertoedit.setName(user.getName());
            usertoedit.setEmail(user.getEmail());
            usertoedit.setPhone(user.getPhone());
            usertoedit.setDob(user.getDob());
//            List<RoleEntity> validatedRoles = user.getRoles().stream()
//                    .map(role -> roleRepo.findByRolename(role.getRolename())
//                            .orElseThrow(() -> new RuntimeException("Role not found with ID: " + role.getId())))
//                    .collect(Collectors.toList());
            usertoedit.setRoles(user.getRoles());
            return repository.save(usertoedit);
        }
    }

    public void deleteUser(int id)
    {
        UserEntity entity=repository.findById(id).orElseThrow(()->new UserNotFoundException("user not found with this :"+ id));
        repository.delete(entity);

    }

    public void deleteAllUsers()
    {
        repository.deleteAll();
    }




}

