package vn.edu.hcmute.day9.example3.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.UUID;

@Service
public class ConfiguredImageStorageService implements ImageStorageService {
    private final Cloudinary cloudinary;
    @Value("${app.storage.mode:local}") private String mode;
    @Value("${app.storage.local-dir:uploads}") private String uploadDir;
    public ConfiguredImageStorageService(Cloudinary cloudinary) { this.cloudinary = cloudinary; }
    @Override public StoredImage store(MultipartFile image) {
        if (image == null || image.isEmpty()) return null;
        if (image.getContentType() == null || !image.getContentType().startsWith("image/")) throw new IllegalArgumentException("Chỉ chấp nhận tệp ảnh.");
        if (image.getSize() > 10L * 1024 * 1024) throw new IllegalArgumentException("Ảnh không được lớn hơn 10 MB.");
        try {
            if ("cloudinary".equalsIgnoreCase(mode)) {
                Map<?, ?> result = cloudinary.uploader().upload(image.getBytes(), ObjectUtils.asMap("folder", "day9-products"));
                return new StoredImage(String.valueOf(result.get("secure_url")), String.valueOf(result.get("public_id")));
            }
            String ext = StringUtils.getFilenameExtension(image.getOriginalFilename());
            String name = UUID.randomUUID() + (ext == null ? ".img" : "." + ext.replaceAll("[^A-Za-z0-9]", ""));
            Path folder = Path.of(uploadDir).toAbsolutePath().normalize(); Files.createDirectories(folder);
            Files.copy(image.getInputStream(), folder.resolve(name));
            return new StoredImage("/uploads/" + name, name);
        } catch (Exception e) { throw new IllegalStateException("Không thể lưu ảnh: " + e.getMessage(), e); }
    }
    @Override public void delete(StoredImage image) {
        if (image == null || image.publicId() == null || image.publicId().isBlank()) return;
        try {
            if ("cloudinary".equalsIgnoreCase(mode)) cloudinary.uploader().destroy(image.publicId(), ObjectUtils.emptyMap());
            else Files.deleteIfExists(Path.of(uploadDir).toAbsolutePath().normalize().resolve(image.publicId()).normalize());
        } catch (Exception ignored) { /* Old images are harmless if a remote delete fails. */ }
    }
}
