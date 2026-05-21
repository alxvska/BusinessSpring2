package org.barakholka.entity;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.barakholka.enums.BarakhloCategory;
import org.barakholka.enums.BarakhloState;

public class Barakhlo {
    private Long id;
    @NotBlank(message = "Name is mandatory")
    private String name;
    private BarakhloCategory category;
    private BarakhloState state;

    @NotNull
    @Size(min = 10, max = 200, message = "Try writing a basic description (min 10 symbols), so you have a chance to sell your stuff, max is < 200 symbols.")
    private String description;

    @Min(value = 1, message = "Price must be at least 1")
    private Double price;


    public Barakhlo(Long id, String name,BarakhloCategory category, BarakhloState state, String description, Double price) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.state = state;
        this.description = description;
        this.price = price;
    }

public Long getId () {
    return id;
}

public void setId (Long id) {
    this.id = id;
}

public String getName (){
    return name;
}

public void setName (String name){
    this.name=name;
}

public BarakhloCategory getCategory (){
        return category;
    }
    public void setCategory (BarakhloCategory category){
        this.category=category;
    }
public BarakhloState getState (){
    return state;
}

public void setState (BarakhloState state){
    this.state=state;
}

public String getDescription (){
    return description;
}

public void setDescription (String description) {
    this.description=description;
}

public Double getPrice () {
    return price;
}

public void setPrice (Double price) {
    this.price=price;
}
}
