package com.saint.kris.repository.view;

import com.saint.kris.dao.TextDao;
import com.saint.kris.entity.Text;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TextViewRepository extends JpaRepository<Text, Long> {
    List<TextDao> findAllProjectedBy();
}
