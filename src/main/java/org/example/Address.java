package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@Getter
@Setter
public class Address {
    private int streetNo;
    private String street;
    private String city;
    private Province province;
    private String postalCode;

    public enum Province {
        NL, PE, NS, NB, QC, ON, MB, SK, AB, BC, YT, NT, NU
    }

    public Address(int streetNo, String street, String city, Province province, String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.streetNo = streetNo;
            this.street = street;
            this.city = city;
            this.province = province;
            this.postalCode = postalCode.toUpperCase();
        } else {
            this.streetNo = -1;
            this.street = null;
            this.city = null;
            this.province = null;
            this.postalCode = null;
        }

    }

    /**
     * Checks if a postal code is valid
     * @param postalCode The postal code to check
     * @return True if the postal code valid else returns false
     */
    private static boolean isPostalCodeValid(String postalCode) {
        if (postalCode.length() != 6) {
            return false;
        }

        for (int i = 0; i < 6; i++) {
            if (i % 2 == 0 && Character.isLetter(postalCode.charAt(i))) {
                continue;
            } else if (i % 2 == 1 && Character.isDigit(postalCode.charAt(i))) {
                continue;
            }

            return false;
        }

        return true;
    }
}
