package com.codegnan.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.codegnan.dto.ParkingSlot;
import com.codegnan.service.ParkingSlotService;
import com.codegnan.service.ParkingSlotServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("*.do")
public class ParkingSlotController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    ParkingSlotService service = new ParkingSlotServiceImpl();

    // ===================== GET =====================
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String uri = req.getRequestURI();
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        // -------- LIST SLOTS --------
        if (uri.endsWith("list.do")) {
            List<ParkingSlot> list = service.getAllSlots();

            out.println("<html><body style='font-family:Segoe UI;background:#f4f6f9'>");
            out.println("<h2 align='center'>🚗 Parking Slots</h2>");
            out.println("<table border='1' align='center' cellpadding='10'>");
            out.println("<tr><th>ID</th><th>Vehicle</th><th>Owner</th><th>Type</th><th>Amount</th></tr>");

            for (ParkingSlot p : list) {
                out.println("<tr>");
                out.println("<td>" + p.getSlotId() + "</td>");
                out.println("<td>" + p.getVehicleNo() + "</td>");
                out.println("<td>" + p.getOwnerName() + "</td>");

                out.println("<td>" + p.getType() + "</td>");
                out.println("<td>" + p.getAmount() + "</td>");
                out.println("</tr>");
            }

            out.println("</table></body></html>");
        }

        // -------- SEARCH SLOT --------
        else if (uri.endsWith("search.do")) {
            int id = Integer.parseInt(req.getParameter("slotId"));
            ParkingSlot p = service.getSlotById(id);

            if (p == null) {
                req.getRequestDispatcher("notexisted.html").forward(req, res);
            } else {
                out.println("<html><body>");
                out.println("<h2>Slot Details</h2>");
                out.println("<p><b>ID:</b> " + p.getSlotId() + "</p>");
                out.println("<p><b>Vehicle:</b> " + p.getVehicleNo() + "</p>");
                out.println("<td>" + p.getOwnerName() + "</td>");
                out.println("<p><b>Type:</b> " + p.getType() + "</p>");
                out.println("<p><b>Amount:</b> " + p.getAmount() + "</p>");
                out.println("</body></html>");
            }
        }
    }

    // ===================== POST =====================
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String uri = req.getRequestURI();

        // -------- ADD SLOT --------
        if (uri.endsWith("add.do")) {
            ParkingSlot p = new ParkingSlot(
                    Integer.parseInt(req.getParameter("slotId")),
                    req.getParameter("vehicleNo"),
                    req.getParameter("owner"),
                    req.getParameter("type"),
                    Double.parseDouble(req.getParameter("amount"))
            );
            redirect(service.addSlot(p), req, res);
        }

        // -------- UPDATE SLOT --------
        else if (uri.endsWith("update.do")) {
            ParkingSlot p = new ParkingSlot(
                    Integer.parseInt(req.getParameter("slotId")),
                    req.getParameter("vehicleNo"),
                    req.getParameter("owner"),
                    req.getParameter("type"),
                    Double.parseDouble(req.getParameter("amount"))
            );
            redirect(service.updateSlot(p), req, res);
        }

        // -------- DELETE SLOT --------
        else if (uri.endsWith("delete.do")) {
            int id = Integer.parseInt(req.getParameter("slotId"));
            redirect(service.deleteSlot(id), req, res);
        }
    }

    // ===================== REDIRECT =====================
    private void redirect(String status, HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        if ("success".equals(status))
            req.getRequestDispatcher("success.html").forward(req, res);
        else if ("existed".equals(status))
            req.getRequestDispatcher("existed.html").forward(req, res);
        else
            req.getRequestDispatcher("failure.html").forward(req, res);
    }
}
