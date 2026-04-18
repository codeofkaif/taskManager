package com.taskManager.taskManagerAPI.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;

import java.time.LocalDate;
import java.util.Date;

@Data
@AllArgsConstructor

@NoArgsConstructor
public class taskDto {
    private Long id;
    private String name;
    private String description;
    private String responsible;
    private LocalDate date;



}
