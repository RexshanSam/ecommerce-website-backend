package e_com.demo.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import e_com.demo.Entity.User;
import e_com.demo.Repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;
    
    public User saveUser(User u) {
        // Plain text password (NOT SECURE - for testing only)
        return repo.save(u);
    }
    
    public List<User> getUser(){
        return repo.findAll();
    }
    
    public User findById(Long id) {
        Optional<User> o = repo.findById(id);
        if(o.isPresent()) {
            return o.get();
        }
        return null;
    }
    
    public User findByEmail(String email) {
        return repo.findByEmail(email);
    }
    
    public boolean checkPassword(String rawPassword, String encodedPassword) {
        // Plain text comparison (NOT SECURE - for testing only)
        return rawPassword.equals(encodedPassword);
    }

    public User updateUserPoints(Long userId, Integer points) {
        User user = findById(userId);
        if (user == null) {
            return null;
        }
        user.setPoints(points);
        return repo.save(user);
    }
}
