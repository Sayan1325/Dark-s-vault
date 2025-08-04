package in.co.darkrider.journalApp.Service;

import in.co.darkrider.journalApp.Entity.JournalEntry;

import in.co.darkrider.journalApp.Entity.User;
import in.co.darkrider.journalApp.Repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
public class JournalEntryService {
    @Autowired
    private JournalEntryRepository JournalEntryRepository;

    @Autowired
    private UserService UserService;

    @Transactional
    public JournalEntry saveEntry(JournalEntry JournalEntry, String username) {
        try {
            JournalEntry.setDate(LocalDateTime.now());
            User user = UserService.FindByName(username);

            JournalEntry saved = JournalEntryRepository.save(JournalEntry);
            user.getJournalEntries().add(saved);
            UserService.saveEntry(user);
            return saved;
        } catch (Exception e) {
            System.out.println(e);
            throw new RuntimeException("exception occured while saving. ", e);


        }

    }

    public JournalEntry UpdateEntry(JournalEntry JournalEntry) {

        JournalEntry.setDate(LocalDateTime.now());

        return JournalEntryRepository.save(JournalEntry);


    }

    public List<JournalEntry> getAll() {
        return JournalEntryRepository.findAll();
    }

    public Optional<JournalEntry> Find(ObjectId ID) {
        return JournalEntryRepository.findById(ID);
    }

    @Transactional
    public boolean Delete(ObjectId ID, String username) {
        boolean check=false;
        try {
            User user = UserService.FindByName(username);
            check = user.getJournalEntries().removeIf(x -> x.getId().equals(ID));
            if (check) {
                UserService.saveEntry(user);
                JournalEntryRepository.deleteById(ID);
            }
        } catch (RuntimeException e) {
            System.out.println("An error occurred while deleting the input:" + e);

            throw new RuntimeException("An error occurred while deleting the input", e);
        }
 return check;
    }
}