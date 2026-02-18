package np.com.bimalpandey.journalApp.repository;

import np.com.bimalpandey.journalApp.entity.JournalEntry;
import np.com.bimalpandey.journalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends MongoRepository<User, ObjectId> {
    User findByUsername(String username);

    User deleteByUsername(String username);
}
