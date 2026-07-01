package br.edu.ifsuldeminas.mch.webii.crudmanager.spring.model.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity(name = "cafes")
public class Coffee {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @NotBlank(message = "Nome do café não pode ser vazio.")
    private String name;

    @NotNull(message = "Preço obrigatório.")
    @Min(value = 1, message = "Preço mínimo é 1")
    private Double price;

    @NotBlank(message = "Descrição obrigatória.")
    private String description;

    @NotBlank(message = "Tamanho obrigatório.")
    private String size;

    public Integer getId() { 
    	return id; 
    
    }
    
    public void setId(Integer id) {
    	this.id = id;
    	
    }

    public String getName() { 
    	return name; 
    	
    }
    public void setName(String name) { 
    	this.name = name; 
    	
    }

    public Double getPrice() {
    	return price; 
    	
    }
    public void setPrice(Double price) {
    	this.price = price; 
    	
    }

    public String getDescription() {
    	
    	return description;
    	
    }
    public void setDescription(String description) {
    	
    	this.description = description; 
    	
    }

    public String getSize() { 
    	
    	return size; 
    
    }
    
    public void setSize(String size) { 
    	
    	this.size = size; 
    	
    }
}