package com.imantha.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@ToString
@Setter
@Getter
public class AdminDto {
    private String id;
    private String name;
    private String email;
    private String password;
    private String phoneNumber;
}
