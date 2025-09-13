package com.example.demo.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
//这是仓库类，作用是操作数据库
@Repository//表示这是一个仓库类
public interface StudentRepository extends JpaRepository<Student,Long> {

    List<Student> findByEmail(String email);
}
