package com.example.mobileshop.repository;

import com.example.mobileshop.entity.Mobile;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MobileRepository extends JpaRepository<Mobile, Long> {
}