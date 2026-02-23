package com.AI.Code.Reviewer.controller;


import com.AI.Code.Reviewer.model.CodeReviewRequest;
import com.AI.Code.Reviewer.service.CodeReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/review")
public class CodeReviewController {

    @Autowired
    private CodeReviewService service;

    @PostMapping
    public String reviewCode(@RequestBody CodeReviewRequest request) {
        return service.reviewCode(request.getCode());
    }
}
