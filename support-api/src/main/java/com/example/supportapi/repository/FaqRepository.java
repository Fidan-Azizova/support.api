package com.example.supportapi.repository;

import com.example.supportapi.entity.Faq;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FaqRepository extends JpaRepository<Faq, Integer> {

    // order_number-ə görə artan sıra
    List<Faq> findAllByOrderByOrderNumberAsc();
}
