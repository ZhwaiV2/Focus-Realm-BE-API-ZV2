package id.co.focusrealm.backend.DataBaseModules.FocusSession;

import id.co.focusrealm.backend.DataBaseModules.FocusSession.dto.Request.RequestInsertFocusSession;
import id.co.focusrealm.backend.DataBaseModules.FocusSession.dto.Response.ResponseInsertFocusSession;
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
@RequestMapping(path = "/focus_session")
public class FocusSessionController {

    @Autowired
    private FocusSessionService focusSessionService;

    @PostMapping("/insert_focus_session")
    public @ResponseBody ResponseInsertFocusSession insertFocusSession(@RequestBody RequestInsertFocusSession requestInsertFocusSession, @AuthenticationPrincipal Jwt jwt) {
        try {
            requestInsertFocusSession.setUser_id(jwt.getSubject());
            return focusSessionService.insertFocusSession(requestInsertFocusSession);
        } catch (Exception e) {
            log.error("Error At FocusSessionController InsertFocusSession");
            throw new RuntimeException(e);
        }
    }

}
