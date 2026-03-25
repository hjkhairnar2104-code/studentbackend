package org.example.studentassignment.payload.response;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthResponse {

    private boolean success;
    private String message;
    private Long userId;
    private String role;
    private String token;
    private Integer year;
    private Boolean profileComplete;

}