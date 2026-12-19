package com.example.backend.common;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {
    @NonNull
    private String message;

    @NonNull
    private String code;
}
