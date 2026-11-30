package com.example.urlshortener.servlet;

import com.example.urlshortener.dao.UrlDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/r/*")
public class RedirectServlet extends HttpServlet {

    private UrlDAO urlDAO;

    @Override
    public void init() {
        urlDAO = new UrlDAO();
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getPathInfo();

        if (path == null || path.length() <= 1) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST
            );

            return;
        }

        // Remove the first '/'
        String shortCode = path.substring(1);

        try {

            String longUrl =
                    urlDAO.getLongUrl(shortCode);

            if (longUrl == null) {

                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND,
                        "Short URL not found"
                );

                return;
            }

            // Redirect user to original URL
            response.sendRedirect(longUrl);

        } catch (Exception e) {

            e.printStackTrace();

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );
        }
    }
}