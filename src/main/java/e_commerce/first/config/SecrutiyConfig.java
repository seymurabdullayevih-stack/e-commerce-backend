package e_commerce.first.config;

import e_commerce.first.jwt.AuthEntryPoint;
import e_commerce.first.jwt.JwtAutohenticationFilter;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfigurationSource;


//@EnableWebSecurity Spring Security-də istifadə edilən bir annotasiyadır.
//Nə üçündür?
//Spring Security konfiqurasiyasını aktivləşdirir və tənzimləyir. Bu annotasiya olmadan Spring Security default olaraq işləməz.
//Nə edir?
//
//Spring Security-nin filter chain-ini aktivləşdirir
//HTTP Security konfiqurasiyasına imkan verir (hansı endpointlər qorunsun, hansılar açıq olsun)
//Authentication və Authorization mexanizmlərini qurur
//CSRF, CORS, session management kimi təhlükəsizlik xüsusiyyətlərini idarə etməyə imkan verir
@Configuration
@EnableWebSecurity
public class SecrutiyConfig {

    public static final String AUTHENTICATE = "/api/v1/auth/login";

    public static final String REGISTER = "/api/v1/auth/register";


    @Autowired
    private AuthenticationProvider authenticationProvider;

    @Autowired
    private JwtAutohenticationFilter jwtAutohenticationFilter;

    @Autowired
    private AuthEntryPoint authEntryPoint;

    @Autowired
    private CorsConfigurationSource corsConfigurationSource;

    public static final String[] SWAGGER_PATHS = {

            "/swagger-ui/**",
            "/v3/api-docs/**",      // ✅ /** ilə
            "/swagger-ui.html",
            "/swagger-resources/**", // ✅ Əlavə
            "/webjars/**"            // ✅ Əlavə

    };


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{

        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource))
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests( request ->
                   request.requestMatchers(AUTHENTICATE,REGISTER, "/api/v1/auth/refresh").permitAll()
                           .requestMatchers(


                                   "/swagger-ui/**",
                                   "/v3/api-docs/**",
                                   "/swagger-ui.html",
                                   "/swagger-resources/**",
                                   "/webjars/**"
                           ).permitAll()


                           .requestMatchers(HttpMethod.GET,"/api/v1/admin/**").hasAnyAuthority("ADMIN")
                           .requestMatchers(HttpMethod.DELETE,"/api/v1/admin/**").hasAnyAuthority("ADMIN")
                           .requestMatchers(HttpMethod.POST,"/api/v1/admin/**").hasAnyAuthority("ADMIN")
                           .requestMatchers(HttpMethod.PATCH,"/api/v1/admin/**").hasAnyAuthority("ADMIN")
                           .requestMatchers(HttpMethod.PUT,"/api/v1/admin/**").hasAnyAuthority("ADMIN")

                           .anyRequest()
                           .authenticated())
                .exceptionHandling(exception->exception
                        .authenticationEntryPoint(authEntryPoint))
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authenticationProvider(authenticationProvider)
                .addFilterBefore(jwtAutohenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
