package MY_PROJECT.JAVA.controller;

import MY_PROJECT.JAVA.Repository.RoleRepository;
import MY_PROJECT.JAVA.entity.RoleEntity;
import MY_PROJECT.JAVA.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Controller
public class RoleController {

    @Autowired
    private RoleService roleService;

    @Autowired
    private RoleRepository repo;


    @GetMapping("/get/roles")
    public ResponseEntity<List<RoleEntity>> fetchallroles()
    {
        List<RoleEntity> roles=repo.findAll();
        return ResponseEntity.ok(roles);
    }

    @PostMapping("/save/roles")
    public ResponseEntity<RoleEntity> saveroles(@RequestBody RoleEntity roleEntity)
    {
        RoleEntity roleEntity1=repo.save(roleEntity);
        return ResponseEntity.ok(roleEntity1);
    }
}
