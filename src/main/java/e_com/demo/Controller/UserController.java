package e_com.demo.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import e_com.demo.Entity.User;
import e_com.demo.Service.UserService;

@RestController
@RequestMapping("/ecom/user")
@CrossOrigin(origins = "*")  // Allow all origins temporarily
public class UserController {

    @Autowired
    private UserService ser;

    @PostMapping("/register")
    public User saveUser(@RequestBody User u) {
        return ser.saveUser(u);
    }

    @PostMapping("/login")
    public User login(@RequestBody Map<String, String> credentials) {
        String email = credentials.get("email");
        String password = credentials.get("password");
        User user = ser.findByEmail(email);
        if (user != null && ser.checkPassword(password, user.getPassword())) {
            return user;
        }
        throw new RuntimeException("Invalid email or password");
    }

    @GetMapping("/getAll")
    public List<User> getAllUsers(){
        return ser.getUser();
    }

    @PatchMapping("/{userId}/points")
    public ResponseEntity<?> updateUserPoints(
            @PathVariable Long userId,
            @RequestBody Map<String, Integer> request) {

        Integer points = request.get("points");
        if (points == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "Points value is required"));
        }

        User user = ser.updateUserPoints(userId, points);
        if (user == null) {
            return ResponseEntity.status(404).body(Map.of("error", "User not found"));
        }

        return ResponseEntity.ok(user);
    }
}
