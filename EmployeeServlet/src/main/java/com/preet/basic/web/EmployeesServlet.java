package com.preet.basic.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.preet.basic.dao.EmployeeDao;
import com.preet.basic.dao.EmployeeDaoImpl;
import com.preet.basic.model.Employee;
import com.preet.basic.model.Response;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/employee")
public class EmployeesServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private EmployeeDao dao = new EmployeeDaoImpl();
    private Gson gson = new GsonBuilder().setPrettyPrinting().create();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();

        if (action == null || action.isBlank()) {
            out.print(gson.toJson(new Response<>(null, "No action provided", false)));
            return;
        }

        switch (action.toLowerCase()) {
            case "list":
                Response<List<Employee>> listResp = dao.showAllRecords();
                writeJsonResponse(out, listResp);
                break;

            case "search":
                String idStr = request.getParameter("empId");
                if (idStr == null || idStr.isBlank()) {
                    writeJsonResponse(out, new Response<>(null, "empId is required", false));
                    return;
                }
                Integer id = Integer.parseInt(idStr.trim());
                Response<Employee> searchResp = dao.searchRecord(id);
                writeJsonResponse(out, searchResp);
                break;

            case "searchbyname":
                String name = request.getParameter("empName");
                if (name == null || name.isBlank()) {
                    writeJsonResponse(out, new Response<>(null, "empName is required", false));
                    return;
                }
                Response<List<Employee>> nameResp = dao.searchAllRecord(name.trim());
                writeJsonResponse(out, nameResp);
                break;

            default:
                out.print(gson.toJson(new Response<>(null, "Invalid action", false)));
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();

        if (action == null || action.isBlank()) {
            writeJsonResponse(out, new Response<>(null, "No action provided", false));
            return;
        }

        try {
            if ("add".equalsIgnoreCase(action)) {
                String empIdStr = request.getParameter("empId");
                String empName = request.getParameter("empName");
                String empSalStr = request.getParameter("empSal");

                if (empIdStr == null || empIdStr.isBlank() ||
                    empName == null || empName.isBlank() ||
                    empSalStr == null || empSalStr.isBlank()) {
                    writeJsonResponse(out, new Response<>(null, "empId, empName and empSal are required", false));
                    return;
                }

                Employee emp = new Employee();
   
                emp.setEmpNo( Integer.parseInt(empIdStr.trim()));
                emp.setEmpName(empName.trim());
                emp.setEmpSal(Double.parseDouble(empSalStr.trim()));

                Response<Employee> res = dao.addRecord(emp);
                writeJsonResponse(out, res);

            } else if ("update".equalsIgnoreCase(action)) {
            	String empIdStr = request.getParameter("empId");
                String empName = request.getParameter("empName");
                String empSalStr = request.getParameter("empSal");

                if (empIdStr == null || empIdStr.isBlank() ||
                    empName == null || empName.isBlank() ||
                    empSalStr == null || empSalStr.isBlank()) {
                    writeJsonResponse(out, new Response<>(null, "empId, empName and empSal are required", false));
                    return;
                }

                Employee emp = new Employee();
   
                emp.setEmpNo( Integer.parseInt(empIdStr.trim()));
                emp.setEmpName(empName.trim());
                emp.setEmpSal(Double.parseDouble(empSalStr.trim()));

                Response<Employee> res = dao.updateRecord(emp);
                writeJsonResponse(out, res);

            } else if ("delete".equalsIgnoreCase(action)) {
                String empIdStr = request.getParameter("empId");
                if (empIdStr == null || empIdStr.isBlank()) {
                    writeJsonResponse(out, new Response<>(null, "empId is required", false));
                    return;
                }

                Integer empId = Integer.parseInt(empIdStr.trim());
                Response<Integer> delResp = dao.deleteRecord(empId);
                writeJsonResponse(out, delResp);

            } else {
                out.print(gson.toJson(new Response<>(null, "Invalid POST action", false)));
            }
        } catch (NumberFormatException e) {
            writeJsonResponse(out, new Response<>(null, "Invalid number format: " + e.getMessage(), false));
        }
    }

    private <T> void writeJsonResponse(PrintWriter out, Response<T> resp) {
        String json = gson.toJson(resp);
        out.write(json);
    }
}
