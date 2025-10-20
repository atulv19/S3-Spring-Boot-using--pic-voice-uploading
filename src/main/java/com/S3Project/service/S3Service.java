package com.S3Project.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.util.UUID;

import static org.springframework.cglib.core.CollectionUtils.bucket;

@Service
public class S3Service {

    @Autowired
    private S3Client s3Client;


    @Value("${cloud.aws.bucketName}")
    private String bucketName;

    public String  uploadFile( MultipartFile file) throws IOException{
        String key = "Upload file"+ UUID.randomUUID() + "-" + file.getOriginalFilename();

        PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                .bucket(bucketName)
                .key(key)
                .contentType(file.getContentType())
                .build();

        s3Client.putObject(putObjectRequest, RequestBody.fromBytes(file.getBytes()));
        return String.format(bucketName, key);


    }
}
