package com.github.paintxd.crudprogic.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.paintxd.crudprogic.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
