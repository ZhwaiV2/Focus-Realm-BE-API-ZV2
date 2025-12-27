//package id.co.focusrealm.backend.PageModules.GalleryPage;
//
//import id.co.focusrealm.backend.PageModules.CommonModels.CharacterSceneryModelPackage.ObtainedCharacterModel;
//import id.co.focusrealm.backend.PageModules.CommonModels.CharacterSceneryModelPackage.ObtainedSceneryModel;
//import id.co.focusrealm.backend.PageModules.CommonModels.CharacterSceneryModelPackage.UnobtainedCharacterModel;
//import id.co.focusrealm.backend.PageModules.CommonModels.CharacterSceneryModelPackage.UnobtainedSceneryModel;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//
//import java.sql.Timestamp;
//import java.util.ArrayList;
//import java.util.Date;
//
//import static org.junit.jupiter.api.Assertions.assertThrows;
//import static org.mockito.Mockito.when;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.times;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//
//@ExtendWith(MockitoExtension.class)
//public class GalleryPageServiceTest {
//
//    @InjectMocks
//    GalleryPageService galleryPageService;
//
//    @Mock
//    GalleryPageRepository galleryPageRepository;
//
//    @Test
//    void testfetchGalleryPageByUserIdSuccess(){
//        // Assemble
//        GalleryPageModel model = new GalleryPageModel();
//        model.setUser_id("U016");
//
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
//        when(galleryPageRepository.getUnobtainedScenery(model.getUser_id())).thenReturn(mockUnobtainedSceneryList);
//        when(galleryPageRepository.getUnobtainedCharacter(model.getUser_id())).thenReturn(mockUnobtainedCharacterList);
//        when(galleryPageRepository.getObtainedCharacter(model.getUser_id())).thenReturn(mockObtainedCharacterList);
//        when(galleryPageRepository.getObtainedScenery(model.getUser_id())).thenReturn(mockObtainedSceneryList);
//
//        // Act
//        GalleryPageResponse response = galleryPageService.fetchGalleryPageByUserId(model);
//
//        // Assert
//        assertEquals("200", response.getErrorCode());
//        assertEquals("Success", response.getErrorMessage());
//
//        assertEquals(mockUnobtainedCharacterList, response.getGalleryPageModel().getUnobtainedCharacter());
//        assertEquals(mockUnobtainedSceneryList, response.getGalleryPageModel().getUnobtainedScenery());
//        assertEquals(mockObtainedSceneryList, response.getGalleryPageModel().getObtainedScenery());
//        assertEquals(mockObtainedCharacterList, response.getGalleryPageModel().getObtainedCharacter());
//
//        verify(galleryPageRepository, times(1)).getUnobtainedScenery(model.getUser_id());
//        verify(galleryPageRepository, times(1)).getUnobtainedScenery(model.getUser_id());
//        verify(galleryPageRepository, times(1)).getObtainedScenery(model.getUser_id());
//        verify(galleryPageRepository, times(1)).getObtainedCharacter(model.getUser_id());
//
//    }
//
//    @Test
//    void testFetchGalleryPageByUserIdFailed(){
//        // Assemble
//        GalleryPageModel model = new GalleryPageModel();
//        model.setUser_id("U016");
//
//        when(galleryPageRepository.getUnobtainedScenery(model.getUser_id())).thenThrow(new RuntimeException("Failed To Retrieve Data"));
//
//        // Act
//        RuntimeException ex = assertThrows(
//                RuntimeException.class,
//                () -> galleryPageService.fetchGalleryPageByUserId(model)
//        );
//
//        // Assert
//        assertEquals("java.lang.RuntimeException: Failed To Retrieve Data", ex.getCause().getMessage());
//    }
//
//}
