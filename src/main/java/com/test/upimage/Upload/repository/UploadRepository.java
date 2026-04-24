package com.test.upimage.Upload.repository;

import com.test.upimage.Upload.entity.UploadModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UploadRepository extends JpaRepository<UploadModel, Long> {
}
