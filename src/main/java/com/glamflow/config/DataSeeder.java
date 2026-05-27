package com.glamflow.config;

import com.glamflow.model.*;
import com.glamflow.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.util.logging.Logger;

@Component
public class DataSeeder implements CommandLineRunner {
    private static final Logger log = Logger.getLogger(DataSeeder.class.getName());
    private final UserRepository userRepo;
    private final CustomerRepository custRepo;
    private final ServiceRepository svcRepo;
    private final InventoryRepository invRepo;
    private final PasswordEncoder encoder;

    public DataSeeder(UserRepository userRepo, CustomerRepository custRepo, ServiceRepository svcRepo, InventoryRepository invRepo, PasswordEncoder encoder) {
        this.userRepo = userRepo; this.custRepo = custRepo; this.svcRepo = svcRepo; this.invRepo = invRepo; this.encoder = encoder;
    }

    @Override
    public void run(String... args) throws Exception {
        userRepo.findByEmail("admin@glamflow.com").ifPresent(admin -> {
            admin.setName("Ishan Parmar");
            userRepo.save(admin);
            log.info("Updated admin name to Ishan Parmar");
        });

        if (userRepo.count() > 0) { log.info("Database already seeded."); return; }
        log.info("Seeding database...");

        userRepo.save(User.builder().name("Ishan Parmar").email("admin@glamflow.com").passwordHash(encoder.encode("admin123")).role(User.Role.OWNER).phone("9800000005").specialty("Management").active(true).build());
        userRepo.save(User.builder().name("Neha Gupta").email("neha@glamflow.com").passwordHash(encoder.encode("staff123")).role(User.Role.STYLIST).phone("9800000001").specialty("Hair Specialist").active(true).build());
        userRepo.save(User.builder().name("Simran Kaur").email("simran@glamflow.com").passwordHash(encoder.encode("staff123")).role(User.Role.STYLIST).phone("9800000002").specialty("Color Expert").active(true).build());
        userRepo.save(User.builder().name("Divya Mehta").email("divya@glamflow.com").passwordHash(encoder.encode("staff123")).role(User.Role.STYLIST).phone("9800000003").specialty("Skin & Beauty").active(true).build());
        userRepo.save(User.builder().name("Aarti Singh").email("aarti@glamflow.com").passwordHash(encoder.encode("staff123")).role(User.Role.STYLIST).phone("9800000004").specialty("Nail Artist").active(true).build());

        custRepo.save(Customer.builder().name("Priya Sharma").email("priya@email.com").phone("9876543210").loyaltyPoints(120).tier("GOLD").notes("Prefers organic").build());
        custRepo.save(Customer.builder().name("Ananya Reddy").email("ananya@email.com").phone("9876543211").loyaltyPoints(80).tier("SILVER").notes("Allergic to ammonia").build());
        custRepo.save(Customer.builder().name("Kavya Nair").email("kavya@email.com").phone("9876543212").loyaltyPoints(200).tier("GOLD").build());
        custRepo.save(Customer.builder().name("Meera Joshi").email("meera@email.com").phone("9876543213").loyaltyPoints(45).tier("BRONZE").build());
        custRepo.save(Customer.builder().name("Sonal Verma").email("sonal@email.com").phone("9876543214").loyaltyPoints(310).tier("PLATINUM").notes("VIP").build());

        svcRepo.save(SalonService.builder().category("Hair").name("Haircut & Style").durationMinutes(45).price(500).active(true).build());
        svcRepo.save(SalonService.builder().category("Hair").name("Hair Color").durationMinutes(120).price(2500).active(true).build());
        svcRepo.save(SalonService.builder().category("Hair").name("Highlights").durationMinutes(90).price(3500).active(true).build());
        svcRepo.save(SalonService.builder().category("Hair").name("Brazilian Keratin").durationMinutes(90).price(4500).active(true).build());
        svcRepo.save(SalonService.builder().category("Hair").name("Blowdry & Set").durationMinutes(30).price(400).active(true).build());
        svcRepo.save(SalonService.builder().category("Skin").name("Facial & Cleanup").durationMinutes(60).price(1200).active(true).build());
        svcRepo.save(SalonService.builder().category("Skin").name("Gold Facial").durationMinutes(75).price(2000).active(true).build());
        svcRepo.save(SalonService.builder().category("Nails").name("Manicure").durationMinutes(45).price(600).active(true).build());
        svcRepo.save(SalonService.builder().category("Nails").name("Pedicure").durationMinutes(45).price(700).active(true).build());
        svcRepo.save(SalonService.builder().category("Nails").name("Manicure + Pedicure").durationMinutes(75).price(1100).active(true).build());
        svcRepo.save(SalonService.builder().category("Makeup").name("Bridal Makeup").durationMinutes(120).price(8000).active(true).build());
        svcRepo.save(SalonService.builder().category("Makeup").name("Party Makeup").durationMinutes(60).price(3000).active(true).build());

        invRepo.save(InventoryItem.builder().name("Keratin Serum 500ml").sku("KS-500").category("Hair Care").quantity(2).reorderLevel(10).costPrice(800).sellPrice(1200).expiryDate(LocalDate.of(2027,3,15)).build());
        invRepo.save(InventoryItem.builder().name("Bleach Powder 500g").sku("BP-500").category("Hair Color").quantity(1).reorderLevel(5).costPrice(350).sellPrice(550).expiryDate(LocalDate.of(2027,6,20)).build());
        invRepo.save(InventoryItem.builder().name("Vol. 30 Developer 1L").sku("VD-30").category("Hair Color").quantity(3).reorderLevel(8).costPrice(400).sellPrice(650).build());
        invRepo.save(InventoryItem.builder().name("Argan Oil Shampoo 1L").sku("AOS-1L").category("Hair Care").quantity(15).reorderLevel(5).costPrice(600).sellPrice(950).build());
        invRepo.save(InventoryItem.builder().name("Hair Spa Cream 500g").sku("HSC-500").category("Hair Care").quantity(8).reorderLevel(4).costPrice(500).sellPrice(800).build());
        invRepo.save(InventoryItem.builder().name("Gold Facial Kit").sku("GFK-01").category("Skin Care").quantity(6).reorderLevel(3).costPrice(1200).sellPrice(2000).build());

        log.info("✅ Database seeded! Login: admin@glamflow.com / admin123");
    }
}
