package com.example.hospitalmanagement.dto;

import com.example.hospitalmanagement.entity.type.BloodgroupType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class BloodGroupCountResponse {
    private BloodgroupType bloodgroupType;
    private Long Count;
}
