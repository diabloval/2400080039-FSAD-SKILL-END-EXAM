	package com.klef.fsad.exam.model;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Transport 
{
    @Id
    private Integer transportId;   // MUST be manual (no @GeneratedValue)
    private String name;
    private Date date;
    private String status;
}