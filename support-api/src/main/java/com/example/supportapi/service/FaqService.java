package com.example.supportapi.service;

import com.example.supportapi.dto.FaqResponse;
import com.example.supportapi.entity.Faq;
import com.example.supportapi.repository.FaqRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FaqService {

    private final FaqRepository faqRepository;

    public FaqService(FaqRepository faqRepository) {
        this.faqRepository = faqRepository;
    }

    public List<FaqResponse> getAllFaqs() {
        List<Faq> faqs = faqRepository.findAllByOrderByOrderNumberAsc();
        List<FaqResponse> result = new ArrayList<>();
        for (Faq faq : faqs) {
            result.add(new FaqResponse(faq.getId(), faq.getQuestion(),
                    faq.getAnswer(), faq.getOrderNumber()));
        }
        return result;
    }
}
