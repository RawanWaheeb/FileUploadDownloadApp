package com.servlet.filehandler;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.io.IOException;






@MultipartConfig
public class UploadFile extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Part filePart = request.getPart("file");

        String fileName = filePart.getSubmittedFileName();
        long fileSize = filePart.getSize();

        filePart.write("C:/uploads/" + fileName);
    }

}
