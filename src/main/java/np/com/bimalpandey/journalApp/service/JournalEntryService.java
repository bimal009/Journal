package np.com.bimalpandey.journalApp.service;

import np.com.bimalpandey.journalApp.entity.JournalEntry;
import np.com.bimalpandey.journalApp.entity.User;
import np.com.bimalpandey.journalApp.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;
    @Autowired
    private UserService userService;


    @Transactional
    public void saveEntry(JournalEntry entry, String username){
        User user=userService.findByUserName(username);

        JournalEntry entre= journalEntryRepository.save(entry);

        user.getJournalEntries().add(entre);
        userService.saveUser(user);
    }

    public List<JournalEntry> getAllEntries(){
        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntry> getEntryById(ObjectId id){
        return journalEntryRepository.findById(id);
    }

    public JournalEntry updateEntry(ObjectId id, JournalEntry updatedEntry){
        return journalEntryRepository.findById(id)
                .map(entry -> {
                    entry.setTitle(updatedEntry.getTitle());
                    entry.setContent(updatedEntry.getContent());
                    return journalEntryRepository.save(entry);
                }).orElse(null);
    }

    public boolean deleteEntry(ObjectId id, String username){
        User owner = userService.findByUserName(username);

        if(owner == null){
            return false;
        }

        boolean removed = owner.getJournalEntries()
                .removeIf(x -> x.getId().equals(id));

        if(removed){
            userService.saveUser(owner);
            journalEntryRepository.deleteById(id);
            return true;
        }

        return false;
    }

}
