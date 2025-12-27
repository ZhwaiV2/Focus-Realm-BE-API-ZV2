package id.co.focusrealm.backend.PageModules.GachaPage;

import id.co.focusrealm.backend.PageModules.GachaPage.dto.request.*;
import id.co.focusrealm.backend.PageModules.GachaPage.dto.response.*;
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
@RequestMapping("/gacha_page")
public class GachaController {

    @Autowired
    private GachaService gachaService;

    @PostMapping("/fetch_gatcha_page_by_user_id")
    public @ResponseBody ResponseFetchGachaPageModel fetchGachaPageByUserId(@RequestBody RequestFetchGachaPageModel requestFetchGachaPageModel, @AuthenticationPrincipal Jwt jwt) {
        try {
            requestFetchGachaPageModel.setUser_id(jwt.getSubject());
            return gachaService.fetchGachaPageByUserId(requestFetchGachaPageModel);
        } catch (Exception e) {
            log.error("Error At GachaController fetchGachaPageByUserId");
            throw new RuntimeException(e);
        }
    }

    @PostMapping("/fetch_character_history_by_user_id")
    public @ResponseBody ResponseFetchCharacterHistory fetchCharacterHistoryByUserId(@RequestBody RequestFetchCharacterHistory requestFetchCharacterHistory, @AuthenticationPrincipal Jwt jwt) {
        try {
            requestFetchCharacterHistory.setUser_id(jwt.getSubject());
            return gachaService.fetchCharacterHistoryByUserId(requestFetchCharacterHistory);
        } catch (Exception e) {
            log.error("Error At GachaController fetchCharacterHistoryByUserId");
            throw new RuntimeException(e);
        }
    }

    @PostMapping("/fetch_scenery_history_by_user_id")
    public @ResponseBody ResponseFetchSceneryHistory fetchSceneryHistoryByUserId(@RequestBody RequestFetchSceneryHistory requestFetchSceneryHistory, @AuthenticationPrincipal Jwt jwt) {
        try {
            requestFetchSceneryHistory.setUser_id(jwt.getSubject());
            return gachaService.fetchSceneryHistoryByUserId(requestFetchSceneryHistory);
        } catch (Exception e) {
            log.error("Error At GachaController fetchSceneryHistoryByUserId");
            throw new RuntimeException(e);
        }
    }

    @PostMapping("/do_gacha_character")
    public @ResponseBody ResponseDoGachaCharacter doGachaCharacter(@RequestBody RequestDoGachaCharacter requestDoGachaCharacter, @AuthenticationPrincipal Jwt jwt) {
        try {
            requestDoGachaCharacter.setUser_id(jwt.getSubject());
            return gachaService.doGachaCharacter(requestDoGachaCharacter);
        } catch (Exception e) {
            log.error("Error At GachaController doGachaCharacter");
            throw new RuntimeException(e);
        }
    }

    @PostMapping("/do_gacha_scenery")
    public @ResponseBody ResponseDoGachaScenery doGachaScenery(@RequestBody RequestDoGachaScenery requestDoGachaScenery, @AuthenticationPrincipal Jwt jwt) {
        try {
            requestDoGachaScenery.setUser_id(jwt.getSubject());
            return gachaService.doGachaScenery(requestDoGachaScenery);
        } catch (Exception e) {
            log.error("Error At GachaController doGachaScenery");
            throw new RuntimeException(e);
        }
    }

}
