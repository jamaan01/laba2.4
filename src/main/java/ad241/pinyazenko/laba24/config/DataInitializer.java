package ad241.pinyazenko.laba24.config;
import ad241.pinyazenko.laba24.model.*;
import ad241.pinyazenko.laba24.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.Set;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner init(UserRepository userRepository, RoleRepository roleRepository,
                           TaxRateRepository taxRateRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (roleRepository.count() == 0) {
                Role admin = new Role(); admin.setName("ROLE_ADMIN");
                Role accountant = new Role(); accountant.setName("ROLE_ACCOUNTANT");
                roleRepository.save(admin); roleRepository.save(accountant);

                User userAdmin = new User();
                userAdmin.setUsername("admin");
                userAdmin.setPassword(passwordEncoder.encode("admin"));
                userAdmin.setRoles(Set.of(admin));
                userRepository.save(userAdmin);

                User userAcc = new User();
                userAcc.setUsername("acc");
                userAcc.setPassword(passwordEncoder.encode("acc"));
                userAcc.setRoles(Set.of(accountant));
                userRepository.save(userAcc);

                TaxRate taxRate = new TaxRate();
                taxRate.setRate(0.20); // 20% податок
                taxRate.setDescription("Basic Tax");
                taxRateRepository.save(taxRate);
            }
        };
    }
}