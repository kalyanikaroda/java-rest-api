package com.example.servlet;

import com.example.model.Item;
import com.example.model.ItemStore;
import com.google.gson.Gson;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/items")
public class ItemServlet extends HttpServlet {

    private Gson gson = new Gson();

    // ADD ITEM (POST)
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");

        Item item = gson.fromJson(request.getReader(), Item.class);

        // Input Validation
        if (item.getName() == null || item.getName().isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("Name is required");
            return;
        }

        ItemStore.items.add(item);

        response.getWriter().write(gson.toJson(item));
    }

    // GET ITEM BY ID
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
throws ServletException, IOException {

response.setContentType("application/json");

String idParam = request.getParameter("id");

// ✅ Check null or empty
if (idParam == null || idParam.trim().isEmpty()) {
response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
response.getWriter().write("ID is required");
return;
}

int id;

try {
// ✅ TRIM removes extra spaces/newline
id = Integer.parseInt(idParam.trim());
} catch (NumberFormatException e) {
response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
response.getWriter().write("Invalid ID format");
return;
}

for (Item item : ItemStore.items) {
if (item.getId() == id) {
   response.getWriter().write(gson.toJson(item));
   return;
}
}

response.setStatus(HttpServletResponse.SC_NOT_FOUND);
response.getWriter().write("Item not found");
}

}
