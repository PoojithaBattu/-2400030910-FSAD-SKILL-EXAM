package com.klef.fsad.exam.model;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name="department")
public class Department 
{

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;

private String name;
private String description;
private Date date;
private String status;

public Department(){}

public void setName(String name) {
this.name = name;
}

public void setDescription(String description) {
this.description = description;
}

public void setDate(Date date) {
this.date = date;
}

public void setStatus(String status) {
this.status = status;
}

}