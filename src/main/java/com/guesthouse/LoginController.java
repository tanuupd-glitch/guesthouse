package com.guesthouse;

import com.guesthouse.model.Admin;
import com.guesthouse.model.Employee;
import com.guesthouse.model.Guest;
import com.guesthouse.repository.AdminRepository;
import com.guesthouse.repository.EmployeeRepository;
import com.guesthouse.repository.GuestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
public class LoginController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private GuestRepository guestRepository;

    @Autowired
    private AdminRepository adminRepository;

    @GetMapping("/")
    public String welcomePage() {
        return "welcome";
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "welcome";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }

    @GetMapping("/forgot-password")
    public String forgotPasswordPage() {
        return "forgot-password";
    }

    @PostMapping("/forgot-password")
    public String resetPassword(@RequestParam String userType,
                                 @RequestParam(required = false) String mobile,
                                 @RequestParam(required = false) String employeeId,
                                 @RequestParam(required = false) String guestMobile,
                                 @RequestParam(required = false) String referenceCode,
                                 @RequestParam(required = false) String adminUsername,
                                 @RequestParam(required = false) String adminEmail,
                                 @RequestParam String newPassword,
                                 @RequestParam String confirmPassword,
                                 Model model) {

        if (!newPassword.equals(confirmPassword)) {
            model.addAttribute("error", "Passwords do not match. Please try again.");
            return "forgot-password";
        }

        if (userType.equals("employee")) {
            if (mobile == null || employeeId == null || mobile.isEmpty() || employeeId.isEmpty()) {
                model.addAttribute("error", "Please enter both Mobile Number and Employee ID.");
                return "forgot-password";
            }
            Optional<Employee> employee = employeeRepository.findByMobile(mobile);
            if (employee.isEmpty() || !employee.get().getEmployeeId().equalsIgnoreCase(employeeId)) {
                model.addAttribute("error", "We couldn't verify your identity. Please check your Mobile Number and Employee ID.");
                return "forgot-password";
            }
            Employee e = employee.get();
            e.setPassword(newPassword);
            employeeRepository.save(e);
            model.addAttribute("success", "Password reset successfully! You can now login with your new password.");
            return "forgot-password";
        }

        if (userType.equals("guest")) {
            if (guestMobile == null || referenceCode == null || guestMobile.isEmpty() || referenceCode.isEmpty()) {
                model.addAttribute("error", "Please enter both Mobile Number and Reference Code.");
                return "forgot-password";
            }
            Optional<Guest> guest = guestRepository.findByMobileAndReferenceCode(guestMobile, referenceCode);
            if (guest.isEmpty()) {
                model.addAttribute("error", "We couldn't verify your identity. Please check your Mobile Number and Reference Code.");
                return "forgot-password";
            }
            Guest g = guest.get();
            g.setPassword(newPassword);
            guestRepository.save(g);
            model.addAttribute("success", "Password reset successfully! You can now login with your new password.");
            return "forgot-password";
        }

        if (userType.equals("admin")) {
            if (adminUsername == null || adminEmail == null || adminUsername.isEmpty() || adminEmail.isEmpty()) {
                model.addAttribute("error", "Please enter both Username and Registered Email.");
                return "forgot-password";
            }
            Optional<Admin> admin = adminRepository.findByUsername(adminUsername);
            if (admin.isEmpty() || admin.get().getEmail() == null || !admin.get().getEmail().equalsIgnoreCase(adminEmail)) {
                model.addAttribute("error", "We couldn't verify your identity. Please check your Username and Registered Email.");
                return "forgot-password";
            }
            Admin a = admin.get();
            a.setPassword(newPassword);
            adminRepository.save(a);
            model.addAttribute("success", "Password reset successfully! You can now login with your new password.");
            return "forgot-password";
        }

        model.addAttribute("error", "Please select a valid account type.");
        return "forgot-password";
    }
}