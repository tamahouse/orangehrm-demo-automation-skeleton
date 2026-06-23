package data.user;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.ToString;

@Data
@ToString
@Getter
@Builder(toBuilder = true)
public class EmployeeData {

    private String id;

    private String firstName;

    private String lastName;
}
