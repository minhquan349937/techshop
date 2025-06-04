package com.example.techshop.domain.request;

import com.example.techshop.domain.CartDetail;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class PaymentRequest {
    private List<CartDetail> cartDetails;
    private String description;
    private String returnUrl;
    private String cancelUrl;
}
