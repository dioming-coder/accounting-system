package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BillRepository extends JpaRepository<Bill, Long> {
    // 这里暂时留空，JpaRepository 已经自带了 save/findAll/findById 等方法
}