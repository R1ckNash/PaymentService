package com.project.payment.web;

import com.project.payment.service.IPaymentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.net.URI;

@Controller
public class PaymentController {
    private final IPaymentService paymentService;

    @Autowired
    public PaymentController(IPaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("form", new PaymentForm(null, null));
        return "index";
    }

    @PostMapping("/pay")
    public String pay(@Valid @ModelAttribute("form") PaymentForm form, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "index";
        }
        URI redirectUrl = paymentService.createPaymentCheckoutUrl(form.amount(), form.referenceId());
        return "redirect:" + redirectUrl;
    }
}
