package com.courier.controller;

import com.courier.model.Quote;
import com.courier.service.QuoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/quote")
@CrossOrigin(origins = "http://localhost:3000")
public class QuoteController {

    @Autowired
    private QuoteService quoteService;

    @PostMapping("/calculate")
    public Quote calculateQuote(@RequestBody Quote request) {
        return quoteService.calculateQuote(request);
    }
}
