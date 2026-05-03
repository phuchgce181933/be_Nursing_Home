package com.example.nursing_home.model.Enum;

import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum UserRole {
    ADMIN,
    MANAGER,
    DOCTOR,
    NURSE,
    CAREGIVER,
    FAMILY
}
