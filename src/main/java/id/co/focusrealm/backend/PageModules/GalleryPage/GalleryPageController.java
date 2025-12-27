package id.co.focusrealm.backend.PageModules.GalleryPage;

import id.co.focusrealm.backend.PageModules.GalleryPage.dto.request.RequestFetchGalleryPage;
import id.co.focusrealm.backend.PageModules.GalleryPage.dto.response.ResponseFetchGalleryPage;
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
@RequestMapping("/gallery_page")
public class GalleryPageController {

    @Autowired
    private GalleryPageService galleryPageService;

    @PostMapping("/fetch_gallery_page_by_user_id")
    public @ResponseBody ResponseFetchGalleryPage fetchGalleryPageByUserId(@RequestBody RequestFetchGalleryPage requestFetchGalleryPage, @AuthenticationPrincipal Jwt jwt) {
        try {
            requestFetchGalleryPage.setUser_id(jwt.getSubject());
            return galleryPageService.fetchGalleryPageByUserId(requestFetchGalleryPage);
        } catch (Exception e) {
            log.error("Error At galleryPageController fetchGalleryPageByUserId");
            throw new RuntimeException(e);
        }
    }

}
