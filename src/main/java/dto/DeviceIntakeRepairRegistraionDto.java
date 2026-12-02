package dto;

import lombok.*;

import java.time.LocalDate;
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class DeviceIntakeRepairRegistraionDto {
    private String repairId;
    private String cmbCustomerName;
    private String cmbType;
    private String brand;
    private String model;
    private String serielNumber;
    private String faultreport;
    private LocalDate recievedDate;
    private LocalDate estimatedCompletionDate;
    private String assignedTechnician;



}
