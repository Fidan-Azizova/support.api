package com.example.supportapi.controller;

import com.example.supportapi.dto.ApiResponse;
import com.example.supportapi.dto.ContactRequest;
import com.example.supportapi.dto.ContactResponseData;
import com.example.supportapi.dto.FaqResponse;
import com.example.supportapi.service.ContactService;
import com.example.supportapi.service.FaqService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/support")
public class SupportController {

    private final ContactService contactService;
    private final FaqService faqService;

    public SupportController(ContactService contactService, FaqService faqService) {
        this.contactService = contactService;
        this.faqService = faqService;
    }

    // POST /api/support/contact
    @PostMapping("/contact")
    public ResponseEntity<ApiResponse<ContactResponseData>> sendContact(@RequestBody ContactRequest request) {
        ContactResponseData data = contactService.saveMessage(request);
        ApiResponse<ContactResponseData> body =
                new ApiResponse<>(true, "Your message has been sent successfully", data);
        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

    // GET /api/support/faqs  (BE-009-da varsa bunu yazma, mövcudu istifadə et)
    @GetMapping("/faqs")
    public ResponseEntity<ApiResponse<List<FaqResponse>>> getFaqs() {
        List<FaqResponse> faqs = faqService.getAllFaqs();
        return ResponseEntity.ok(new ApiResponse<>(true, "FAQs fetched successfully", faqs));
    }
}
