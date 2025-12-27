package id.co.focusrealm.backend.PageModules.ProfilePage.dto.Request;

import lombok.Data;

@Data
public class RequestChangeEmail {

    private String user_id;
    private String email;

}
