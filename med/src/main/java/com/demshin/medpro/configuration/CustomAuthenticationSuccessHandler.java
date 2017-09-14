package com.demshin.medpro.configuration;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Collection;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.demshin.medpro.entities.User;
import com.demshin.medpro.util.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.RedirectStrategy;
import org.springframework.security.web.WebAttributes;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationFailureHandler;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Component;

import com.demshin.medpro.service.UserService;

@Component("customSuccessHandler")
public class CustomAuthenticationSuccessHandler extends SimpleUrlAuthenticationFailureHandler implements AuthenticationSuccessHandler {
    private static final Logger logger = LoggerFactory.getLogger(CustomAuthenticationSuccessHandler.class);

    private RedirectStrategy redirectStrategy = new DefaultRedirectStrategy();
    private boolean allowSessionCreation = true;
    private String defaultFailureUrl = "/login?failure";

    @Autowired
    private UserService userService;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws IOException {
        Object principal = authentication.getPrincipal();
        String username = ((UserDetails) principal).getUsername();
        userService.updateLastLoginTimeByName(username);
        handle(request, response, authentication);

    }

    protected void handle(HttpServletRequest request, HttpServletResponse response, Authentication authentication)
            throws IOException {
        String targetUrl = determineTargetUrl(request, response, authentication);

        if (response.isCommitted()) {
            logger.debug("Response has already been committed. Unable to redirect to " + targetUrl);
            return;
        }

        redirectStrategy.sendRedirect(request, response, targetUrl);
        clearAuthenticationAttributes(request);
    }

    /**
     * Builds the target URL according to the logic defined in the main class
     * Javadoc.
     */
    protected String determineTargetUrl(HttpServletRequest request, HttpServletResponse response, Authentication authentication) {

        HttpSession session = request.getSession(false);

        String username = request.getParameter("username");

        User user = (User) userService.loadUserByUsername(username);

        Date lastFailingAttempt = user.getLastFailingAttempt();

        if (lastFailingAttempt == null) {
            logger.info("User {} last failing attempt is null, successful login.", username);
        } else {

            LocalDateTime nowMinusWaitingTime = LocalDateTime.now(ZoneId.of("UTC")).minus(Constants.FAILING_LOGIN_ATTEMPT_WAITING_TIME, ChronoUnit.MINUTES);
            LocalDateTime lastFailingLoginAttemptTime = LocalDateTime.from(lastFailingAttempt
                    .toInstant().atZone(ZoneId.of("UTC")));

            if (user.getLoginFailedAttempts() >= Constants.MAX_FAILING_ATTEMPTS &&
                    nowMinusWaitingTime.isBefore(lastFailingLoginAttemptTime)) {
                logger.info("User {} max failing attempts exceeded and waiting period is in action, returning " +
                        "User Locked message.", username);
                new SecurityContextLogoutHandler().logout(request, response, authentication);
                if (session != null || allowSessionCreation) {
                    request.getSession().setAttribute(Constants.USER_TEMPORARILY_LOCKED,
                            "exception");
                }

                return defaultFailureUrl;
            }

            userService.zeroLoginAttempts(username);
            logger.info("User {} max failing attempts not exceeded and/or waiting period is over, successful login.", username);
        }

        boolean isClinic = false;
        boolean isAdmin = false;
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        for (GrantedAuthority grantedAuthority : authorities) {
            if (grantedAuthority.getAuthority().equals("ROLE_CLINIC")) {
                isClinic = true;
                break;
            } else if (grantedAuthority.getAuthority().equals("ROLE_ADMIN")) {
                isAdmin = true;
                break;
            }
        }

        if (isClinic) {
            return "/clinic_administration/";
        } else if (isAdmin) {
            return "/superuser_administration/";
        } else {
            throw new IllegalStateException();
        }
    }

    protected void clearAuthenticationAttributes(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return;
        }
        session.removeAttribute(WebAttributes.AUTHENTICATION_EXCEPTION);
    }

    public void setRedirectStrategy(RedirectStrategy redirectStrategy) {
        this.redirectStrategy = redirectStrategy;
    }

    protected RedirectStrategy getRedirectStrategy() {
        return redirectStrategy;
    }
}
