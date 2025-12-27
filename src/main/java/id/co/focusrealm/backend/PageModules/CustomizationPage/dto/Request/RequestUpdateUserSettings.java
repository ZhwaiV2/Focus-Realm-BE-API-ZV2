package id.co.focusrealm.backend.PageModules.CustomizationPage.dto.Request;

import lombok.Data;

@Data
public class RequestUpdateUserSettings {

    private String user_id;
    private String newUsedCharacterId;
    private String newUsedSceneryId;

}
