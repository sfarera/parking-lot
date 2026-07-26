package com.design.parkinglot.models;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.Date;
@Getter
@Setter
@SuperBuilder
public abstract class BaseModel {
    // whatever common attributes required in all the models can be added in the base model to avoid duplication
    // make it abstract so that no one can create the instance of it

    private Long id;
    // these fields are called audit fields
    private Date createdAt;
    private Date updatedAt;


}
