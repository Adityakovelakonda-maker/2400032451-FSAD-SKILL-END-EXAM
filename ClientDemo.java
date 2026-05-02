package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo
{
 public static void main(String[] args)
 {
  SessionFactory sf = new Configuration().configure().buildSessionFactory();
  Session s = sf.openSession();
  Transaction tx = s.beginTransaction();

  Course c = new Course("Java","Course",new Date(),"Active");
  int id = (int)s.save(c);

  tx.commit();

  Course c1 = s.get(Course.class,id);

  System.out.println("Inserted ID="+id);
  System.out.println("Name="+c1.getName());

  s.close();
  sf.close();
 }
}

