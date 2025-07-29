package com.example.edusponsor.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Sponsor {
    @Id
    private String id;

    private String name;
    private String email;
    private String organization;
    private boolean approved;
}
