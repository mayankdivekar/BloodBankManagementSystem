package com.bloodbank.service;

import com.bloodbank.model.BloodRequest;
import com.bloodbank.repository.BloodRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BloodRequestService {

    @Autowired
    private BloodRequestRepository bloodRequestRepository;

    public BloodRequest saveRequest(BloodRequest request) {
        return bloodRequestRepository.save(request);
    }

    public List<BloodRequest> getAllRequests() {
        return bloodRequestRepository.findAll();
    }

    public BloodRequest getRequestById(Long id) {
        return bloodRequestRepository.findById(id).orElse(null);
    }

    public List<BloodRequest> getPendingRequests() {
        return bloodRequestRepository.findByStatus("PENDING");
    }

    public void updateStatus(Long id, String status) {
        BloodRequest request = bloodRequestRepository.findById(id).orElse(null);
        if (request != null) {
            request.setStatus(status);
            bloodRequestRepository.save(request);
        }
    }

    public void deleteRequest(Long id) {
        bloodRequestRepository.deleteById(id);
    }
}
