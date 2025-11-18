package ServletTask;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;

public class UserChecker extends HttpServlet {
    ArrayList<UserDetails> userlist=new ArrayList<UserDetails>();
    public  void init() throws ServletException{
        userlist.add(new UserDetails("subash",101,"subash@gmail.com","1234a",1234566898));
        userlist.add(new UserDetails("sivan",102,"sivan@gmail.com","1234b",1234587698));
        userlist.add(new UserDetails("mano",103,"mano@gmail.com","1234c",1434599898));
        userlist.add(new UserDetails("devi",104,"devi@gmail.com","1234d",1114566898));
        userlist.add(new UserDetails("maran",105,"maran@gmail.com","1234e",1124566898));
    }
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
       String email= req.getParameter("email");
       String password=req.getParameter("password");
       boolean found =false;
       for(UserDetails u:userlist){
           if(u.getEmail().equals(email) && u.getPassword().equals(password)){
               found=true;
               break;
           }
       }
       if(found){
           RequestDispatcher rd=req.getRequestDispatcher("/welcome");
           rd.forward(req,res);
       }
       else{
           res.sendRedirect("WrongUser.html");
       }
    }

}

