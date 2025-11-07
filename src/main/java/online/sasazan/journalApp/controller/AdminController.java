package online.sasazan.journalApp.controller;

import online.sasazan.journalApp.entity.User;
import online.sasazan.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;
    @Autowired
    private PasswordEncoder passwordEncoder;


    @GetMapping("/all-users")
    public ResponseEntity<?> getAllUsers(){
        List<User> allUsers = userService.getAll();
        if(allUsers != null){
            return new ResponseEntity<>(
                    allUsers,
                    HttpStatus.OK
            );
        }
        else{
            return new ResponseEntity<>(
            HttpStatus.NOT_FOUND
            );
        }
    }
    @PostMapping("/create-admin-user")
    public ResponseEntity<?> createAdmin(@RequestBody User user){
        User userInDb = userService.findByUserName(user.getUserName());
        if ( userInDb != null && !userInDb.getUserName().isEmpty() && userInDb.getUserName().equals(user.getUserName())){
            return new ResponseEntity<>(
                    "user name already exists!",
                    HttpStatus.BAD_REQUEST
            );
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userService.saveAdmin(user);
        return new ResponseEntity<>(
                "New admin has been added",
                HttpStatus.CREATED
        );
    }
}
