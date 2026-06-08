package in.bushansirgur1.BillingSoftware.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileUploadService {
    String UploadFile(MultipartFile file);
    boolean deleteFile(String imgUrl);
}
