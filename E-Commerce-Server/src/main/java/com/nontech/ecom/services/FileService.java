/**
 * Created By Arun Singh
 * Date:26-08-2025
 * Time:08:25
 * Project Name:Embark-X
 */

package com.nontech.ecom.services;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface FileService {


    String uploadImage(String path, MultipartFile file) throws IOException;
}
