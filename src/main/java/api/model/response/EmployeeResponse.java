package api.model.response;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import data.user.EmployeeSummaryAPI;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponse {

    List<EmployeeSummaryAPI> data;

    @JsonIgnore
    Object meta;

    @JsonIgnore
    List<Object> rels;
}
