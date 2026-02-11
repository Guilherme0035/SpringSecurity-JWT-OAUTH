
package tech.gui.SpringSecurity.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import tech.gui.SpringSecurity.entities.Role;
import tech.gui.SpringSecurity.entities.User;
import tech.gui.SpringSecurity.repository.RoleRepository;
import tech.gui.SpringSecurity.repository.UserRepository;

import java.util.Set;

@Component
public class DataSeeder implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public DataSeeder(RoleRepository roleRepository, UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        Role admin = roleRepository.findByName(Role.Values.ADMIN.name())
                .orElseGet(() -> roleRepository.save(new Role(Role.Values.ADMIN.name())));

        Role basic = roleRepository.findByName(Role.Values.BASIC.name())
                .orElseGet(() -> roleRepository.save(new Role(Role.Values.BASIC.name())));

        userRepository.findByUsername("Davi").ifPresentOrElse(
                u -> {},
                () -> {
                    User user = new User();
                    user.setUsername("Davi");
                    user.setPassword(passwordEncoder.encode("123"));
                    user.setRoles(Set.of(admin));
                    userRepository.save(user);
                }
        );
    }
}
