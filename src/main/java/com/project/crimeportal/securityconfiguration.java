
package com.project.crimeportal;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class securityconfiguration {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12);
    }

    @Bean
    public SecurityFilterChain securityfilterchain(
            HttpSecurity http,
            AuthenticationProvider authenticationProvider) throws Exception {

        return http
        		.cors(org.springframework.security.config.Customizer.withDefaults())
            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests(request -> request
                .requestMatchers("/login.html","/style.css").permitAll()
                .requestMatchers("/police/**").hasRole("POLICE") 
                .requestMatchers("/addcrime.html").hasRole("POLICE") 
                .requestMatchers("/court/**").hasRole("COURT")
                .requestMatchers("/updatecasebycourt.html").hasRole("COURT")
                .requestMatchers("/crimeportal").permitAll()
                .anyRequest().authenticated()
            )

            .formLogin(form -> form
                .loginPage("/login.html")
                .loginProcessingUrl("/login")
                .defaultSuccessUrl("/index.html", true)
                .failureUrl("/login.html?error=true")
                .permitAll()
            )


            .authenticationProvider(authenticationProvider)
            .build();
    }

    @Bean
    public AuthenticationProvider authenticationprovider(
            MyUserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder) {

        DaoAuthenticationProvider provider =
            new DaoAuthenticationProvider(userDetailsService);

        provider.setPasswordEncoder(passwordEncoder);

        return provider;
    }
}
