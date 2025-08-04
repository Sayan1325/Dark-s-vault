package in.co.darkrider.journalApp.Repository;

import in.co.darkrider.journalApp.Entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserEntryRepository extends MongoRepository<User, ObjectId> {
    User findByuserName(String userName);
    User deleteByuserName(String userName);
}

