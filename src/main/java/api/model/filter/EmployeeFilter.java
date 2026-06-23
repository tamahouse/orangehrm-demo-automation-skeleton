package api.model.filter;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Getter
@Builder(toBuilder = true)
public class EmployeeFilter {

    private String employeeId;

    private String firstName;

    private String lastName;
}
