package vn.clotheH.ClotheShop_prjwebjava.Dto;


import java.io.IOException;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class CustomLoginSuccessHandler 
        implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication)
            throws IOException, ServletException {

        String redirectUrl = "/home";

        var authorities = authentication.getAuthorities();

        for (GrantedAuthority authority : authorities) {

        	if (authority.getAuthority().equals("ROLE_ADMIN")) {
                redirectUrl = "/admin/home";
                break;
            }

            if (authority.getAuthority().equals("ROLE_STAFF")) {
                redirectUrl = "/staff/product";
                break;
            }

            if (authority.getAuthority().equals("ROLE_USER")) {
                redirectUrl = "/home";
                break;
            }
        }

        response.sendRedirect(redirectUrl);
    }
}
