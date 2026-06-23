package data.installer;

import enums.Country;
import enums.Language;
import enums.Timezone;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder(toBuilder = true)
public class InstallerDatabaseData {

    private String organizationName;

    private Country country;

    private Language language;

    private Timezone timezone;
}
