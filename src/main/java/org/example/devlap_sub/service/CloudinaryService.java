package org.example.devlap_sub.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
public class CloudinaryService {

    @Autowired
    private Cloudinary cloudinary;

    /**
     * Uploads a file to Cloudinary.
     * @param file The file to upload, received from the client.
     * @return The secure URL of the uploaded file.
     * @throws IOException if an error occurs during upload.
     */
    public String uploadFile(MultipartFile file) throws IOException {
        // Upload the file to Cloudinary. `ObjectUtils.emptyMap()` can be used to specify upload options.
        Map uploadResult = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());
        
        // The result map contains information about the uploaded file.
        // We are interested in the 'secure_url', which is the HTTPS URL.
        return (String) uploadResult.get("secure_url");
    }
}
