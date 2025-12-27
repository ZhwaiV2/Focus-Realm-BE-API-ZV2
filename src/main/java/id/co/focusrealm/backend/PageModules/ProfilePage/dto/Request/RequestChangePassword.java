package id.co.focusrealm.backend.PageModules.ProfilePage.dto.Request;

import lombok.Data;

@Data
public class RequestChangePassword {

    private String user_id;
    private String username;
    private String old_password;
    private String new_password;

}
