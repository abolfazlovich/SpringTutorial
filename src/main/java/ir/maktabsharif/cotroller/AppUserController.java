package ir.maktabsharif.cotroller;

import ir.maktabsharif.model.AppUser;
import ir.maktabsharif.service.appuser.AppUserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class AppUserController {

    private final AppUserService userService;

    public AppUserController(AppUserService userService) {
        this.userService = userService;
    }
    @PostMapping()
    public ResponseEntity<AppUser> saveUser(@RequestBody AppUser appUser) {
        AppUser appUser1 = userService.save(appUser);
        return ResponseEntity.ok().body(appUser1);
    }
    @GetMapping("/{id}")
    public AppUser getUser(@PathVariable Long id) {
        return userService.getUserById(id);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/roles")
    public ResponseEntity<String> rolesAllowed(){
        return ResponseEntity.ok().body(userService.generateReport());
    }
}

