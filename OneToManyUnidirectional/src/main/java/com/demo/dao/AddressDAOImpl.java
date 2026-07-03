package com.demo.dao;

import com.demo.entity.Address;
import com.demo.util.DBUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class AddressDAOImpl implements AddressDAO {

    @Override
    public Address save(Address address) {
        EntityManager em = DBUtil.getEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();
            em.persist(address);
            transaction.commit();
            return address;
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException("Error saving address: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    @Override
    public Address findById(int id) {
        EntityManager em = DBUtil.getEntityManager();
        try {
            return em.find(Address.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public List<Address> findAll() {
        EntityManager em = DBUtil.getEntityManager();
        try {
            TypedQuery<Address> query = em.createQuery("SELECT a FROM Address a", Address.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Address> findByCity(String city) {
        EntityManager em = DBUtil.getEntityManager();
        try {
            TypedQuery<Address> query = em.createQuery(
                    "SELECT a FROM Address a WHERE a.city = :city", Address.class);
            query.setParameter("city", city);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Address> findByState(String state) {
        EntityManager em = DBUtil.getEntityManager();
        try {
            TypedQuery<Address> query = em.createQuery(
                    "SELECT a FROM Address a WHERE a.state = :state", Address.class);
            query.setParameter("state", state);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Address> findByZipCode(String zipCode) {
        EntityManager em = DBUtil.getEntityManager();
        try {
            TypedQuery<Address> query = em.createQuery(
                    "SELECT a FROM Address a WHERE a.zipCode = :zipCode", Address.class);
            query.setParameter("zipCode", zipCode);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public Address update(Address address) {
        EntityManager em = DBUtil.getEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();
            Address updatedAddress = em.merge(address);
            transaction.commit();
            return updatedAddress;
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException("Error updating address: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    @Override
    public boolean deleteById(int id) {
        EntityManager em = DBUtil.getEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();
            Address address = em.find(Address.class, id);
            if (address != null) {
                em.remove(address);
                transaction.commit();
                return true;
            }
            transaction.rollback();
            return false;
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException("Error deleting address: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    @Override
    public boolean delete(Address address) {
        if (address == null || address.getId() == 0) {
            return false;
        }
        return deleteById(address.getId());
    }

    @Override
    public boolean existsById(int id) {
        EntityManager em = DBUtil.getEntityManager();
        try {
            TypedQuery<Long> query = em.createQuery(
                    "SELECT COUNT(a) FROM Address a WHERE a.address_id = :id", Long.class);
            query.setParameter("id", id);
            return query.getSingleResult() > 0;
        } finally {
            em.close();
        }
    }

    @Override
    public long count() {
        EntityManager em = DBUtil.getEntityManager();
        try {
            TypedQuery<Long> query = em.createQuery("SELECT COUNT(a) FROM Address a", Long.class);
            return query.getSingleResult();
        } finally {
            em.close();
        }
    }
}
