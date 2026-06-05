package com.mkpoutoe.todo_app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mkpoutoe.todo_app.entity.Todo;

@Repository
public interface TodoJpaRepository extends JpaRepository<Todo, Long> {

     List<Todo>	findByUsername(String username);
}
