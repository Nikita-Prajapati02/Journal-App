package net.nikitaPrajapati.journalApp.controller;

import net.nikitaPrajapati.journalApp.Service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.core.userdetails.User;
import net.nikitaPrajapati.journalApp.entity.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private UserService userService;

    @GetMapping("/all-users")
    public ResponseEntity<?> getAllUsers(){
        List<User> all= userService.getAll();
        if(all != null && !all.isEmpty()){
            return new ResponseEntity<>(all, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/create-user")
    public ResponseEntity<User> createUser(@RequestBody User user){
        userService.saveAdmin(user);
        return new ResponseEntity<>(user, HttpStatus.CREATED);

    }

    // User ko update karne ke liye (username se dhundh ke)
    @PutMapping("/update-user/{userName}")
    public ResponseEntity<?> updateUser(@PathVariable String userName, @RequestBody User updatedUser) {
        User existing = userService.findByUserName(userName);
        if (existing == null) {
            return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
        }
        existing.setUserName(updatedUser.getUserName());
        existing.setPassword(updatedUser.getPassword()); // ye auto hash ho jayega service me agar chaho
        existing.setRoles(updatedUser.getRoles());
        userService.saveUser(existing);
        return new ResponseEntity<>(existing, HttpStatus.OK);
    }

    //  User ko delete karne ke liye (id se)
    @DeleteMapping("/delete-user/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable ObjectId id) {
        Optional<User> user = userService.findById(id);
        if (user.isPresent()) {
            userService.deleteById(id);
            return new ResponseEntity<>("User deleted successfully", HttpStatus.OK);
        }
        return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
    }
}
