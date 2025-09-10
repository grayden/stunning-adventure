package com.graydens.spring_playground.entities;

import org.springframework.data.rest.core.annotation.RestResource;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Library {

  @Id
  @GeneratedValue
  private long id;

  @Column
  private String name;

  @OneToOne
  @JoinColumn(name = "address_id")
  @RestResource(path = "libraryAddress", rel = "address")
  private Address address;

  public Library() {
  }
  public Library(String name, Address address) {
    this.name = name;
    this.address = address;
  }
  public long getId() {
    return id;
  }
  public void setId(long id) {
    this.id = id;
  }
  public String getName() {
    return name;
  }
  public void setName(String name) {
    this.name = name;
  }
  public Address getAddress() {
    return address;
  }
  public void setAddress(Address address) {
    this.address = address;
  }
}