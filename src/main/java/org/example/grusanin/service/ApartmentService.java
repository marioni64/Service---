package org.example.grusanin.service;

import lombok.RequiredArgsConstructor;
import org.example.grusanin.entities.Apartment;
import org.example.grusanin.entities.User;
import org.example.grusanin.exeptions.BusinessValidationException;
import org.example.grusanin.exeptions.ResourceNotFoundException;
import org.example.grusanin.repositories.ApartmentRepository;
import org.example.grusanin.repositories.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ApartmentService {

    private final ApartmentRepository apartmentRepository;
    private final UserRepository userRepository;



    @Transactional(readOnly = true)
    public List<Apartment> getApartmentByUserID(Long userId) {
        return apartmentRepository.findByUserId(userId);
    }


    @Transactional
    public Apartment addApartment(Long userId, Apartment apartment) {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new BusinessValidationException("User not found with id: " + userId)
        );

        apartment.setUser(user);

        if(apartment.getDebt() == null){
            apartment.setDebt(BigDecimal.ZERO);
        }

        return apartmentRepository.save(apartment);


    }

    @Transactional
    public void deleteApartment(Long id) {
        if (!apartmentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Apartment not found with id: " + id);
        }
        apartmentRepository.deleteById(id);
    }




}
