package org.example.devlap_sub.service;

import org.example.devlap_sub.dto.UserProfileDto;
import org.example.devlap_sub.dto.UserPatchDto;

public interface UserService {

    /**
     * Lấy thông tin chi tiết của người dùng, bao gồm cả các dự án và công việc liên quan.
     * @param userId ID của người dùng cần tìm.
     * @return Một đối tượng UserProfileDto chứa thông tin đầy đủ.
     */
    UserProfileDto getUserProfileById(Long userId);

    /**
     * Cập nhật một phần thông tin profile của người dùng.
     * @param userId ID của người dùng cần cập nhật.
     * @param userPatchDto DTO chứa các trường thông tin cần thay đổi.
     * @return Một đối tượng UserProfileDto chứa thông tin sau khi đã cập nhật.
     */
    UserProfileDto patchUserProfile(Long userId, UserPatchDto userPatchDto);

}
