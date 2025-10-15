package org.example.devlap_sub.controller.web;

import org.example.devlap_sub.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RootController {

    @Autowired
    private UserRepository userRepository;

    /**
     * Redirect root to the first available user's profile if present; otherwise fallback.
     */
    @GetMapping("/")
    public String redirectToUserProfile() {
        return userRepository.findAll().stream()
                .findFirst()
                .map(user -> "redirect:/users/" + user.getId() + "/profile")
                .orElse("redirect:/users/1/profile");
    }
}
