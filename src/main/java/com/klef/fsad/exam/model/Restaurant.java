package com.klef.fsad.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="restaurant")
public class Restaurant
{
    @Id
    private int restaurantId;   // Manual ID

    private String name;
    private String date;
    private String status;
    private String location;
    private String owner;
    private String contact;

    // Default Constructor
    public Restaurant() 
    {
        
    }

    // Parameterized Constructor
    public Restaurant(int restaurantId, String name, String date, String status, String location, String owner, String contact) 
    {
        this.restaurantId = restaurantId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.location = location;
        this.owner = owner;
        this.contact = contact;
    }

    // Getters and Setters

    public int getRestaurantId() 
    {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) 
    {
        this.restaurantId = restaurantId;
    }

    public String getName() 
    {
        return name;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getDate() 
    {
        return date;
    }

    public void setDate(String date) 
    {
        this.date = date;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getLocation() 
    {
        return location;
    }

    public void setLocation(String location) 
    {
        this.location = location;
    }

    public String getOwner() 
    {
        return owner;
    }

    public void setOwner(String owner) 
    {
        this.owner = owner;
    }

    public String getContact() 
    {
        return contact;
    }

    public void setContact(String contact) 
    {
        this.contact = contact;
    }

    @Override
    public String toString() 
    {
        return "Restaurant [restaurantId=" + restaurantId + ", name=" + name + ", date=" + date + ", status=" + status
                + ", location=" + location + ", owner=" + owner + ", contact=" + contact + "]";
    }
}