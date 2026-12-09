package com.college.sms.web;

import jakarta.servlet.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {
    @GetMapping("/login") public String login(HttpServletRequest request, Model model) {
        Cookie[] cookies=request.getCookies();
        if(cookies!=null) for(Cookie c:cookies) if("rememberUser".equals(c.getName())) model.addAttribute("remembered",c.getValue());
        return "login";
    }
    @PostMapping("/login") public String doLogin(@RequestParam String username, @RequestParam String password,
          @RequestParam(required=false) String remember, HttpServletRequest request, HttpServletResponse response, Model model) {
        if(!"student".equals(username) || !"java123".equals(password)) {
            model.addAttribute("error","Invalid username or password."); return "login";
        }
        request.getSession(true).setAttribute("loggedInUser",username);
        Cookie cookie=new Cookie("rememberUser", "on".equals(remember)?username:"");
        cookie.setMaxAge("on".equals(remember)?7*24*60*60:0);
        cookie.setHttpOnly(true); cookie.setPath(request.getContextPath().isEmpty()?"/":request.getContextPath());
        response.addCookie(cookie);
        return "redirect:/students";
    }
    @GetMapping("/logout") public String logout(HttpServletRequest request) {
        HttpSession session=request.getSession(false); if(session!=null) session.invalidate();
        return "redirect:/login";
    }
}
