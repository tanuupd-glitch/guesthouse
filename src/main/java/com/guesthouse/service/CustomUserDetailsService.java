package com.guesthouse.service;

import com.guesthouse.model.Admin;
import com.guesthouse.model.Employee;
import com.guesthouse.model.Guest;
import com.guesthouse.repository.AdminRepository;
import com.guesthouse.repository.EmployeeRepository;
import com.guesthouse.repository.GuestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private GuestRepository guestRepository;

    @Autowired
    private AdminRepository adminRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        // Check admin first
        Optional<Admin> admin = adminRepository.findByUsername(username);
        if (admin.isPresent()) {
            return new User(
                admin.get().getUsername(),
                admin.get().getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_ADMIN"))
            );
        }

        // Check employee by mobile
        Optional<Employee> employee = employeeRepository.findByMobile(username);
        if (employee.isPresent()) {
            return new User(
                employee.get().getMobile(),
                employee.get().getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_EMPLOYEE"))
            );
        }

        // Check guest by mobile
        Optional<Guest> guest = guestRepository.findByMobile(username);
        if (guest.isPresent()) {
            return new User(
                guest.get().getMobile(),
                guest.get().getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_GUEST"))
            );
        }

        throw new UsernameNotFoundException("User not found: " + username);
    }
}