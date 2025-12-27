package id.co.focusrealm.backend.PageModules.HomePage;

import id.co.focusrealm.backend.PageModules.HomePage.dto.Request.RequestFetchHomePageData;
import id.co.focusrealm.backend.PageModules.HomePage.dto.Response.ResponseFetchHomePageData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Slf4j
@Controller
@RequestMapping(path = "/home_page")
public class HomePageController {

    @Autowired
    private HomePageService homePageService;

    @PostMapping("/fetch_home_page_data_by_user_id")
    public @ResponseBody ResponseFetchHomePageData fetchHomePageDataByUserId(@RequestBody RequestFetchHomePageData requestFetchHomePageData, @AuthenticationPrincipal Jwt jwt) {
        try {
            log.info("Entering HomePage, fetchHomePageDataByUserId");
            requestFetchHomePageData.setUser_id(jwt.getSubject());
            return homePageService.fetchHomePageDataByUserId(requestFetchHomePageData);
        } catch (Exception e) {
            log.error("Error At HomePageController fetchHomePageDataByUserId");
            throw new RuntimeException(e);
        }
    }

}
