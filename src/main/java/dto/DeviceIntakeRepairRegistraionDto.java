package dto;

import lombok.*;

import java.util.Date;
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
    private Date recievedDate;
    private Date estimatedCompletionDate;
    private String assignedTechnician;



}
