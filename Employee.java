package com;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {

 @Id
 private int id;
 private String name;
 private String gender;
 private double sal;
 private String job;

 public int getId() {
  return id;
 }

 public void setId(int id) {
  this.id = id;
 }

 public String getName() {
  return name;
 }

 public void setName(String name) {
  this.name = name;
 }

 public String getGender() {
  return gender;
 }

 public void setGender(String gender) {
  this.gender = gender;
 }

 public double getSal() {
  return sal;
 }

 public void setSal(double sal) {
  this.sal = sal;
 }

 public String getJob() {
  return job;
 }

 public void setJob(String job) {
  this.job = job;
 }

 @Override
 public String toString() {
  return "Employee [id=" + id + ", name=" + name + ", gender=" + gender + ", sal=" + sal + ", job=" + job + "]";
 }
 

}
