package ir.maktabsharif.service.appuser;

import ir.maktabsharif.model.AppUser;
import ir.maktabsharif.repository.AppUserRepository;
import jakarta.annotation.security.RolesAllowed;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AppUserService {

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AppUserService(AppUserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    public AppUser save(AppUser appUser){
        appUser.setPassword(passwordEncoder.encode(appUser.getPassword()));
        userRepository.save(appUser);
        return appUser;
    }

    @PostAuthorize("returnObject.username == authentication.name")
    public AppUser getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("User not found"));
    }

    @PreAuthorize( "hasRole('ADMIN') or " +
            "#username == authentication.name")
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    @RolesAllowed({"ADMIN", "MANAGER"})
    public String generateReport() {
        return "rolesAllowed checked";
    }
}

