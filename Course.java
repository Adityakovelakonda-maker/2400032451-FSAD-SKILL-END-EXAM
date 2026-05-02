package com.klef.fsad.exam;

import jakarta.persistence.*;
import java.util.Date;

@Entity
public class Course
{
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private int id;

 private String name;
 private String description;

 @Temporal(TemporalType.DATE)
 private Date date;

 private String status;

 public Course() {}

 public Course(String n,String d,Date dt,String s)
 {
  name=n; description=d; date=dt; status=s;
 }

 public int getId(){return id;}
 public String getName(){return name;}
 public String getDescription(){return description;}
 public Date getDate(){return date;}
 public String getStatus(){return status;}
}