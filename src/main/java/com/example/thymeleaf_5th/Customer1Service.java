package com.example.thymeleaf_5th;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Customer1Service {
    

    @Autowired
    private Customeer1Repository cr;

     public void savecustomer(Customer1 c)
    {
        cr.save(c);
    }

    public List<Customer1> getAllCustomer()
    {
         return cr.findAll();
    }

    public void DeleteDAta(int i)
    {
        cr.deleteById(i);
    }
}
