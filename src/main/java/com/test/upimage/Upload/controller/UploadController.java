package com.test.upimage.Upload.controller;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.util.Map;
import java.util.UUID;

@RestController
public class UploadController {

    @Autowired
    private Cloudinary cloudinary;

    @PostMapping("/image")
    public String uploadImage(@RequestParam("file") MultipartFile file) {

        try {
            // ✅ 1. Validar se arquivo não está vazio
            if (file.isEmpty()) {
                throw new RuntimeException("Arquivo vazio");
            }

            // ✅ 2. Limitar tamanho (2MB)
            if (file.getSize() > 2 * 1024 * 1024) {
                throw new RuntimeException("Arquivo muito grande");
            }

            // ✅ 3. Validar se é imagem REAL
            BufferedImage image = ImageIO.read(file.getInputStream());
            if (image == null) {
                throw new RuntimeException("Arquivo não é uma imagem válida");
            }

            // ✅ 4. Validar extensão (extra segurança)
            String filename = file.getOriginalFilename();
            if (filename == null ||
                    (!filename.endsWith(".jpg") &&
                            !filename.endsWith(".jpeg") &&
                            !filename.endsWith(".png"))) {
                throw new RuntimeException("Formato inválido");
            }

            // ✅ 5. Gerar nome seguro
            String publicId = "produtos/" + UUID.randomUUID();

            // ✅ 6. Upload com restrições
            Map uploadResult = cloudinary.uploader().upload(
                    file.getBytes(),
                    ObjectUtils.asMap(
                            "public_id", publicId,
                            "resource_type", "image"
                    )
            );

            return uploadResult.get("secure_url").toString();

        } catch (Exception e) {
            throw new RuntimeException("Erro ao enviar imagem", e);
        }
    }
}