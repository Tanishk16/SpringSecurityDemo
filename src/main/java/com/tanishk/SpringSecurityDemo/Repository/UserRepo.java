package com.tanishk.SpringSecurityDemo.Repository;

import com.tanishk.SpringSecurityDemo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Integer> {
    User findByUsername(String username);

}
