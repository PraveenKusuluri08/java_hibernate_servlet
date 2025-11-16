package com.praveenkusuluri;

import com.praveenkusuluri.HibernateUtil;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.io.IOException;

@WebServlet("/addEmployee")
public class EmployeeServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String designation = request.getParameter("designation");
        Double salary = Double.parseDouble(request.getParameter("salary"));
        String department = request.getParameter("department");
        Integer experience = Integer.parseInt(request.getParameter("experience"));

        System.out.println(name);
        System.out.println(designation);
        System.out.println(salary);
        System.out.println(department);
        System.out.println(experience);

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Employee employee = new Employee(name, designation, salary, department, experience);
        session.persist(employee);

        tx.commit();
        session.close();

        response.setStatus(HttpServletResponse.SC_OK);
    }
}
