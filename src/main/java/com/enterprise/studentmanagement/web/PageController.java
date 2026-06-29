package com.enterprise.studentmanagement.web;

import com.enterprise.studentmanagement.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class PageController {

    private final DashboardService dashboardService;

    @GetMapping({"/", "/index"})
    public String index() {
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/dashboard/admin")
    public String adminDashboard(Model model) {
        model.addAttribute("dashboard", dashboardService.getAdminDashboard());
        return "dashboard/admin";
    }

    @GetMapping("/dashboard/faculty")
    public String facultyDashboard() {
        return "dashboard/faculty";
    }

    @GetMapping("/dashboard/student")
    public String studentDashboard() {
        return "dashboard/student";
    }

    @GetMapping("/students")
    public String students() {
        return "students/list";
    }

    @GetMapping("/reports")
    public String reports() {
        return "reports/index";
    }

    @GetMapping("/departments")
    public String departments() {
        return "departments/list";
    }

    @GetMapping("/faculty")
    public String faculty() {
        return "faculty/list";
    }

    @GetMapping("/courses")
    public String courses() {
        return "courses/list";
    }

    @GetMapping("/attendance")
    public String attendance() {
        return "attendance/index";
    }

    @GetMapping("/marks")
    public String marks() {
        return "marks/index";
    }

    @GetMapping("/fees")
    public String fees() {
        return "fees/index";
    }

    @GetMapping("/notifications")
    public String notifications() {
        return "notifications/index";
    }
}
