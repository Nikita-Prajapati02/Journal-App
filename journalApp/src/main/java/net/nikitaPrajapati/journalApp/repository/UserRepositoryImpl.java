package net.nikitaPrajapati.journalApp.repository;

import net.nikitaPrajapati.journalApp.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
//import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.core.query.Query;


import java.util.List;

import static org.springframework.data.mongodb.core.query.Query.query;

public class UserRepositoryImpl {

    @Autowired
    private MongoTemplate mongoTemplate;

    public List<User> getUserForSA(){
        Query query = new Query();
      //  query.addCriteria(Criteria.where("userName").is("nikita"));
        query.addCriteria(Criteria.where("email").is(true));
        query.addCriteria(Criteria.where("email").ne(null).ne(""));
        query.addCriteria(Criteria.where("sentimentAnalysis").is(true));
      /*  Criteria criteria = new Criteria();
        query.addCriteria(criteria.orOperator(
              Criteria.where("email").is(true),
               Criteria.where("sentimentAnalysis").is(true))
                );*/
        List<User> users = mongoTemplate.find(query,User.class);
        return users;
    }


}
