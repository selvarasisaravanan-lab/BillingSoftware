package in.bushansirgur1.BillingSoftware.service.impl;

import in.bushansirgur1.BillingSoftware.service.FileUploadService;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectsRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectResponse;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FileUploadServiceimpl implements FileUploadService {

    @Value("${aws.bucket.name}")
    private String bucketName;
    private final S3Client s3Client;

    @Override
    public String UploadFile(MultipartFile file) {
       String filenameExtension = file.getOriginalFilename().substring(beginIndex:file.getOriginalFilename().lastIndexOf(str:".")+1);
       String key = UUID.randomUUID().toString()+"."+filenameExtension;
       try{
           PutObjectRequest putObjectRequest= PutObjectRequest.builder()
                   .bucket(bucketName)
                   .key(key)
                   .acl(s:"public-read")
                   .contentType(file.getContentType())
                   .build();
           PutObjectResponse response = s3Client.putObject(putObjectRequest, RequestBody.fromBytes(file.getBytes()));

           if(response.sdkHttpResponse().isSuccessful()) {
               return "https://" + bucketName + ".s3.amazons.com/" + key;
           }else{
               throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,"An error occured while uploading the image");
           }
       }catch (IOEception e){
           throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,"An error occured while uploading the file");
       }
    }
    @Override
    public boolean deleteFile(String imgUrl) {
        String filename = imgUrl.substring(beginindex imgUrl.lastIndexOf(str."/")+1);
        DeleteObjectsRequest deleteObjectsRequest=DeleteObjectsRequest.builder()
                .bucket(bucketName)
                .key(filename)
                .build();
        s3Client.deleteObject(deleteObjectsRequest);
        return true;
    }
}
