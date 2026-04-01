package com.example.oauth.service;

import java.util.Map;

import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    private final UserService userService;

    public CustomOAuth2UserService(UserService userService) {
        this.userService = userService;
    }

    @Override
    public OAuth2User loadUser(OAuth2UserRequest request) {

        OAuth2User oauthUser = super.loadUser(request);

        Map<String, Object> attributes = oauthUser.getAttributes();
        System.out.println("aaaaaaaaaaaaaaaaaaaaa"+attributes);
        String name = (String) attributes.get("name");
        String email = (String) attributes.get("email");
        String providerId = attributes.get("sub").toString();

        userService.saveOrUpdateUser(
                name,
                email,
                "GOOGLE",
                providerId
        );

        return oauthUser;
    }
}
