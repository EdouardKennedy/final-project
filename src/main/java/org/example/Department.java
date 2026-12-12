package org.example;


import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import util.Util;

@ToString
@EqualsAndHashCode
@Getter
public class Department {
    private String departmentId;
    @Setter private String departmentName;
    private static int nextId = 1;

    public Department(String departmentName) {
        this.departmentId = String.format("D%02d", nextId++);
        if (isDepartmentNameValid(departmentName)) {
            Util util = new Util();
            this.departmentName = util.toTitleCase(departmentName);
        } else {
            this.departmentName = null;
        }
    }

    /**
     * Checks if the department name is valid
     * @param departmentName The department name to check
     * @return True if the name is valid else returns false
     */
    private static boolean isDepartmentNameValid(String departmentName) {
        for (char c : departmentName.toCharArray()) {
            if (!Character.isLetter(c) && c != ' ') {
                return false;
            }
        }

        return true;
    }
}
