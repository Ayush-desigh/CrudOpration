package com.ecommerce.project.repositories;

import com.ecommerce.project.model.category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface categoryRepositories extends JpaRepository<category,Long> {
}
