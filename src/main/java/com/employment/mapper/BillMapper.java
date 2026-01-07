package com.employment.mapper;

import com.employment.emptity.Bill;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface BillMapper {
    
    @Select("SELECT * FROM bill")
    List<Bill> findAll();
    
    @Select("SELECT * FROM bill WHERE bill_id = #{billId}")
    Bill findById(Integer billId);
    
    @Select("SELECT * FROM bill WHERE bill_object = #{billObject} AND object_id = #{objectId}")
    List<Bill> findByObjectId(@Param("billObject") String billObject, @Param("objectId") String objectId);
    
    @Insert("INSERT INTO bill(bill_type, bill_object, object_id, payment_status, amount, " +
            "payment_date, generate_date) VALUES(#{billType}, #{billObject}, #{objectId}, " +
            "#{paymentStatus}, #{amount}, #{paymentDate}, #{generateDate})")
    @Options(useGeneratedKeys = true, keyProperty = "billId")
    int insert(Bill bill);
    
    @Update("UPDATE bill SET payment_status=#{paymentStatus}, payment_date=#{paymentDate} " +
            "WHERE bill_id=#{billId}")
    int update(Bill bill);
    
    @Delete("DELETE FROM bill WHERE bill_id = #{billId}")
    int delete(Integer billId);
    
    List<Bill> findAllWithDetails();
    
    List<Bill> findWithConditions(@Param("billType") String billType,
                                      @Param("billObject") String billObject, 
                                      @Param("objectName") String objectName, 
                                      @Param("paymentStatus") String paymentStatus);
}