package api.model.response;

import io.restassured.http.Cookies;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder(toBuilder = true)
public class GetCSRFResponse {

    private String token;

    private Cookies cookies;
}
