package com.vcube.sbthapp01.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.sbthapp01.model.Laptop;

@Repository
public interface LaptopRepo extends JpaRepository<Laptop, Long>{

}
