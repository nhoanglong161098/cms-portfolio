package com.draco.portfolio_cms.controller;

import com.draco.portfolio_cms.service.EmailService;
import com.draco.portfolio_cms.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/email")
@RequiredArgsConstructor
public class EmailController {
    private final ProfileService profileService;
    private final EmailService emailService;

}
