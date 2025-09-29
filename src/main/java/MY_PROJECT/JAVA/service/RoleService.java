package MY_PROJECT.JAVA.service;

import MY_PROJECT.JAVA.Repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class RoleService {

    @Autowired
    private RoleRepository repository;


}
