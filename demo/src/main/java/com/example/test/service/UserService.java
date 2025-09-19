package com.example.test.service;

import com.example.test.entity.Role;
import com.example.test.entity.Student;
import com.example.test.entity.User;
import com.example.test.repository.RoleRepository;
import com.example.test.repository.StudentRepository;
import com.example.test.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final StudentRepository studentRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       StudentRepository studentRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.studentRepository = studentRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public User register(String username, String password, String roleName, int age) {
        if (userRepository.findByUsername(username).isPresent()) {
            throw new RuntimeException("Username already exists: " + username);
        }

        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new RuntimeException("Role not found: " + roleName));

        String encoded = passwordEncoder.encode(password);
        User user = new User(username, encoded, role);
        User saved = userRepository.save(user);

        if ("STUDENT".equalsIgnoreCase(roleName)) {
            Student s = new Student();
            s.setName(username);
            s.setAge(age);
            s.setUser(saved);       // student.user est côté propriétaire -> crée la FK user_id
            studentRepository.save(s);
        }

        return saved;
    }

    // renvoie l'entité User si ok, sinon null (tu peux lancer une exception au lieu de null)
    public User authenticate(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (passwordEncoder.matches(password, user.getPassword())) {
            return user; // succès → retourne l'utilisateur
        }

        return null; // échec → mauvais mot de passe
    }
}
