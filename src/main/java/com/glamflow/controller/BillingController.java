package com.glamflow.controller;

import com.glamflow.model.*;
import com.glamflow.repository.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/billing")
public class BillingController {
    private final InvoiceRepository invRepo;
    private final PaymentRepository payRepo;
    private final AppointmentRepository apptRepo;

    public BillingController(InvoiceRepository invRepo, PaymentRepository payRepo, AppointmentRepository apptRepo) {
        this.invRepo = invRepo; this.payRepo = payRepo; this.apptRepo = apptRepo;
    }

    @GetMapping("/invoices")
    public List<Invoice> listInvoices() { return invRepo.findAll(); }

    @PostMapping("/invoice")
    public ResponseEntity<?> generateInvoice(@RequestBody Map<String, Object> body) {
        Long apptId = ((Number) body.get("appointmentId")).longValue();
        return apptRepo.findById(apptId).map(appt -> {
            double subtotal = appt.getService().getPrice();
            double gst = Math.round(subtotal * 0.18 * 100.0) / 100.0;
            var invoice = Invoice.builder()
                    .appointment(appt).subtotal(subtotal).discount(0).loyaltyRedeemed(0)
                    .gstAmount(gst).total(subtotal + gst).paymentStatus(Invoice.PaymentStatus.UNPAID).build();
            return ResponseEntity.ok(invRepo.save(invoice));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/payment")
    public ResponseEntity<?> recordPayment(@RequestBody Map<String, Object> body) {
        Long invoiceId = ((Number) body.get("invoiceId")).longValue();
        return invRepo.findById(invoiceId).map(inv -> {
            var payment = Payment.builder().invoice(inv).amount(inv.getTotal())
                    .method((String) body.getOrDefault("method", "Cash"))
                    .transactionRef((String) body.get("transactionRef")).build();
            payRepo.save(payment);
            inv.setPaymentStatus(Invoice.PaymentStatus.PAID);
            invRepo.save(inv);
            return ResponseEntity.ok(Map.of("message", "Payment recorded"));
        }).orElse(ResponseEntity.notFound().build());
    }
}
