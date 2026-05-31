package com.excelr.ems.model;

import java.util.List;


import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="admin_table")
public class Admin {
    @Id
   @Column(name = "admin_id")
    private long id;
@Column(name="admin_name",nullable = false)
    private String name;

    @Column(name="admin_username",nullable = false,unique = true)
    private String username;

    @Column(name="admin_password",nullable = false)
    private String password;

    @Column(name="admin_email",nullable = false,unique = true)
    private String email;

    @Column(name="admin_contact",nullable=false,unique=true)
    private String contact;

    

    @OneToMany(mappedBy = "admin",cascade=CascadeType.ALL)
    private List<Employee>employees;

    @OneToMany(mappedBy = "assignedByAdmin",cascade = CascadeType.ALL)
    private List<Leave>leavesAssigned;
    

     

    public Long getId() {
        return  id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    
    
     public List<Leave> getLeavesAssigned() {
        return leavesAssigned;
    }

    public void setLeavesAssigned(List<Leave> leavesAssigned) {
        this.leavesAssigned = leavesAssigned;
    }

     @Override
    public String toString() {
        return "Admin [id=" + id + ", name=" + name + ", username=" + username + ", password=" + password + ", email="
                + email + ", contact=" + contact + ", employees=" + employees + ", leavesAssigned=" + leavesAssigned
                + "]";
    }

   
}
