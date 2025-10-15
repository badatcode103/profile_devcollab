package org.example.devlap_sub.controller.api;

import org.example.devlap_sub.dto.UserProfileDto;
import org.example.devlap_sub.dto.UserPatchDto;
import org.example.devlap_sub.service.CloudinaryService;
import org.example.devlap_sub.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/users")
public class UserApiController {

    @Autowired
    private UserService userService;

    @Autowired
    private CloudinaryService cloudinaryService;

    /**
     * API để lấy thông tin profile của người dùng.
     */
    @GetMapping("/{id}/profile")
    public ResponseEntity<UserProfileDto> getUserProfileData(@PathVariable Long id) {
        try {
            UserProfileDto userProfile = userService.getUserProfileById(id);
            return ResponseEntity.ok(userProfile);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * API để cập nhật một phần thông tin profile của người dùng.
     */
    @PatchMapping("/{id}")
    public ResponseEntity<UserProfileDto> patchUserProfile(@PathVariable Long id, @RequestBody UserPatchDto userPatchDto) {
        try {
            UserProfileDto updatedProfile = userService.patchUserProfile(id, userPatchDto);
            return ResponseEntity.ok(updatedProfile);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * API để upload avatar mới cho người dùng.
     * @param id ID của người dùng.
     * @param file File ảnh được gửi lên.
     * @return DTO chứa thông tin đã được cập nhật với URL avatar mới.
     */
    @PostMapping("/{id}/avatar")
    public ResponseEntity<UserProfileDto> uploadAvatar(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        try {
            // 1. Upload file to Cloudinary and get the URL
            String avatarUrl = cloudinaryService.uploadFile(file);

            // 2. Create a patch DTO to update only the avatarUrl field
            UserPatchDto patchDto = new UserPatchDto();
            patchDto.setAvatarUrl(avatarUrl);

            // 3. Call the existing patch service to update the user
            UserProfileDto updatedProfile = userService.patchUserProfile(id, patchDto);

            return ResponseEntity.ok(updatedProfile);
        } catch (IOException e) {
            // Handle upload error
            return ResponseEntity.internalServerError().build();
        } catch (RuntimeException e) {
            // Handle user not found error
            return ResponseEntity.notFound().build();
        }
    }
}
