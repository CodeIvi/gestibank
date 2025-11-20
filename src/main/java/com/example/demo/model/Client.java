package com.example.demo.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Client {
    private long id;
    private String nombre;
    private String direccion;
    private String telefono;
    private String fecha_nacimiento;
}
