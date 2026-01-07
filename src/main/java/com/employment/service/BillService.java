package com.employment.service;

import com.employment.emptity.Bill;

import java.util.List;

public interface BillService {

    public List<Bill> findAll();

    public Bill findById(Integer billId);

    public List<Bill> findByObjectId(String billObject, String objectId);

    public int save(Bill bill);

    public int delete(Integer billId);
    
    public List<Bill> findAllWithDetails();
    
    public List<Bill> findWithConditions(String billType, String billObject, String objectName, String paymentStatus);
}