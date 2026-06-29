package org.example.grusanin.controllers;

import lombok.RequiredArgsConstructor;
import org.example.grusanin.entities.Bill;
import org.example.grusanin.service.BillService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/bills")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class BillController {

    private final BillService billService;

    @GetMapping("/apartment/{apartmentId}")
    public ResponseEntity<List<Bill>> getBillsByApartmentId(@PathVariable Long apartmentId) {

        List<Bill> bills = billService.getBillsByApartmentId(apartmentId);
        return ResponseEntity.ok(bills);
    }

    @PostMapping("/apartment/{apartmentId}")
    public ResponseEntity<Bill> createBill(@PathVariable Long apartmentId, @RequestBody Bill billDetails) {
        Bill bill = billService.createBillForApartment(apartmentId, billDetails);
        return ResponseEntity.ok(bill);
    }


    @PutMapping("/{billId}/pay")
    public ResponseEntity<Bill> payBill(@PathVariable Long billId) {
        Bill updatedBill = billService.payBill(billId);
        return ResponseEntity.ok(updatedBill);
    }
}