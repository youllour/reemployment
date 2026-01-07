package com.employment.service.impl;

import com.employment.emptity.Bill;
import com.employment.mapper.BillMapper;
import com.employment.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BillServiceImpl implements BillService {
    
    @Autowired
    private BillMapper billMapper;
    
    public List<Bill> findAll() {
        return billMapper.findAll();
    }
    
    public Bill findById(Integer billId) {
        return billMapper.findById(billId);
    }
    
    public List<Bill> findByObjectId(String billObject, String objectId) {
        return billMapper.findByObjectId(billObject, objectId);
    }
    
    public int save(Bill bill) {
        if (bill.getBillId() == null) {
            return billMapper.insert(bill);
        } else {
            return billMapper.update(bill);
        }
    }
    
    public int delete(Integer billId) {
        return billMapper.delete(billId);
    }
    
    public List<Bill> findAllWithDetails() {
        return billMapper.findAllWithDetails();
    }
    
    public List<Bill> findWithConditions(String billType, String billObject, String objectName, String paymentStatus) {
        return billMapper.findWithConditions(billType, billObject, objectName, paymentStatus);
    }
}