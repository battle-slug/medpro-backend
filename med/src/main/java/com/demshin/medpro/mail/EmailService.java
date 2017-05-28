/*
 * =============================================================================
 * 
 *   Copyright (c) 2011-2014, The THYMELEAF team (http://www.thymeleaf.org)
 * 
 *   Licensed under the Apache License, Version 2.0 (the "License");
 *   you may not use this file except in compliance with the License.
 *   You may obtain a copy of the License at
 * 
 *       http://www.apache.org/licenses/LICENSE-2.0
 * 
 *   Unless required by applicable law or agreed to in writing, software
 *   distributed under the License is distributed on an "AS IS" BASIS,
 *   WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *   See the License for the specific language governing permissions and
 *   limitations under the License.
 * 
 * =============================================================================
 */
package com.demshin.medpro.mail;

import java.io.IOException;
import java.util.*;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;

import com.demshin.medpro.dto.EmailMessage;
import com.demshin.medpro.exception.IllegalDataException;
import com.demshin.medpro.service.EnvironmentVariablesAndProperties;
import com.demshin.medpro.util.RecaptchaVerifierService;
import com.demshin.medpro.validation.ValidationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.InputStreamSource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import com.demshin.medpro.entities.Clinic;
import com.demshin.medpro.entities.DoctorProfile;
import com.demshin.medpro.util.Constants;

@Service
public class EmailService {

    private static final String BACKGROUND_IMAGE = "/WEB-INF/html/mail/images/main_bg.png";
    private static final String LOGO_BACKGROUND_IMAGE = "/WEB-INF/html/mail/images/logo.png";

    private static final String PNG_MIME = "image/png";

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private TemplateEngine htmlTemplateEngine;

    @Autowired
    private TemplateEngine textTemplateEngine;

    @Autowired
    private TemplateEngine stringTemplateEngine;

    @Autowired
    private EnvironmentVariablesAndProperties environmentVariablesAndProperties;

    @Autowired
    RecaptchaVerifierService recaptchaVerifierService;

    @Autowired
    ValidationService validationService;

    /* 
     * Send plain TEXT mail 
     */
    public void sendTextMail(
            final String recipientName, final String recipientEmail, final Locale locale)
            throws MessagingException {

        // Prepare the evaluation context
        final Context ctx = new Context(locale);
        ctx.setVariable("name", recipientName);
        ctx.setVariable("subscriptionDate", new Date());
        ctx.setVariable("hobbies", Arrays.asList("Cinema", "Sports", "Music"));

        // Prepare message using a Spring helper
        final MimeMessage mimeMessage = this.mailSender.createMimeMessage();
        final MimeMessageHelper message = new MimeMessageHelper(mimeMessage, "UTF-8");
        message.setSubject("Example plain TEXT email");
        message.setFrom("thymeleaf@example.com");
        message.setTo(recipientEmail);

        // Create the plain TEXT body using Thymeleaf
        final String context = this.textTemplateEngine.process("email-text", ctx);
        message.setText(context);

        // Send email
        this.mailSender.send(mimeMessage);
    }

    /* 
     * Send HTML mail (simple) 
     */
    public void sendSimpleMail(
            final String recipientName, final String recipientEmail, final Locale locale)
            throws MessagingException {

        // Prepare the evaluation context
        final Context ctx = new Context(locale);
        ctx.setVariable("name", recipientName);
        ctx.setVariable("subscriptionDate", new Date());
        ctx.setVariable("hobbies", Arrays.asList("Cinema", "Sports", "Music"));

        // Prepare message using a Spring helper
        final MimeMessage mimeMessage = this.mailSender.createMimeMessage();
        final MimeMessageHelper message = new MimeMessageHelper(mimeMessage, "UTF-8");
        message.setSubject("Example HTML email (simple)");
        message.setFrom("thymeleaf@example.com");
        message.setTo(recipientEmail);

        // Create the HTML body using Thymeleaf
        final String htmlContent = this.htmlTemplateEngine.process("email-simple", ctx);
        message.setText(htmlContent, true /* isHtml */);

        // Send email
        this.mailSender.send(mimeMessage);
    }

