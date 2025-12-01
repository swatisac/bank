package com.eagle.bank.entity;

import lombok.*;

/*import javax.persistence.Embeddable;*/

//@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Address {
    private String line1;
    private String line2;
    private String line3;
    private String town;
    private String county;
    private String postcode;
}
