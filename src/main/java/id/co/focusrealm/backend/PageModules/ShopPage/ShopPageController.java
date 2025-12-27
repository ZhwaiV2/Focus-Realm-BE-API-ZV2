package id.co.focusrealm.backend.PageModules.ShopPage;

import id.co.focusrealm.backend.PageModules.ShopPage.dto.Request.RequestFetchShopPage;
import id.co.focusrealm.backend.PageModules.ShopPage.dto.Request.RequestPurchaseCharacter;
import id.co.focusrealm.backend.PageModules.ShopPage.dto.Request.RequestPurchaseScenery;
import id.co.focusrealm.backend.PageModules.ShopPage.dto.Response.ResponseFetchShopPage;
import id.co.focusrealm.backend.PageModules.ShopPage.dto.Response.ResponsePurchaseCharacter;
import id.co.focusrealm.backend.PageModules.ShopPage.dto.Response.ResponsePurchaseScenery;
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
@RequestMapping("/shop_page")
public class ShopPageController {

    @Autowired
    private ShopPageService shopPageService;

    @PostMapping("/fetch_shop_page_by_user_id")
    public @ResponseBody ResponseFetchShopPage fetchShopPageByUserId(@RequestBody RequestFetchShopPage requestFetchShopPage, @AuthenticationPrincipal Jwt jwt) {
        try {
            requestFetchShopPage.setUser_id(jwt.getSubject());
            return shopPageService.fetchShopPageByUserId(requestFetchShopPage);
        } catch (Exception e) {
            log.error("Error At ShopPageController fetchShopPageByUserId");
            throw new RuntimeException(e);
        }
    }

    @PostMapping("/purchase_character")
        public @ResponseBody ResponsePurchaseCharacter purchaseCharacter(@RequestBody RequestPurchaseCharacter requestPurchaseCharacter, @AuthenticationPrincipal Jwt jwt) {
        try {
            requestPurchaseCharacter.setUser_id(jwt.getSubject());
            return shopPageService.purchaseCharacter(requestPurchaseCharacter);
        } catch (Exception e) {
            log.error("Error At ShopPageController fetchShopPageByUserId");
            throw new RuntimeException(e);
        }
    }

    @PostMapping("/purchase_scenery")
    public @ResponseBody ResponsePurchaseScenery purchaseScenery(@RequestBody RequestPurchaseScenery requestPurchaseScenery, @AuthenticationPrincipal Jwt jwt) {
        try {
            requestPurchaseScenery.setUser_id(jwt.getSubject());
            return shopPageService.purchaseScenery(requestPurchaseScenery);
        } catch (Exception e) {
            log.error("Error At ShopPageController fetchShopPageByUserId");
            throw new RuntimeException(e);
        }
    }

}
