package np.com.bimalpandey.journalApp.controller;

import np.com.bimalpandey.journalApp.entity.User;
import np.com.bimalpandey.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class PublicController {


    @Autowired
    private UserService userService;


    @GetMapping("/health")
public String getHealth(){
return "ok";
}

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user){
        return  ResponseEntity.ok(userService.saveUser(user));
    }
    @PostMapping("/create")
    public ResponseEntity<User> createNewUser(@RequestBody User user){
        return  ResponseEntity.ok(userService.saveNewUser(user));
    }

}
