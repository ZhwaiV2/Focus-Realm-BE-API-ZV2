package id.co.focusrealm.backend.PageModules.GalleryPage;

import id.co.focusrealm.backend.PageModules.GalleryPage.dto.request.RequestFetchGalleryPage;
import id.co.focusrealm.backend.PageModules.GalleryPage.dto.response.ResponseFetchGalleryPage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class GalleryPageService {

    @Autowired
    private GalleryPageRepository galleryPageRepository;

    public ResponseFetchGalleryPage fetchGalleryPageByUserId(RequestFetchGalleryPage requestFetchGalleryPage){
        ResponseFetchGalleryPage responseFetchGalleryPage = new ResponseFetchGalleryPage();

        try {
            responseFetchGalleryPage = setGalleryPageByUserId(requestFetchGalleryPage.getUser_id());

            responseFetchGalleryPage.setErrorCode("200");
            responseFetchGalleryPage.setErrorMessage("Success");

        } catch (Exception e) {
            responseFetchGalleryPage.setErrorCode("500");
            responseFetchGalleryPage.setErrorMessage("Error");
            log.error("Error At HomePageService.fetchHomePageDataByUserId");
            throw new RuntimeException(e);
        }

        return responseFetchGalleryPage;
    }

    public ResponseFetchGalleryPage setGalleryPageByUserId(String user_id){
        try {

            ResponseFetchGalleryPage responseFetchGalleryPage = new ResponseFetchGalleryPage();

            responseFetchGalleryPage.setUnobtainedScenery(galleryPageRepository.getUnobtainedScenery(user_id));
            responseFetchGalleryPage.setObtainedScenery(galleryPageRepository.getObtainedScenery(user_id));
            responseFetchGalleryPage.setUnobtainedCharacter(galleryPageRepository.getUnobtainedCharacter(user_id));
            responseFetchGalleryPage.setObtainedCharacter(galleryPageRepository.getObtainedCharacter(user_id));

            return responseFetchGalleryPage;

        } catch (Exception e) {
            log.error("Error at GalleryPageService fetchGalleryPageByUserId", e);
            throw new RuntimeException(e);
        }
    }

}
