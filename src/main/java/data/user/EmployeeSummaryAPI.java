package data.user;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Getter
@Builder(toBuilder = true)
public class EmployeeSummaryAPI {

    private int empNumber;

    private String lastName;

    private String firstName;

    private String middleName;

    private String employeeId;

    private String terminationId;
}
