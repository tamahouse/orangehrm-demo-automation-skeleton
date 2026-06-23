package data.installer;

import data.user.LoginUserData;
import lombok.Getter;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder(toBuilder = true)
public class InstallerAdminData extends LoginUserData {

    private String employeeName;

    private String lastName;

    private String email;

    private String contactNumber;

    private String confirmPassword;
}
