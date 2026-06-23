package data.user;

import lombok.Data;
import lombok.Getter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Data
@ToString
@Getter
@SuperBuilder(toBuilder = true)
public class LoginUserData {

    private String username;

    private String password;
}
