package online.sasazan.journalApp.controller;

import online.sasazan.journalApp.entity.User;
import online.sasazan.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping
    private ResponseEntity<?> getAllUsers(){
        List<User> allUsers = userService.getAll();
        if(allUsers!= null){
            return new ResponseEntity<>(
                    allUsers,
            HttpStatus.OK
                    );
        }
        return new ResponseEntity<>(
                HttpStatus.NOT_FOUND
        );
    }
    @PostMapping
    private ResponseEntity<?> createUser(@RequestBody User user){
        try {
            User userNameInDb = userService.findByUserName(user.getUserName());
            if (!userNameInDb.getUserName().isEmpty() && userNameInDb.getUserName().equals(user.getUserName())){
                return new ResponseEntity<>(
                        "user name already exists!",
                        HttpStatus.BAD_REQUEST
                );
            }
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

    @PutMapping("/{userName}")
    private ResponseEntity<?> updateUser(@RequestBody User user, @PathVariable String userName){
        try{
            User userInDb = userService.findByUserName(userName);
            if(userInDb!= null){
                if(!userInDb.getUserName().equals(user.getUserName())) {
                    userInDb.setUserName(user.getUserName());
                }
                if (!userInDb.getPassword().equals(user.getPassword())){
                    userInDb.setPassword(user.getPassword());
                }
                userService.saveEntry(userInDb);
                return new ResponseEntity<>(
                        "user updated successfully",
                        HttpStatus.OK
                );
            }
            else{
                return new ResponseEntity<>(
                        "user not found!",
                        HttpStatus.NOT_FOUND
                );
            }
        }
        catch (Exception e){
            return new ResponseEntity<>(
                    HttpStatus.BAD_REQUEST
            );
        }
    }




}
