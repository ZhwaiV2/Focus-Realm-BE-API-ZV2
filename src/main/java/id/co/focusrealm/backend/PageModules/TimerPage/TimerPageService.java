package id.co.focusrealm.backend.PageModules.TimerPage;

import id.co.focusrealm.backend.PageModules.TimerPage.dto.Request.RequestFetchTimerPage;
import id.co.focusrealm.backend.PageModules.TimerPage.dto.Response.ResponseFetchTimerPage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class TimerPageService {

    @Autowired
    private TimerPageRepository timerPageRepository;

    public ResponseFetchTimerPage fetchTimerPageDataByUserId(RequestFetchTimerPage requestFetchTimerPage){
        ResponseFetchTimerPage responseFetchTimerPage = new ResponseFetchTimerPage();

        try {

            responseFetchTimerPage = timerPageRepository.fetchTimerPageDataByUserId(requestFetchTimerPage.getUser_id());
            responseFetchTimerPage.setAllMusicList(timerPageRepository.fetchAllMusic());
            responseFetchTimerPage.setAllAmbientList(timerPageRepository.fetchAllAmbient());

            responseFetchTimerPage.setErrorCode("200");
            responseFetchTimerPage.setErrorMessage("Success");

        } catch (Exception e) {
            responseFetchTimerPage.setErrorCode("400");
            responseFetchTimerPage.setErrorMessage("Error");
            log.error("Error in TimerPageService FetchTimerPageDataByUserId",e);
            throw new RuntimeException(e);
        }

        return responseFetchTimerPage;
    }

}
