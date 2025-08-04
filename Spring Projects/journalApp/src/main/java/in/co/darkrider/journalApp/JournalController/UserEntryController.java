package in.co.darkrider.journalApp.JournalController;

import in.co.darkrider.journalApp.Entity.JournalEntry;
import in.co.darkrider.journalApp.Entity.User;
import in.co.darkrider.journalApp.Service.JournalEntryService;
import in.co.darkrider.journalApp.Service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
//import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserEntryController {


    @Autowired
    private UserService UserService;






    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody User User ){
        Authentication Authentication= SecurityContextHolder.getContext().getAuthentication();
        String username= Authentication.getName();
     User userInDB= UserService.FindByName(username);
     if (userInDB!= null){
         userInDB.setPassword(User.getPassword());
         userInDB.setUserName(User.getUserName());
         UserService.saveNewEntry(userInDB);
         return new ResponseEntity<>("done" ,HttpStatus.FOUND);
     }
        return new ResponseEntity<>(null,HttpStatus.BAD_REQUEST);
    }
    @DeleteMapping
    public ResponseEntity<?> updateUser(){
        String username= SecurityContextHolder.getContext().getAuthentication().getName();

        return (UserService.DeleteByName(username) != null)?new ResponseEntity<>("done" ,HttpStatus.FOUND)
                :new ResponseEntity<>("error" ,HttpStatus.EXPECTATION_FAILED);
    }

}
