package org.hartford.springsecurityjpa.repository;

import org.hartford.springsecurityjpa.model.MyUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<MyUser,Integer> {
    MyUser findByUname(String uname);
}
