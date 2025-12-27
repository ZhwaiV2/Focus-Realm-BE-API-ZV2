//package id.co.focusrealm.backend.PageModules.GalleryPage;
//
//import com.fasterxml.jackson.core.JsonProcessingException;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import id.co.focusrealm.backend.PageModules.CommonModels.CharacterSceneryModelPackage.ObtainedCharacterModel;
//import id.co.focusrealm.backend.PageModules.CommonModels.CharacterSceneryModelPackage.ObtainedSceneryModel;
//import id.co.focusrealm.backend.PageModules.CommonModels.CharacterSceneryModelPackage.UnobtainedCharacterModel;
//import id.co.focusrealm.backend.PageModules.CommonModels.CharacterSceneryModelPackage.UnobtainedSceneryModel;
//import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.http.MediaType;
//import org.springframework.test.context.bean.override.mockito.MockitoBean;
//import org.springframework.test.web.servlet.MockMvc;
//
//import java.sql.Timestamp;
//import java.util.ArrayList;
//import java.util.Date;
//
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.*;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@WebMvcTest(GalleryPageController.class)
//@AutoConfigureMockMvc(addFilters = false)
//public class GalleryPageControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @MockitoBean
//    private GalleryPageService galleryPageService;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    @Test
//    void testfetchGalleryPageByUserId() throws Exception {
//        // Assemble
//        UnobtainedCharacterModel mockUnobtainedCharacterModel = new UnobtainedCharacterModel();
//        Date currentDate = (new Timestamp(System.currentTimeMillis()));
//        mockUnobtainedCharacterModel.setCharacter_id("CH002");
//        mockUnobtainedCharacterModel.setCharacter_name("John Wick");
//        mockUnobtainedCharacterModel.setCharacter_rarity("Rare");
//        mockUnobtainedCharacterModel.setCharacter_description("The Best Assasin Alive");
//        mockUnobtainedCharacterModel.setPrice(500);
//        mockUnobtainedCharacterModel.setRelease_date(currentDate);
//        mockUnobtainedCharacterModel.setFile_name("JohnWick.gif");
//
//        ArrayList<UnobtainedCharacterModel> mockUnobtainedCharacterList = new ArrayList<>();
//        mockUnobtainedCharacterList.add(mockUnobtainedCharacterModel);
//
//        UnobtainedSceneryModel mockUnobtainedSceneryModel = new UnobtainedSceneryModel();
//        mockUnobtainedSceneryModel.setScenery_id("SC002");
//        mockUnobtainedSceneryModel.setScenery_name("Mountains");
//        mockUnobtainedSceneryModel.setScenery_description("Huge Mountains");
//        mockUnobtainedSceneryModel.setPrice(500);
//        mockUnobtainedSceneryModel.setRelease_date(currentDate);
//        mockUnobtainedSceneryModel.setScenery_rarity("Rare");
//        mockUnobtainedSceneryModel.setFile_name("Mountains.gif");
//
//        ArrayList<UnobtainedSceneryModel>  mockUnobtainedSceneryList = new ArrayList<>();
//        mockUnobtainedSceneryList.add(mockUnobtainedSceneryModel);
//
//        ObtainedCharacterModel mockObtainedCharacterModel = new ObtainedCharacterModel();
//        mockObtainedCharacterModel.setChosen_character(true);
//        mockObtainedCharacterModel.setCharacter_id("CH001");
//        mockObtainedCharacterModel.setCharacter_name("Veronica");
//        mockObtainedCharacterModel.setCharacter_rarity("Rare");
//        mockObtainedCharacterModel.setCharacter_description("Veronica Is Veronica");
//        mockObtainedCharacterModel.setPrice(500);
//        mockObtainedCharacterModel.setFile_name("Veronica.gif");
//        mockObtainedCharacterModel.setRelease_date(currentDate);
//        mockObtainedCharacterModel.setAcquire_date(currentDate);
//
//        ArrayList<ObtainedCharacterModel> mockObtainedCharacterList = new ArrayList<>();
//        mockObtainedCharacterList.add(mockObtainedCharacterModel);
//
//        ObtainedSceneryModel mockObtainedSceneryModel = new ObtainedSceneryModel();
//        mockObtainedSceneryModel.setChosen_scenery(true);
//        mockObtainedSceneryModel.setScenery_description("We're In The Woods");
//        mockObtainedSceneryModel.setScenery_id("SC001");
//        mockObtainedSceneryModel.setScenery_name("Woods");
//        mockObtainedSceneryModel.setScenery_rarity("Rare");
//        mockObtainedSceneryModel.setAcquire_date(currentDate);
//        mockObtainedSceneryModel.setRelease_date(currentDate);
//        mockObtainedSceneryModel.setFile_name("Woods.gif");
//        mockObtainedSceneryModel.setPrice(500);
//
//        ArrayList<ObtainedSceneryModel> mockObtainedSceneryList = new ArrayList<>();
//        mockObtainedSceneryList.add(mockObtainedSceneryModel);
//
//        GalleryPageModel model = new GalleryPageModel();
//        model.setUser_id("U016");
//        model.setObtainedScenery(mockObtainedSceneryList);
//        model.setObtainedCharacter(mockObtainedCharacterList);
//        model.setUnobtainedCharacter(mockUnobtainedCharacterList);
//        model.setUnobtainedScenery(mockUnobtainedSceneryList);
//
//        GalleryPageResponse response = new GalleryPageResponse();
//        response.setErrorCode("200");
//        response.setErrorMessage("Success");
//        response.setGalleryPageModel(model);
//
//        when(galleryPageService.fetchGalleryPageByUserId(any(GalleryPageModel.class))).thenReturn(response);
//
//        // Act And Assemble
//        mockMvc.perform(post("/gallery_page/fetch_gallery_page_by_user_id")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(model)))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.errorCode").value("200"))
//                .andExpect(jsonPath("$.errorMessage").value("Success"))
//                .andExpect(jsonPath("$.galleryPageModel.user_id").value("U016"))
//                .andExpect(jsonPath("$.galleryPageModel.unobtainedCharacter").isArray())
//                .andExpect(jsonPath("$.galleryPageModel.unobtainedScenery").isArray())
//                .andExpect(jsonPath("$.galleryPageModel.obtainedCharacter").isArray())
//                .andExpect(jsonPath("$.galleryPageModel.obtainedScenery").isArray())
//                .andExpect(jsonPath("$.galleryPageModel.unobtainedCharacter[0].character_id").value("CH002"))
//                .andExpect(jsonPath("$.galleryPageModel.unobtainedScenery[0].scenery_id").value("SC002"))
//                .andExpect(jsonPath("$.galleryPageModel.obtainedCharacter[0].character_id").value("CH001"))
//                .andExpect(jsonPath("$.galleryPageModel.obtainedScenery[0].scenery_id").value("SC001"))
//                .andExpect(jsonPath("$.galleryPageModel.unobtainedCharacter.length()").value(1))
//                .andExpect(jsonPath("$.galleryPageModel.unobtainedScenery.length()").value(1))
//                .andExpect(jsonPath("$.galleryPageModel.obtainedCharacter.length()").value(1))
//                .andExpect(jsonPath("$.galleryPageModel.obtainedScenery.length()").value(1));
//
//
//        verify(galleryPageService, times(1)).fetchGalleryPageByUserId(any(GalleryPageModel.class));
//    }
//
//}
