package dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class DeviceIntakeDto {
    private String repairId;
    private String cmbCustomerName;
    private String cmbDeviceType;
    private  String cmbBrand;
    private String serielNumber;
    private String reportedFault;
    private LocalDate recievedDate;
    private LocalDate completionDate;
    private String assignedTechnician;
    private String serviceCharge;
}