    /* 
     * Send HTML mail with attachment. 
     */
    public void sendMailWithAttachment(
            final String recipientName, final String recipientEmail, final String attachmentFileName,
            final byte[] attachmentBytes, final String attachmentContentType, final Locale locale)
            throws MessagingException {

        // Prepare the evaluation context
        final Context ctx = new Context(locale);
        ctx.setVariable("name", recipientName);
        ctx.setVariable("subscriptionDate", new Date());
        ctx.setVariable("hobbies", Arrays.asList("Cinema", "Sports", "Music"));

        // Prepare message using a Spring helper
        final MimeMessage mimeMessage = this.mailSender.createMimeMessage();
        final MimeMessageHelper message
                = new MimeMessageHelper(mimeMessage, true /* multipart */, "UTF-8");
        message.setSubject("Example HTML email with attachment");
        message.setFrom("thymeleaf@example.com");
        message.setTo(recipientEmail);

        // Create the HTML body using Thymeleaf
        final String htmlContent = this.htmlTemplateEngine.process("email-withattachment", ctx);
        message.setText(htmlContent, true /* isHtml */);

        // Add the attachment
        final InputStreamSource attachmentSource = new ByteArrayResource(attachmentBytes);
        message.addAttachment(
                attachmentFileName, attachmentSource, attachmentContentType);

        // Send mail
        this.mailSender.send(mimeMessage);
    }

    /* 
     * Send HTML mail with inline image
     */
    public void sendMailWithInline(
            final String recipientName, final String recipientEmail, final String imageResourceName,
            final byte[] imageBytes, final String imageContentType, final Locale locale)
            throws MessagingException {

        // Prepare the evaluation context
        final Context ctx = new Context(locale);
        ctx.setVariable("name", recipientName);
        ctx.setVariable("subscriptionDate", new Date());
        ctx.setVariable("hobbies", Arrays.asList("Cinema", "Sports", "Music"));
        ctx.setVariable("imageResourceName", imageResourceName); // so that we can reference it from HTML

        // Prepare message using a Spring helper
        final MimeMessage mimeMessage = this.mailSender.createMimeMessage();
        final MimeMessageHelper message
                = new MimeMessageHelper(mimeMessage, true /* multipart */, "UTF-8");
        message.setSubject("Example HTML email with inline image");
        message.setFrom("thymeleaf@example.com");
        message.setTo(recipientEmail);

        // Create the HTML body using Thymeleaf
        final String htmlContent = this.htmlTemplateEngine.process("email-inlineimage", ctx);
        message.setText(htmlContent, true /* isHtml */);

        // Add the inline image, referenced from the HTML code as "cid:${imageResourceName}"
        final InputStreamSource imageSource = new ByteArrayResource(imageBytes);
        message.addInline(imageResourceName, imageSource, imageContentType);

        // Send mail
        this.mailSender.send(mimeMessage);
    }

    /* 
     * Send HTML mail with inline image
     */
    public void sendEditableMail(
            final String recipientName, final String recipientEmail, final String htmlContent,
            final Locale locale)
            throws MessagingException {

        // Prepare message using a Spring helper
        final MimeMessage mimeMessage = this.mailSender.createMimeMessage();
        final MimeMessageHelper message
                = new MimeMessageHelper(mimeMessage, true /* multipart */, "UTF-8");
        message.setSubject("Example editable HTML email");
        message.setFrom("thymeleaf@example.com");
        message.setTo(recipientEmail);

        // FIXME: duplicated images in src/main/resources and src/main/webapp
        // Prepare the evaluation context
        final Context ctx = new Context(locale);
        ctx.setVariable("name", recipientName);
        ctx.setVariable("subscriptionDate", new Date());
        ctx.setVariable("hobbies", Arrays.asList("Cinema", "Sports", "Music"));

        // Create the HTML body using Thymeleaf
        final String output = htmlTemplateEngine.process(htmlContent, ctx);
        message.setText(output, true /* isHtml */);

        // Add the inline images, referenced from the HTML code as "cid:image-name"
        message.addInline("background", new ClassPathResource(BACKGROUND_IMAGE), PNG_MIME);
        message.addInline("logo-background", new ClassPathResource(LOGO_BACKGROUND_IMAGE), PNG_MIME);

        // Send mail
        this.mailSender.send(mimeMessage);
    }

    /*
     * Send HTML with password
     */
    public void sendPasswordMail(final String recipientName, final String password,
                                 final String recipientEmail, final String htmlContent, final Locale locale)
            throws MessagingException {

        // Prepare message using a Spring helper
        final MimeMessage mimeMessage = this.mailSender.createMimeMessage();
        final MimeMessageHelper message = new MimeMessageHelper(mimeMessage, true /* multipart */,
                "UTF-8");
        message.setSubject("MedPro account password recovery");
        message.setFrom("MedPro");
        message.setTo(recipientEmail);

        // Prepare the evaluation context
        final Context ctx = new Context(locale);
        ctx.setVariable("name", recipientName);
        ctx.setVariable("login", recipientName);
        ctx.setVariable("password", password);

        // Create the HTML body using Thymeleaf
        final String output = htmlTemplateEngine.process("password-reset", ctx);
        message.setText(output, true /* isHtml */);

        // Add the inline images, referenced from the HTML code as
        // "cid:image-name"
        message.addInline("logo", new ClassPathResource(BACKGROUND_IMAGE), PNG_MIME);
        message.addInline("main_bg", new ClassPathResource(LOGO_BACKGROUND_IMAGE),
                PNG_MIME);
        // Send mail
        this.mailSender.send(mimeMessage);
    }

