package np.com.bimalpandey.journalApp.controller;

import np.com.bimalpandey.journalApp.entity.JournalEntry;
import np.com.bimalpandey.journalApp.entity.User;
import np.com.bimalpandey.journalApp.service.JournalEntryService;
import np.com.bimalpandey.journalApp.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;
@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    @Autowired
    private JournalEntryService journalEntryService;

    @Autowired
    private UserService userService;

    @GetMapping("/user")
    public List<JournalEntry> getAllByUser() {
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        String username=authentication.getName();
        User user =userService.findByUserName(username);
        return user.getJournalEntries();
    }

    @PostMapping
    public boolean createEntry(@RequestBody JournalEntry entry){
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        String username=authentication.getName();
        try {
            entry.setDate(LocalDateTime.now());
            journalEntryService.saveEntry(entry, username);
            return true;
        } catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }



    @GetMapping("{id}")
    public ResponseEntity<JournalEntry> getById(@PathVariable ObjectId id){
        try{
            Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
            String username=authentication.getName();

            Optional<JournalEntry> entry= journalEntryService.getEntryById(id);
            if(entry.isPresent()){
                return ResponseEntity.ok(entry.get());
            }else{
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

        } catch (Exception e) {
            e.printStackTrace();
            return  new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("{id}")
    public JournalEntry updateEntry(@PathVariable ObjectId id, @RequestBody JournalEntry entry){
        entry.setDate(LocalDateTime.now());
        return journalEntryService.updateEntry(id, entry);
    }

    @DeleteMapping("/del/{id}/{username}")
    public String deleteEntry(@PathVariable ObjectId id,@PathVariable String username){
        boolean deleted = journalEntryService.deleteEntry(id,username);
        return deleted ? "Deleted successfully" : "Entry not found";
    }
}
