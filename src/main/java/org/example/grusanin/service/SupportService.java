package org.example.grusanin.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.grusanin.entities.SupportTicket;
import org.example.grusanin.entities.User;
import org.example.grusanin.exeptions.ResourceNotFoundException;
import org.example.grusanin.repositories.SupportTicketRepository;
import org.example.grusanin.repositories.UserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SupportService {
    private final SupportTicketRepository supportTicketRepository;
    private final UserRepository userRepository;

    @Transactional
    public SupportTicket createTicket(Long userId, SupportTicket supportTicket) {

        User user = userRepository.findById(userId).orElseThrow(
                () -> new ResourceNotFoundException("User not found with id: " + userId)
        );


        supportTicket.setUser(user);
        supportTicketRepository.save(supportTicket);

        return supportTicket;

    }

}
