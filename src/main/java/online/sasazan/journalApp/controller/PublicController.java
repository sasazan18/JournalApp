package online.sasazan.journalApp.controller;

import online.sasazan.journalApp.entity.User;
import online.sasazan.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class PublicController {
    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/health-check")
    public String healthCheck(){
        return "Ok";
    }

    @PostMapping("/create-user")
    private ResponseEntity<?> createUser(@RequestBody User user){
        try {
            User userInDb = userService.findByUserName(user.getUserName());
            if ( userInDb != null && !userInDb.getUserName().isEmpty() && userInDb.getUserName().equals(user.getUserName())){
                return new ResponseEntity<>(
                        "user name already exists!",
                        HttpStatus.BAD_REQUEST
                );
            }
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            userService.saveEntry(user);
            return new ResponseEntity<>(
                    user,
                    HttpStatus.CREATED
            );
        } catch (Exception e) {
            return new ResponseEntity<>(
                    HttpStatus.BAD_REQUEST
            );
        }

    }
}
