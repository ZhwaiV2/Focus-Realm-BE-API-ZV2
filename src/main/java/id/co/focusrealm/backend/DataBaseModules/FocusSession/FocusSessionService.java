package id.co.focusrealm.backend.DataBaseModules.FocusSession;

import id.co.focusrealm.backend.DataBaseModules.Analytics.AnalyticsModel;
import id.co.focusrealm.backend.DataBaseModules.Analytics.AnalyticsRepository;
import id.co.focusrealm.backend.CommonFunctions.Utility;
import id.co.focusrealm.backend.DataBaseModules.FocusSession.dto.Request.RequestInsertFocusSession;
import id.co.focusrealm.backend.DataBaseModules.FocusSession.dto.Response.ResponseInsertFocusSession;
import id.co.focusrealm.backend.DataBaseModules.Analytics.AnalyticsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.Date;

@Service
@Slf4j
public class FocusSessionService {

    @Autowired
    private FocusSessionRepository focusSessionRepository;

    @Autowired
    private AnalyticsRepository analyticsRepository;

    @Autowired
    private AnalyticsService analyticsService;

    @Autowired
    private Utility utility;

    public ResponseInsertFocusSession insertFocusSession(RequestInsertFocusSession requestInsertFocusSession){

        ResponseInsertFocusSession responseInsertFocusSession = new ResponseInsertFocusSession();
        FocusSessionModel focusSessionModel = new FocusSessionModel();

        try {
            focusSessionModel.setUser_id(requestInsertFocusSession.getUser_id());
            focusSessionModel.setTotal_focus_duration(requestInsertFocusSession.getTotal_focus_duration());
            focusSessionModel.setTotal_break_duration(requestInsertFocusSession.getTotal_break_duration());
            focusSessionModel.setInterval(requestInsertFocusSession.getInterval());

            focusSessionModel.setFocus_session_id(generateFocusSessionId());
            focusSessionModel.setAnalytics_id(analyticsRepository.getAnalyticsIdByUserId(focusSessionModel.getUser_id()));
            focusSessionModel.setTotal_coins_made(calculateCoinsMade(focusSessionModel.getTotal_focus_duration()));

            Date created_at = (new Timestamp(System.currentTimeMillis()));
            focusSessionModel.setSession_date(created_at);

            focusSessionRepository.insertFocusSession(focusSessionModel);
            focusSessionRepository.updateUserCoins(focusSessionModel);

            AnalyticsModel tempAnalyticsModel = new AnalyticsModel();
            tempAnalyticsModel.setUser_id(focusSessionModel.getUser_id());
            tempAnalyticsModel.setTotal_focus_duration(focusSessionModel.getTotal_focus_duration());
            tempAnalyticsModel.setTotal_coins_made(focusSessionModel.getTotal_coins_made());
            analyticsService.updateAnalytics(tempAnalyticsModel);

            responseInsertFocusSession.setTotal_coins_made(focusSessionModel.getTotal_coins_made());
            responseInsertFocusSession.setErrorCode("200");
            responseInsertFocusSession.setErrorMessage("Success");

        } catch (Exception e) {
            responseInsertFocusSession.setErrorCode("400");
            responseInsertFocusSession.setErrorMessage("Failed");
            log.error("Error at focusSessionService insertFocusSession", e);
            throw new RuntimeException(e);
        }

        return responseInsertFocusSession;
    }

    public int calculateCoinsMade(int duration){
        int coinsMade = 0;

        try {

            coinsMade = (duration);

        } catch (Exception e) {
            log.error("Error at focusSessionService calculateCoinsMade", e);
            throw new RuntimeException(e);
        }

        return coinsMade;
    }

    public String generateFocusSessionId(){
        String newAnalyticsId = null;

        try {

            newAnalyticsId = Utility.generateId();

        } catch (Exception e) {
            log.error("Error at FocusSessionService generateFocusSessionId");
            throw new RuntimeException(e);
        }

        return newAnalyticsId;
    }

}
