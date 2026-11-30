package com.example.urlshortener.servlet;

import com.example.urlshortener.dao.UrlDAO;
import com.example.urlshortener.util.Base62;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/shorten")
public class ShortenServlet extends HttpServlet {

    private UrlDAO urlDAO;

    @Override
    public void init() {
        urlDAO = new UrlDAO();
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String longUrl = request.getParameter("longUrl");

        if (longUrl == null || longUrl.trim().isEmpty()) {

            response.getWriter().println(
                    "URL cannot be empty"
            );

            return;
        }

        try {

            // 1. Check whether URL already exists
            String existingShortCode =
                    urlDAO.getShortCode(longUrl);

            String shortCode;

            if (existingShortCode != null) {

                // URL already exists
                shortCode = existingShortCode;

            } else {

                // 2. Store new URL and get unique database ID
                long id = urlDAO.insertUrl(longUrl);

                // 3. Convert ID to Base62
                shortCode = Base62.encode(id);

                // 4. Save short code in database
                urlDAO.updateShortCode(id, shortCode);
            }

            // 5. Create the short URL
            String shortUrl =
                    request.getScheme()
                    + "://"
                    + request.getServerName()
                    + ":"
                    + request.getServerPort()
                    + request.getContextPath()
                    + "/r/"
                    + shortCode;

            response.setContentType("text/html");

            response.getWriter().println(
                    "<h2>Your Short URL</h2>"
            );

            response.getWriter().println(
                    "<a href='" +
                    shortUrl +
                    "'>" +
                    shortUrl +
                    "</a>"
            );

        } catch (Exception e) {

            e.printStackTrace();

            response.setStatus(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );

            response.getWriter().println(
                    "Something went wrong"
            );
        }
    }
}