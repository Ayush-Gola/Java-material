package com.demo.service;

import com.demo.dao.AddressDAO;
import com.demo.dao.AddressDAOImpl;
import com.demo.entity.Address;
import java.util.List;
import java.util.stream.Collectors;

public class AddressServiceImpl implements AddressService {

    private final AddressDAO addressDAO;

    public AddressServiceImpl() {
        this.addressDAO = new AddressDAOImpl();
    }

    // Constructor for dependency injection (if needed for testing)
    public AddressServiceImpl(AddressDAO addressDAO) {
        this.addressDAO = addressDAO;
    }

    @Override
    public Address createAddress(Address address) {
        if (address == null) {
            throw new IllegalArgumentException("Address cannot be null");
        }

        // Validate required fields
        if (address.getStreet() == null || address.getStreet().trim().isEmpty()) {
            throw new IllegalArgumentException("Street is required");
        }

        if (address.getCity() == null || address.getCity().trim().isEmpty()) {
            throw new IllegalArgumentException("City is required");
        }

        if (address.getState() == null || address.getState().trim().isEmpty()) {
            throw new IllegalArgumentException("State is required");
        }

        if (address.getZipCode() == null || address.getZipCode().trim().isEmpty()) {
            throw new IllegalArgumentException("Zip code is required");
        }

        return addressDAO.save(address);
    }

    @Override
    public Address getAddressById(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Address ID must be positive");
        }
        return addressDAO.findById(id);
    }

    @Override
    public List<Address> getAllAddresses() {
        return addressDAO.findAll();
    }

    @Override
    public List<Address> getAddressesByCity(String city) {
        if (city == null || city.trim().isEmpty()) {
            throw new IllegalArgumentException("City cannot be null or empty");
        }
        return addressDAO.findByCity(city);
    }

    @Override
    public List<Address> getAddressesByState(String state) {
        if (state == null || state.trim().isEmpty()) {
            throw new IllegalArgumentException("State cannot be null or empty");
        }
        return addressDAO.findByState(state);
    }

    @Override
    public List<Address> getAddressesByZipCode(String zipCode) {
        if (zipCode == null || zipCode.trim().isEmpty()) {
            throw new IllegalArgumentException("Zip code cannot be null or empty");
        }
        return addressDAO.findByZipCode(zipCode);
    }

    @Override
    public Address updateAddress(Address address) {
        if (address == null) {
            throw new IllegalArgumentException("Address cannot be null");
        }

        if (address.getId() <= 0) {
            throw new IllegalArgumentException("Address ID must be positive for update");
        }

        // Check if address exists
        if (!addressDAO.existsById(address.getId())) {
            throw new IllegalArgumentException("Address with ID " + address.getId() + " does not exist");
        }

        // Validate required fields
        if (address.getStreet() == null || address.getStreet().trim().isEmpty()) {
            throw new IllegalArgumentException("Street is required");
        }

        if (address.getCity() == null || address.getCity().trim().isEmpty()) {
            throw new IllegalArgumentException("City is required");
        }

        if (address.getState() == null || address.getState().trim().isEmpty()) {
            throw new IllegalArgumentException("State is required");
        }

        if (address.getZipCode() == null || address.getZipCode().trim().isEmpty()) {
            throw new IllegalArgumentException("Zip code is required");
        }

        return addressDAO.update(address);
    }

    @Override
    public boolean deleteAddress(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Address ID must be positive");
        }
        return addressDAO.deleteById(id);
    }

    @Override
    public boolean addressExists(int id) {
        if (id <= 0) {
            return false;
        }
        return addressDAO.existsById(id);
    }

    @Override
    public long getTotalAddressCount() {
        return addressDAO.count();
    }

    @Override
    public List<String> getUniqueCities() {
        List<Address> addresses = addressDAO.findAll();
        return addresses.stream()
                .map(Address::getCity)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    @Override
    public List<String> getUniqueStates() {
        List<Address> addresses = addressDAO.findAll();
        return addresses.stream()
                .map(Address::getState)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }
}
