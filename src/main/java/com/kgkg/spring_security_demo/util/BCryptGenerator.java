package com.kgkg.spring_security_demo.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class BCryptGenerator {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        System.out.println("user password : " + encoder.encode("1234"));
        System.out.println("admin password : " + encoder.encode("admin123"));
    }
}
