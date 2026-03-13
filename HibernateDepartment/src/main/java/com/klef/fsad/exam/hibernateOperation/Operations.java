package com.klef.fsad.exam.hibernateOperation;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import com.klef.fsad.exam.model.Department;
import com.klef.fsad.exam.util.HibernateUtil;

import java.util.Date;

public class Operations 
{

public void insertDepartment()
{

SessionFactory sf = HibernateUtil.getSessionFactory();
Session session = sf.openSession();

session.beginTransaction();

Department d = new Department();
d.setName("CSE");
d.setDescription("Computer Science");
d.setDate(new Date());
d.setStatus("Active");

session.save(d);

session.getTransaction().commit();
session.close();

System.out.println("Department Inserted");

}


public void deleteDepartment(int id)
{

SessionFactory sf = HibernateUtil.getSessionFactory();
Session session = sf.openSession();

session.beginTransaction();

Department d = session.get(Department.class,id);

if(d!=null)
{
session.delete(d);
System.out.println("Department Deleted");
}

session.getTransaction().commit();
session.close();

}

}