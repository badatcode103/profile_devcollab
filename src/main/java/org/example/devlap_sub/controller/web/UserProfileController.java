package org.example.devlap_sub.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/users")
public class UserProfileController {

    /**
     * Điều hướng đến trang xem profile.
     * @param id ID của người dùng.
     * @param model Model để truyền dữ liệu cho view.
     * @return Tên của template HTML.
     */
    @GetMapping("/{id}/profile")
    public String showUserProfilePage(@PathVariable Long id, Model model) {
        model.addAttribute("userId", id);
        return "user-profile";
    }

    /**
     * Điều hướng đến trang chỉnh sửa profile.
     * @param id ID của người dùng.
     * @param model Model để truyền dữ liệu cho view.
     * @return Tên của template HTML.
     */
    @GetMapping("/{id}/edit")
    public String showEditProfilePage(@PathVariable Long id, Model model) {
        model.addAttribute("userId", id);
        return "edit-profile";
    }
}
