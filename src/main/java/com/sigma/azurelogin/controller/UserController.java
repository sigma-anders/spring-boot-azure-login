package com.sigma.azurelogin.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/")
    public String home() {
        return """
               <h2>Välkommen!</h2>
               <p><a href='/me'>Visa min profil (kräver inloggning)</a></p>
               """;
    }

    @GetMapping("/secure")
    public String secure() {
        return """
               <h2>Välkommen!</h2>
               <p><a href='/me'>Visa min profil (kräver inloggning)</a></p>
               """;
    }

    @GetMapping("/me")
    public String me(@AuthenticationPrincipal OidcUser principal) {
        if (principal == null) {
            return "<p>Ingen användare inloggad.</p>";
        }
        return """
               <h2>Inloggad som:</h2>
               <ul>
                 <li><b>Namn:</b> %s</li>
                 <li><b>E-post:</b> %s</li>
                 <li><b>Issuer:</b> %s</li>
               </ul>
               <p><a href='/logout'>Logga ut</a></p>
               """.formatted(
                principal.getFullName(),
                principal.getEmail(),
                principal.getIssuer()
        );
    }
}