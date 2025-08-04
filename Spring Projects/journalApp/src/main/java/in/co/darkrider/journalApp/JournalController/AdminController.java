package in.co.darkrider.journalApp.JournalController;

import in.co.darkrider.journalApp.Entity.User;
import in.co.darkrider.journalApp.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private UserService UserService;

    @GetMapping("all-users")
    public ResponseEntity<?> GetAllUser() {
        List<User> all= UserService.getAll();

        return (all!= null && !all.isEmpty()? new ResponseEntity<>(all, HttpStatus.OK): new ResponseEntity<>(all, HttpStatus.OK));
    }

    @PostMapping("create-admin")
    public ResponseEntity<?> CreateAdmin(@RequestBody User user) {

        return UserService.saveAdmin(user)!= null? new ResponseEntity<>(user, HttpStatus.OK): new ResponseEntity<>(user, HttpStatus.OK);
    }
}
