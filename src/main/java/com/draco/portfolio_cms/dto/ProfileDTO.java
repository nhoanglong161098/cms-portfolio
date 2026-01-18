package com.draco.portfolio_cms.dto;

import com.draco.portfolio_cms.entity.MediaEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProfileDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private MediaEntity avatar;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
