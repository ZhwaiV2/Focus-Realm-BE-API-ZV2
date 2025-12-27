package id.co.focusrealm.backend.PageModules.HomePage;

import id.co.focusrealm.backend.PageModules.HomePage.dto.Request.RequestFetchHomePageData;
import id.co.focusrealm.backend.PageModules.HomePage.dto.Response.ResponseFetchHomePageData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class HomePageService {

    @Autowired
    private HomePageRepository homePageRepository;

    public ResponseFetchHomePageData fetchHomePageDataByUserId(RequestFetchHomePageData requestFetchHomePageData){
        ResponseFetchHomePageData responseFetchHomePageData = new ResponseFetchHomePageData();

        try {

            responseFetchHomePageData = homePageRepository.fetchHomePageDataByUserId(requestFetchHomePageData.getUser_id());

            responseFetchHomePageData.setErrorCode("200");
            responseFetchHomePageData.setErrorMessage("Success");

        } catch (Exception e) {
            responseFetchHomePageData.setErrorCode("500");
            responseFetchHomePageData.setErrorMessage("Error");
            log.error("Error At HomePageService.fetchHomePageDataByUserId");
            throw new RuntimeException(e);
        }

        return responseFetchHomePageData;
    }

}