    public void sendLinkWithDescription(final String recipientName, final String link,
                                        final String description, final String subject,
                                        final String recipientEmail, final String htmlContent)
            throws MessagingException {

        // Prepare message using a Spring helper
        final MimeMessage mimeMessage = this.mailSender.createMimeMessage();
        final MimeMessageHelper message = new MimeMessageHelper(mimeMessage, true /* multipart */,
                "UTF-8");
        message.setSubject(subject);
        message.setFrom("MedPro");
        message.setTo(recipientEmail);

        // Prepare the evaluation context
        final Context ctx = new Context(Locale.ENGLISH);
        ctx.setVariable("name", recipientName);
        ctx.setVariable("description", description);
        ctx.setVariable("link", "https://" + Constants.DOMAIN + link);

        // Create the HTML body using Thymeleaf
        final String output = htmlTemplateEngine.process(htmlContent, ctx);
        message.setText(output, true /* isHtml */);

        // Add the inline images, referenced from the HTML code as
        // "cid:image-name"
//		message.addInline("logo", new ClassPathResource(BACKGROUND_IMAGE), PNG_MIME);
//		message.addInline("main_bg", new ClassPathResource(LOGO_BACKGROUND_IMAGE), PNG_MIME);
        // Send mail
        this.mailSender.send(mimeMessage);
    }

    public void sendAppointmentConfirmation(final String recipientName, final String recipientEmail, final String date,
                                            final String time, final DoctorProfile doctorProfile, final Clinic clinic)
            throws MessagingException {

        // Prepare message using a Spring helper
        final MimeMessage mimeMessage = this.mailSender.createMimeMessage();
        final MimeMessageHelper message = new MimeMessageHelper(mimeMessage, true /* multipart */,
                "UTF-8");
        message.setSubject("Your appointment confirmation");
        message.setFrom("MedPro");
        message.setTo(recipientEmail);

        // Prepare the evaluation context
        final Context ctx = new Context(Locale.ENGLISH);
        ctx.setVariable("name", recipientName);
        ctx.setVariable("date", date);
        ctx.setVariable("time", time);
        ctx.setVariable("doctor", doctorProfile);
        ctx.setVariable("clinic", clinic);

        // Create the HTML body using Thymeleaf
        final String output = htmlTemplateEngine.process("appointment_confirmation", ctx);
        message.setText(output, true /* isHtml */);

        // Add the inline images, referenced from the HTML code as
        // "cid:image-name"
//        message.addInline("logo", new ClassPathResource(BACKGROUND_IMAGE), PNG_MIME);
//        message.addInline("main_bg", new ClassPathResource(LOGO_BACKGROUND_IMAGE), PNG_MIME);
        // Send mail
        this.mailSender.send(mimeMessage);
    }


    public void sendEmailToUs(final EmailMessage emailMessage)
            throws MessagingException, IOException, IllegalDataException {

        List<String> errors = validateAndGetAllErrorMessages(emailMessage);

        if (!errors.isEmpty()) {
            IllegalDataException illegalDataException = new IllegalDataException();
            illegalDataException.addCauses(errors);
            throw illegalDataException;
        }

        // Prepare message using a Spring helper
        final MimeMessage mimeMessage = this.mailSender.createMimeMessage();
        final MimeMessageHelper message = new MimeMessageHelper(mimeMessage, true /* multipart */,
                "UTF-8");
        message.setSubject(emailMessage.getSubject());
        message.setFrom("MedPro");
        List<String> stringsTo = Arrays.asList(environmentVariablesAndProperties.getEmailsToSendFromFormFeedback().split(","));

        for (String to : stringsTo) {
            message.addTo(to);
        }

        message.setText(String.format("Someone with email %s sent you a message: \n%s",
                emailMessage.getSenderEmail(), emailMessage.getText()));

        // Send mail
        this.mailSender.send(mimeMessage);
    }

    private List<String> validateAndGetAllErrorMessages(EmailMessage emailMessage) throws IOException {
        List<String> errors = new ArrayList<>();
        errors.addAll(validationService.validateEmail(emailMessage.getSenderEmail()));
        errors.addAll(validationService.validateNotEmptyField(emailMessage.getSubject(), "Subject"));
        errors.addAll(validationService.validateNotEmptyField(emailMessage.getText(), "Text"));

        if (!recaptchaVerifierService.verifyRecaptchaResponse(emailMessage.getRecaptchaResponse())) {
            errors.add("Wrong recaptcha.");
        }
        return errors;
    }

}
