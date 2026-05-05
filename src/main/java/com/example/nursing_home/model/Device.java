package com.example.nursing_home.model;

import com.example.nursing_home.model.Enum.DeviceStatus;
import com.example.nursing_home.model.Enum.DeviceType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "device")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Device {
    // quản lý các thiết bị y tế
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String deviceCode; // mã thiết bị

    private String name;

    @Enumerated(EnumType.STRING)
    private DeviceType type;

    @Enumerated(EnumType.STRING)
    private DeviceStatus status;

    // Gắn vào phòng
    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;

    // Gắn vào giường
    @ManyToOne
    @JoinColumn(name = "bed_id")
    private Bed bed;

    // Gắn vào bệnh nhân( trường nếu sử dụng thiết bị đo nhiệp tim)
    @ManyToOne
    @JoinColumn(name = "resident_id")
    private Resident resident;
}
