package vn.edu.hcmute.day9.example3.service;

import org.springframework.web.multipart.MultipartFile;

public interface ImageStorageService {
    StoredImage store(MultipartFile image);
    void delete(StoredImage image);
    record StoredImage(String url, String publicId) { }
}
