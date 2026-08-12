/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import load.LoadNumber;
import num.Operator;
import num.Number;

/**
 *
 * @author Admin
 */
@WebServlet(name = "MainController", urlPatterns = {"/MainController"})
public class MainController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet MainController</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet MainController at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String n1 = request.getParameter("Number1");
        String n2 = request.getParameter("Number2");
        String op = request.getParameter("Operator");
        
        String msg = "";
        boolean success = true;
        
        Number number = null;
        LoadNumber ld = new LoadNumber();
        Operator o = Operator.fromOperator(op);
        
        if(!ld.isValid(n1, n2)){
            msg = "Value khong hop le";
            success = false;
        }
        else if(o == null){
            msg = "Value khong hop le";
            success = false;
        }
        else{
            number = ld.load(n1, n2);
            
            switch (o) {
                case ADD:
                    number.setResult(number.getNumber1()+ number.getNumber2());
                    break;
                case SUBTRACT:
                    number.setResult(number.getNumber1() - number.getNumber2());
                    break;
                case MULTIPLY:
                    number.setResult(number.getNumber1() * number.getNumber2());
                    break;
                case DIVIDE:
                    if(number.getNumber2() == 0){
                           success = false;
                           msg = "Gia tri khong the chia cho 0";
                    }
                    else{
                    number.setResult(number.getNumber1() / number.getNumber2());
                    }
                    break;
                default:
                    msg = "Value khong hop le";
            }
        }
        if(success == false){
        request.setAttribute("Error", msg);
        request.getRequestDispatcher("index.jsp").forward(request, response);
        return; // dung neu la false ko chay xuong duoi cau len hduoi
        }
        request.setAttribute("Result", number);
        request.getRequestDispatcher("success.jsp").forward(request, response);
    }


    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
