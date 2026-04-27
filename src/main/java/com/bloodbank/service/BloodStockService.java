package com.bloodbank.service;

import com.bloodbank.model.BloodStock;
import com.bloodbank.repository.BloodStockRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BloodStockService {

    @Autowired
    private BloodStockRepository bloodStockRepository;

    public BloodStock saveBloodStock(BloodStock bloodStock) {
        return bloodStockRepository.save(bloodStock);
    }

    public List<BloodStock> getAllBloodStock() {
        return bloodStockRepository.findAll();
    }

    public BloodStock getBloodStockByGroup(String bloodGroup) {
        return bloodStockRepository.findByBloodGroup(bloodGroup);
    }

    public void updateStock(String bloodGroup, int units) {
        BloodStock stock = bloodStockRepository.findByBloodGroup(bloodGroup);
        if (stock != null) {
            stock.setUnits(stock.getUnits() + units);
            bloodStockRepository.save(stock);
        } else {
            BloodStock newStock = new BloodStock();
            newStock.setBloodGroup(bloodGroup);
            newStock.setUnits(units);
            bloodStockRepository.save(newStock);
        }
    }

    public void deleteBloodStock(Long id) {
        bloodStockRepository.deleteById(id);
    }
}