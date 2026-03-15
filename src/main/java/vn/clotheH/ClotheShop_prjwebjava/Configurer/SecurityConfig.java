package vn.clotheH.ClotheShop_prjwebjava.Configurer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.access.expression.method.DefaultMethodSecurityExpressionHandler;
import org.springframework.security.access.expression.method.MethodSecurityExpressionHandler;
import org.springframework.security.access.hierarchicalroles.RoleHierarchy;
import org.springframework.security.access.hierarchicalroles.RoleHierarchyImpl;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.expression.DefaultWebSecurityExpressionHandler;

import vn.clotheH.ClotheShop_prjwebjava.Dto.CustomLoginSuccessHandler;
import vn.clotheH.ClotheShop_prjwebjava.Service.CustomUserDetailsService;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
	@Autowired
	private CustomLoginSuccessHandler successHandler;
	
	@Autowired
    private CustomUserDetailsService userDetailsService;
	
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable()
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/home","/home/register","/login","/register","/login","/forgot","/reset/**","/customer/dist/css/**","/UploadFiles/**",
                		"/customer/dist/js/**","/customer/assets/**","/shop/products/**","/cart/add","/cart","/cart/update-quantity","/cart/checkout",
                		"/forgot-password","/reset-password","/administrator/dist/**","/flash-sale/**","/cart/updatesaleproduct",
                		"/shop/products/productdetail/add","/contact/**","/contact/send","/product-cart-delete").permitAll()
                 //Admin
                .requestMatchers("/admin/**")
                .hasRole("ADMIN")

                // Staff
                .requestMatchers("/staff/**")
                .hasRole("STAFF")

                // User
                .requestMatchers("/user/**")
                .hasRole("USER")

                // Others
                .anyRequest()
                .authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .successHandler(successHandler)
                .failureUrl("/login?error=true")
            )
            .logout(logout -> logout
                .logoutSuccessUrl("/login")
            ).userDetailsService(userDetailsService);

        return http.build();
    }
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    @Bean
    public RoleHierarchy roleHierarchy() {

        return RoleHierarchyImpl.fromHierarchy(
                "ROLE_ADMIN > ROLE_STAFF\n" +
                "ROLE_STAFF > ROLE_USER"
        );
    }
}

