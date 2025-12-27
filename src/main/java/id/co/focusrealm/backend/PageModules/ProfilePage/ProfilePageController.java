package id.co.focusrealm.backend.PageModules.ProfilePage;

import id.co.focusrealm.backend.PageModules.ProfilePage.dto.Request.RequestChangeEmail;
import id.co.focusrealm.backend.PageModules.ProfilePage.dto.Request.RequestChangePassword;
import id.co.focusrealm.backend.PageModules.ProfilePage.dto.Request.RequestChangeUsername;
import id.co.focusrealm.backend.PageModules.ProfilePage.dto.Request.RequestFetchProfilePageData;
import id.co.focusrealm.backend.PageModules.ProfilePage.dto.Response.ResponseChangeEmail;
import id.co.focusrealm.backend.PageModules.ProfilePage.dto.Response.ResponseChangePassword;
import id.co.focusrealm.backend.PageModules.ProfilePage.dto.Response.ResponseChangeUsername;
import id.co.focusrealm.backend.PageModules.ProfilePage.dto.Response.ResponseFetchProfilePageData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@Slf4j
@RequestMapping(path = "/profile_page")
public class ProfilePageController {

    @Autowired
    private ProfilePageService profilePageService;

        @PostMapping("/fetch_profile_page_data")
    public @ResponseBody ResponseFetchProfilePageData fetchProfilePageData(@RequestBody RequestFetchProfilePageData requestFetchProfilePageData, @AuthenticationPrincipal Jwt jwt) {
        try {
            requestFetchProfilePageData.setUser_id(jwt.getSubject());
            return profilePageService.fetchProfilePageData(requestFetchProfilePageData);
        } catch (Exception e) {
            log.error("Error At ProfilePageController fetchProfilePageData");
            throw new RuntimeException(e);
        }
    }

    @PostMapping("/change_username")
    public @ResponseBody ResponseChangeUsername changeUserName(@RequestBody RequestChangeUsername requestChangeUsername, @AuthenticationPrincipal Jwt jwt) {
        try {
            requestChangeUsername.setUser_id(jwt.getSubject());
            return profilePageService.changeUserName(requestChangeUsername);
        } catch (Exception e) {
            log.error("Error At ProfilePageController changeUserName");
            throw new RuntimeException(e);
        }
    }

    @PostMapping("/change_password")
    public @ResponseBody ResponseChangePassword changePassword(@RequestBody RequestChangePassword requestChangePassword, @AuthenticationPrincipal Jwt jwt) {
        try {
            requestChangePassword.setUser_id(jwt.getSubject());
            return profilePageService.changePassword(requestChangePassword);
        } catch (Exception e) {
            log.error("Error At ProfilePageController changePassword");
            throw new RuntimeException(e);
        }
    }

    @PostMapping("/change_email")
    public @ResponseBody ResponseChangeEmail changeEmail(@RequestBody RequestChangeEmail requestChangeEmail, @AuthenticationPrincipal Jwt jwt) {
        try {
            requestChangeEmail.setUser_id(jwt.getSubject());
            return profilePageService.changeEmail(requestChangeEmail);
        } catch (Exception e) {
            log.error("Error At ProfilePageController changeEmail");
            throw new RuntimeException(e);
        }
    }

}
