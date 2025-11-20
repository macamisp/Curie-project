package com.courier.service;

import com.courier.model.Quote;
import com.courier.repository.QuoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class QuoteService {

    @Autowired
    private QuoteRepository quoteRepository;

    public Quote calculateQuote(Quote request) {
        double baseRate = "express".equalsIgnoreCase(request.getServiceType()) ? 50.0 : 20.0;
        double weightCost = request.getWeight() * 2.5;
        double total = baseRate + weightCost;

        request.setPrice(total);
        request.setEstimatedDelivery("express".equalsIgnoreCase(request.getServiceType()) ? "1-2 Days" : "3-5 Days");

        // Save to database
        return quoteRepository.save(request);
    }
}
