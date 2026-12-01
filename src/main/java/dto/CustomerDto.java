package dto;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDto {
    private String id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String address;
}
