package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {

        Company company = new Company();
        company.setCompanyId(2);
        company.setCompanyName("YClab");

        Employee employee1 = new Employee();
        employee1.setEmployeeId(104);
        employee1.setEmployeeName("Chris");

        Employee employee2 = new Employee();
        employee2.setEmployeeId(103);
        employee2.setEmployeeName("Paul");

        List<Employee> eList = new ArrayList<>();
        eList.add(employee1);
        eList.add(employee2);

        company.setEmp(eList);

        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Company.class);
        cfg.addAnnotatedClass(Employee.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction tran = session.beginTransaction();

        session.save(company);
        session.save(employee1);
        session.save(employee2);

        tran.commit();
        session.close();
        sf.close();

        System.out.println("Data saved successfully!");
    }
}
