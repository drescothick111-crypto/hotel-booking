package com.example.hotel_booking.repository;
import com.example.hotel_booking.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CustomerRepository extends JpaRepository<Customer, Long>{
}
