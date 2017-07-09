package com.demshin.medpro.configuration;

import com.demshin.medpro.entities.User;
import com.demshin.medpro.service.UserService;
import com.demshin.medpro.util.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.RedirectStrategy;
import org.springframework.security.web.WebAttributes;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.Collection;
import java.util.Date;

@Component("customFailureHandler")
public class CustomAuthenticationFailureHandler extends SimpleUrlAuthenticationFailureHandler {
    private static final Logger logger = LoggerFactory.getLogger(CustomAuthenticationFailureHandler.class);

    @Autowired
    private UserService userService;

    private String defaultFailureUrl = "/login?failure";
    private boolean forwardToDestination = false;
    private boolean allowSessionCreation = true;
    private RedirectStrategy redirectStrategy = new DefaultRedirectStrategy();

    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response,
                                        AuthenticationException exception) throws IOException, ServletException {

        HttpSession session = request.getSession(false);

        String username = request.getParameter("username");

        User user = null;
        try {
            user = (User) userService.loadUserByUsername(username);
        } catch (UsernameNotFoundException e) {
            logger.info("User {} not found", username);
        }

        // Check if user is found at all.
        if (user == null) {
            if (session != null || allowSessionCreation) {
                request.getSession().setAttribute(WebAttributes.AUTHENTICATION_EXCEPTION,
                        exception);
            }
        } else {

            LocalDateTime nowMinusWaitingTime = LocalDateTime.now().minus(Constants.FAILING_LOGIN_ATTEMPT_WAITING_TIME, ChronoUnit.MINUTES);
            Date lastFailingAttempt = user.getLastFailingAttempt();
            LocalDateTime lastFailingLoginAttemptTime = null;
            if (lastFailingAttempt != null) {
                lastFailingLoginAttemptTime = LocalDateTime.from(lastFailingAttempt
                        .toInstant().atZone(ZoneId.of("UTC")));
            }

            if (lastFailingLoginAttemptTime == null || user.getLoginFailedAttempts() < Constants.MAX_FAILING_ATTEMPTS) {
                logger.info("User {} max failing attempts not exceeded, incrementing and returning " +
                        "Authentication exception.", username);
                userService.incrementLoginFailingAttempts(username);
                if (session != null || allowSessionCreation) {
                    request.getSession().setAttribute(WebAttributes.AUTHENTICATION_EXCEPTION,
                            exception);
                }
            } else if (user.getLoginFailedAttempts() >= Constants.MAX_FAILING_ATTEMPTS &&
                    nowMinusWaitingTime.isAfter(lastFailingLoginAttemptTime)) {
                userService.zeroLoginAttempts(username);
                logger.info("User {} max failing attempts exceeded and waiting period is over, returning Authentication" +
                        "exception.", username);
                if (session != null || allowSessionCreation) {
                    request.getSession().setAttribute(WebAttributes.AUTHENTICATION_EXCEPTION,
                            exception);
                }
            } else if (user.getLoginFailedAttempts() >= Constants.MAX_FAILING_ATTEMPTS &&
                    nowMinusWaitingTime.isBefore(lastFailingLoginAttemptTime)) {
                logger.info("User {} max failing attempts exceeded and waiting period is in action, returning " +
                        "User Locked message.", username);
                if (session != null || allowSessionCreation) {
                    request.getSession().setAttribute(Constants.USER_TEMPORARILY_LOCKED,
                            exception);
                }
            }
        }


        saveException(request, exception);

        if (forwardToDestination) {
            logger.debug("Forwarding to " + defaultFailureUrl);

            request.getRequestDispatcher(defaultFailureUrl)
                    .forward(request, response);
        } else {
            logger.debug("Redirecting to " + defaultFailureUrl);
            redirectStrategy.sendRedirect(request, response, defaultFailureUrl);
        }


    }

}
