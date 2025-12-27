package id.co.focusrealm.backend.PageModules.LoginPage.dto.request;

import lombok.Data;

@Data
public class RequestInsertUser {

    private String username;
    private String email;
    private String password;

}
