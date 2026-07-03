package com.demo.dao;

import com.demo.entity.Address;
import java.util.List;

public interface AddressDAO {


    Address save(Address address);
    Address findById(int id);

    List<Address> findAll();

    List<Address> findByCity(String city);

    List<Address> findByState(String state);
    List<Address> findByZipCode(String zipCode);

    Address update(Address address);
    boolean deleteById(int id);
    boolean delete(Address address);
    boolean existsById(int id);
    long count();
}
