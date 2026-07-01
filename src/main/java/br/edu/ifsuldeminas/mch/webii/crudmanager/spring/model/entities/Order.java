package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@Entity(name = "pedidos")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    private LocalDate date = LocalDate.now();

    @NotBlank(message = "Status obrigatório")
    private String status;

    @ManyToOne(optional = false)
    private Coffee coffee;
    
    @NotBlank(message = "Nome do cliente obrigatório")
    private String customerName;

    @NotNull(message = "Quantidade obrigatória")
    @Min(value = 1)
    private Integer quantity;

    public Integer getId() { 
    	return id; 
    	
    }
    public void setId(Integer id) {
    	this.id = id; 
    	
    }

    public LocalDate getDate() { 
    	
    	return date;
    	
    }
    public void setDate(LocalDate date) { 
    	
    	this.date = date; 
    	
    }

    public String getStatus() { 
    	
    	return status; 
    	
    }
    
    public void setStatus(String status) { 
    	
    	this.status = status; 
    	
    }

    public Coffee getCoffee() { 
    	return coffee;
    	
    }
    public void setCoffee(Coffee coffee) {
    	
    	this.coffee = coffee; 
    	
    }
    
    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}