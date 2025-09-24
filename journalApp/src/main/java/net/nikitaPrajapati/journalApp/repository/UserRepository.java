package net.nikitaPrajapati.journalApp.repository;

import net.nikitaPrajapati.journalApp.entity.JournalEntry;
import net.nikitaPrajapati.journalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository  extends MongoRepository<User, ObjectId> {
    User findByUserName(String username);

    void deleteByUserName(String username);
}
