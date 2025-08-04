package in.co.darkrider.journalApp.JournalController;

import in.co.darkrider.journalApp.Entity.JournalEntry;
import in.co.darkrider.journalApp.Entity.User;
import in.co.darkrider.journalApp.Service.JournalEntryService;

import in.co.darkrider.journalApp.Service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
//import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEntryControllerV2 {

    @Autowired
    private JournalEntryService JournalEntryService;
    @Autowired
    private UserService UserService;

    @GetMapping("/{username}")
    public ResponseEntity<?> getAllEntryByUser(@PathVariable String username) {
        String usercheck = SecurityContextHolder.getContext().getAuthentication().getName();
        if(usercheck.equals(username)) {

            User user = UserService.FindByName(username);
            List<JournalEntry> entry = user.getJournalEntries();
            return (!entry.isEmpty() ? new ResponseEntity<>(entry, HttpStatus.OK) :
                    new ResponseEntity<>("No details present", HttpStatus.NOT_FOUND));
        }
        return new ResponseEntity<>("Wrong Input", HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<?> createEntry(@RequestBody JournalEntry entry) {
        try {

            String username = SecurityContextHolder.getContext().getAuthentication().getName();
            JournalEntry savedEntry = JournalEntryService.saveEntry(entry, username);
            return new ResponseEntity<>(savedEntry, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error", HttpStatus.BAD_REQUEST);
        }

    }

    @GetMapping("/id/{ID}")
    public ResponseEntity<?> getJournalEntryByID(@PathVariable ObjectId ID) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = UserService.FindByName(username);
        List<JournalEntry> collect = user.getJournalEntries().stream().filter(x -> x.getId().equals(ID)).collect(Collectors.toList());
        if (!collect.isEmpty()) {
            Optional<JournalEntry> entry = JournalEntryService.Find(ID);
            return new ResponseEntity<>(entry.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Please input valid ID", HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/id/{ID}")
    public ResponseEntity<?> deleteJournalEntryByID(@PathVariable ObjectId ID) {
        try {
            String username = SecurityContextHolder.getContext().getAuthentication().getName();
            User user = UserService.FindByName(username);
           boolean check= JournalEntryService.Delete(ID, username);
            return (check)? new ResponseEntity<>("Deleted", HttpStatus.OK): new ResponseEntity<>("No Content", HttpStatus.BAD_REQUEST);
        } catch (RuntimeException e) {
            return new ResponseEntity<>("No Content", HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/id/{ID}")
    public ResponseEntity<?> UpdateByID(@PathVariable ObjectId ID, @RequestBody JournalEntry newentry) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = UserService.FindByName(username);
        List<JournalEntry> collect=user.getJournalEntries().stream().filter(x-> x.getId().equals(ID)).collect(Collectors.toList());
        if(collect!= null) {
            JournalEntry old = JournalEntryService.Find(ID).orElse(null);
            if (old != null) {
                old.setContent((newentry.getContent() != null && !newentry.equals("")) ? newentry.getContent() : old.getContent());
                old.setTitle(newentry.getTitle() != null && !newentry.equals("") ? newentry.getTitle() : old.getTitle());

                return new ResponseEntity<>(JournalEntryService.UpdateEntry(old), HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);

    }
}
