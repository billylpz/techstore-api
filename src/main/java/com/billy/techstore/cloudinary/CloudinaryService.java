package com.billy.techstore.cloudinary;

import java.io.IOException;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CloudinaryService {
    private final Cloudinary cloudinary;

    // método para enviar los archivos a nuestra nube en Cloudinary
    public Map<String, Object> uploadFile(MultipartFile file, String folderName) throws IOException {
        Map<String, Object> uploadResult = cloudinary.uploader().upload(file.getBytes(),
                ObjectUtils.asMap("resource_type", "auto",
                    "folder", "tech-store/products/" + folderName,
                    "use_filename", true));
        return uploadResult;
    }
    public void destroyPreviousImage( String publicId) throws IOException{
        cloudinary.uploader().destroy(publicId, ObjectUtils.emptyMap());
    }
}
