package online.sasazan.journalApp.controller;

import online.sasazan.journalApp.entity.User;
import online.sasazan.journalApp.repository.UserRepository;
import online.sasazan.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private UserRepository userRepository;

    @PutMapping
    private ResponseEntity<?> updateUser(@RequestBody User user){
        try{
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userName = authentication.getName();
            User userInDb = userService.findByUserName(userName);
            if(!userInDb.getUserName().equals(user.getUserName())) {
                    userInDb.setUserName(user.getUserName());
            }
            // update password only when it is given
            if (user.getPassword() != null && !user.getPassword().isBlank()) {
                userInDb.setPassword(passwordEncoder.encode(user.getPassword()));
                // user.setPassword(passwordEncoder.encode(user.getPassword()));
            }

            userService.saveEntry(userInDb);

            return new ResponseEntity<>(
                    "user updated successfully",
                    HttpStatus.OK
            );

        }
        catch (Exception e){
            return new ResponseEntity<>(
                    HttpStatus.BAD_REQUEST
            );
        }
    }


    @DeleteMapping
    public ResponseEntity<?> deleteUserById(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        userRepository.deleteByUserName(authentication.getName());
        return new ResponseEntity<>(
                "User deleted Successfully",
                HttpStatus.OK
        );
    }


}
