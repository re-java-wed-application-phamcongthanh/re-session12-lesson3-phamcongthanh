package org.example.hospital.config;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class HospitalInfoComponent {

    @Value("${hospital.name}")
    private String hospitalName;

    @Value("${hospital.hotline}")
    private String hotline;

    @Value("${hospital.db.ip}")
    private String databaseIp;

    @PostConstruct
    public void displayHospitalInfo() {

        System.out.println("===== HOSPITAL INFORMATION =====");
        System.out.println("Hospital Name: " + hospitalName);
        System.out.println("Hotline: " + hotline);
        System.out.println("Database IP: " + databaseIp);
    }
}