package com.h2mock.h2console.repository;

import com.h2mock.h2console.entity.XmlProcessOperation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface XmlProcessOperationRepository extends JpaRepository<XmlProcessOperation, Long> {
}
