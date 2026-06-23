package data.user;

import lombok.*;

@Data
@ToString
@Getter
@Builder(toBuilder = true)
public class EmployeeSummary {

    private String id;

    private String firstName;

    private String lastName;
}
