package id.co.focusrealm.backend.PageModules.CustomizationPage;

import id.co.focusrealm.backend.PageModules.CustomizationPage.dto.Request.RequestFetchCustomizationPage;
import id.co.focusrealm.backend.PageModules.CustomizationPage.dto.Request.RequestUpdateUserSettings;
import id.co.focusrealm.backend.PageModules.CustomizationPage.dto.Response.ResponseFetchCustomizationPage;
import id.co.focusrealm.backend.PageModules.CustomizationPage.dto.Response.ResponseUpdateUserSettings;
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
@RequestMapping("/customization_page")
public class CustomizationPageController {

    @Autowired
    private CustomizationPageService customizationPageService;

    @PostMapping("/fetch_customization_page_by_user_id")
    public @ResponseBody ResponseFetchCustomizationPage fetchCustomizationPageById(@RequestBody RequestFetchCustomizationPage requestFetchCustomizationPage, @AuthenticationPrincipal Jwt jwt) {
        try {
            requestFetchCustomizationPage.setUser_id(jwt.getSubject());
            return customizationPageService.fetchCustomizationPageById(requestFetchCustomizationPage);
        } catch (Exception e) {
            log.error("Error At CustomizationPageController fetchCustomizationPageById");
            throw new RuntimeException(e);
        }
    }

    @PostMapping("/update_user_settings")
    public @ResponseBody ResponseUpdateUserSettings updateUserSettings(@RequestBody RequestUpdateUserSettings requestUpdateUserSettings, @AuthenticationPrincipal Jwt jwt) {
        try {
            requestUpdateUserSettings.setUser_id(jwt.getSubject());
            return customizationPageService.updateUserSettings(requestUpdateUserSettings);
        } catch (Exception e) {
            log.error("Error At CustomizationPageController updateUserSettings");
            throw new RuntimeException(e);
        }
    }

}
