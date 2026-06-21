package com.servlet.filehandler;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;

public class DownloadFile  extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        try {
            response.setContentType("application/octet-stream");
            response.setHeader("Content-Disposition", "attachment; filename=test.txt");

            FileInputStream fis = new FileInputStream("C:/uploads/test.txt");
            OutputStream os = response.getOutputStream();

            int data;
            while ((data = fis.read()) != -1) {
                os.write(data);
            }

            fis.close();
            os.close();

        } catch (Exception e) {
            response.getWriter().println("ERROR: " + e.getMessage());
        }
    }


}
