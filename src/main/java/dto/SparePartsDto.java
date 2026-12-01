package dto;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class SparePartsDto {
    private String id;
    private String name;
    private String cmbCategory;
    private String compatibleDevice;
    private Integer unitPrice;
    private Integer quantity;

}
