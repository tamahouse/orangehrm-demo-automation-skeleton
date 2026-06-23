package api.model.request;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder(toBuilder = true)
public class LoginDto {

    private String _token;

    private String username;

    private String password;
}
