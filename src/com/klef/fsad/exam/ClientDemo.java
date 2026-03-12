package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

public static void main(String[] args) {

Configuration cfg = new Configuration();
cfg.configure("hibernate.cfg.xml");

SessionFactory sf = cfg.buildSessionFactory();
Session session = sf.openSession();

Transaction tx = session.beginTransaction();

// INSERT RECORD
Ticket t = new Ticket();
t.setId(1);
t.setName("Flight Booking");
t.setDate("12-03-2026");
t.setStatus("Pending");

session.save(t);

System.out.println("Ticket Inserted");

// UPDATE USING HQL
String hql = "update Ticket set name=?1, status=?2 where id=?3";

Query q = session.createQuery(hql);

q.setParameter(1, "Bus Booking");
q.setParameter(2, "Confirmed");
q.setParameter(3, 1);

int result = q.executeUpdate();

System.out.println("Rows Updated : " + result);

tx.commit();

session.close();
sf.close();

}
}