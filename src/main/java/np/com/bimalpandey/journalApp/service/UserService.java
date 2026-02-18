package np.com.bimalpandey.journalApp.service;

import np.com.bimalpandey.journalApp.entity.User;
import np.com.bimalpandey.journalApp.repository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(ObjectId id) {
        try {
            return userRepository.findById(id);
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }


    public User saveUser(User user) {
        return userRepository.save(user);
    }

    // Save new user with encoded password and default role
    public User saveNewUser(User user) {
        if (userRepository.findByUsername(user.getUsername()) != null) {
            throw new IllegalStateException("Username already exists!");
        }

        User newUser = User.builder()
                .username(user.getUsername())
                .password(passwordEncoder.encode(user.getPassword()))
                .roles(user.getRoles() != null ? user.getRoles() : List.of("USER"))
                .journalEntries(List.of())
                .build();

        return userRepository.save(newUser);
    }

    public User findByUserName(String username) {
        return userRepository.findByUsername(username);
    }

    public User deleteByUserName(String username) {
        return userRepository.deleteByUsername(username);
    }
}
