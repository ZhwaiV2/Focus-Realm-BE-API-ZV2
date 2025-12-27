package id.co.focusrealm.backend.PageModules.TimerPage;

import id.co.focusrealm.backend.PageModules.TimerPage.dto.Request.RequestFetchTimerPage;
import id.co.focusrealm.backend.PageModules.TimerPage.dto.Response.ResponseFetchTimerPage;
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
@RequestMapping(path = "/timer_page")
public class TimerPageController {

    @Autowired
    private TimerPageService timerPageService;

    @PostMapping("/fetch_timer_page_data_by_user_id")
    public @ResponseBody ResponseFetchTimerPage fetchTimerPageDataByUserId(@RequestBody RequestFetchTimerPage requestFetchTimerPage, @AuthenticationPrincipal Jwt jwt) {
        try {
            requestFetchTimerPage.setUser_id(jwt.getSubject());
            return timerPageService.fetchTimerPageDataByUserId(requestFetchTimerPage);
        } catch (Exception e) {
            log.error("Error At TimerPageController fetchTimerPageDataByUserId");
            throw new RuntimeException(e);
        }
    }

}
