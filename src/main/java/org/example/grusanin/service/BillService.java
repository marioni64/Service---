package org.example.grusanin.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.grusanin.bool.StatusBill;
import org.example.grusanin.entities.Apartment;
import org.example.grusanin.entities.Bill;
import org.example.grusanin.exeptions.BusinessValidationException;
import org.example.grusanin.exeptions.ResourceNotFoundException;
import org.example.grusanin.repositories.ApartmentRepository;
import org.example.grusanin.repositories.BillRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BillService {
    private final BillRepository billRepository;
    private final ApartmentRepository apartmentRepository;


    @Transactional
    public List<Bill> getBillsByApartmentId(Long apartmentId) {
        return billRepository.findByApartmentId(apartmentId);
    }


    @Transactional
    public Bill createBillForApartment(Long apartmentId, Bill billDetails) {
        Apartment apartment = apartmentRepository.findById(apartmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Квартира не найдена"));

        billDetails.setApartment(apartment);
        billDetails.setStatus(StatusBill.UNPAID);



        BigDecimal currentDebt = apartment.getDebt() != null ? apartment.getDebt() : BigDecimal.ZERO;
        BigDecimal billAmount = billDetails.getAmount() != null ? billDetails.getAmount() : BigDecimal.ZERO;

        apartment.setDebt(currentDebt.add(billAmount));

        apartmentRepository.save(apartment);
        return billRepository.save(billDetails);
    }


    @Transactional
    public Bill payBill(Long billId) {

        Bill bill = billRepository.findByIdForUpdate(billId)
                .orElseThrow(() -> new BusinessValidationException("Счет с ID " + billId + " не найден"));

        if (bill.getStatus() == StatusBill.PAID) {
            return bill;
        }
        bill.setStatus(StatusBill.PAID);

        Apartment apartment = bill.getApartment();
        if (apartment != null) {
            BigDecimal currentDebt = apartment.getDebt() != null ? apartment.getDebt() : BigDecimal.ZERO;
            BigDecimal billAmount = bill.getAmount() != null ? bill.getAmount() : BigDecimal.ZERO;

            BigDecimal updatedDebt = currentDebt.subtract(billAmount);

            apartment.setDebt(updatedDebt);

            apartmentRepository.save(apartment);
        }

        return billRepository.save(bill);
    }
}