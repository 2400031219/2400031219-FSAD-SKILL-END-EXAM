package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;

public class ClientDemo {

    public static void main(String[] args) {
        SessionFactory sessionFactory = new Configuration().configure().addAnnotatedClass(Supplier.class).buildSessionFactory();

        try {
            Long supplierId = insertSupplier(sessionFactory);
            updateSupplier(sessionFactory, supplierId, "Klef Supplier Updated", "ACTIVE");
        } finally {
            sessionFactory.close();
        }
    }

    public static Long insertSupplier(SessionFactory sessionFactory) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        Supplier supplier = new Supplier(
                "Klef Supplier",
                "Supplier created for FSAD end exam",
                LocalDate.now(),
                "PENDING",
                "supplier@example.com",
                "+1-555-0100"
        );

        Long generatedId = (Long) session.save(supplier);
        transaction.commit();
        session.close();

        System.out.println("Inserted Supplier record with ID: " + generatedId);
        System.out.println("Inserted entity: " + supplier);

        return generatedId;
    }

    public static void updateSupplier(SessionFactory sessionFactory, Long id, String newName, String newStatus) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        Supplier supplier = session.get(Supplier.class, id);
        if (supplier == null) {
            System.out.println("Supplier not found for ID: " + id);
            transaction.rollback();
            session.close();
            return;
        }

        supplier.setName(newName);
        supplier.setStatus(newStatus);
        session.update(supplier);
        transaction.commit();
        session.close();

        System.out.println("Updated Supplier record with ID: " + id);
        System.out.println("Updated entity: " + supplier);
    }
}
