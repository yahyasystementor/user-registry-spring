package systementor.userregistryspring.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import systementor.userregistryspring.model.AppUser;
import systementor.userregistryspring.repository.AppUserRepository;
@Service
public class RegisterService {
    private final AppUserRepository repository;

    // DONT CREATE A NEW OBJECT HERE
    private final BCryptPasswordEncoder encoder =  new BCryptPasswordEncoder();

    // AFTER BCRYPT WORKS ADD TO CONSTRUCTOR
    public RegisterService(AppUserRepository repository) {
        this.repository = repository;

    }

    public boolean registerUser(String username, String password) {
        String hashedPassword = encoder.encode(password);


        if (username == null || username.isBlank()) {
            return false;
        }
        if (hashedPassword == null || password.isBlank()) {
            return false;
        }
        AppUser user = new AppUser();
        user.setUsername(username);


        user.setPassword(hashedPassword);
        user.setRole("USER");
        repository.save(user);
        return true;
    }

}
