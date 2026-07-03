package com.demo.service;

import com.demo.entity.Address;
import java.util.List;

public interface AddressService {

    Address createAddress(Address address);

   
    Address getAddressById(int id);

    
    List<Address> getAllAddresses();

    
    List<Address> getAddressesByCity(String city);

    List<Address> getAddressesByState(String state);

    List<Address> getAddressesByZipCode(String zipCode);

 
    Address updateAddress(Address address);

    
    boolean deleteAddress(int id);

    boolean addressExists(int id);

   
    long getTotalAddressCount();


    List<String> getUniqueCities();


    List<String> getUniqueStates();
}
