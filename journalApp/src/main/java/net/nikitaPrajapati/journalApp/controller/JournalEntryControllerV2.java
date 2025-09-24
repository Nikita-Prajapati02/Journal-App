package net.nikitaPrajapati.journalApp.controller;

import net.nikitaPrajapati.journalApp.Service.JournalEntryService;
import net.nikitaPrajapati.journalApp.Service.UserService;
import net.nikitaPrajapati.journalApp.entity.JournalEntry;
import net.nikitaPrajapati.journalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/journal")
public class JournalEntryControllerV2 {

    @Autowired
    private JournalEntryService journalEntryService;

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity getAllJournalEntriesOfUser() {//localhost:8080/journal GET
        //List<JournalEntry> all = journalEntryService.getAll();
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName=authentication.getName();
        User user= userService.findByUserName(userName);
        List<JournalEntry> all = (user.getJournalEntries());
        if(all != null && !all.isEmpty()){
        return new ResponseEntity<>(all, HttpStatus.OK);
    }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
}
        @PostMapping
        public ResponseEntity<JournalEntry> creatEntry(@RequestBody JournalEntry myEntry/*@PathVariable String userName*/ ) {//localhost:8080/journal POST
            try {
                Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
                String userName=authentication.getName();
                //myEntry.setDate(LocalDateTime.now());
               //User user= userService.findByUserName(userName);
                journalEntryService.saveEntry(myEntry,userName);
                return new ResponseEntity<>(myEntry, HttpStatus.CREATED);
            } catch (Exception e) {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
        }
        @GetMapping("/id/{myId}")
        public ResponseEntity<JournalEntry> getJournalEntryById(@PathVariable ObjectId myId){
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userName=authentication.getName();
            User user =userService.findByUserName(userName);
            List<JournalEntry> collect=user.getJournalEntries().stream().filter(x -> x.getId().equals(myId)).collect(Collectors.toList());
             if(!collect.isEmpty()) {
                 // return journalEntryService.findById(myId).orElse(null);
                 Optional<JournalEntry> journalEntry = journalEntryService.findById(myId);
                 if (journalEntry.isPresent()) {
                     return new ResponseEntity<>(journalEntry.get(), HttpStatus.OK);
                 }
             }
            return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        @DeleteMapping("/id/{myId}")
        public ResponseEntity<?> deleteJournalEntryById(@PathVariable ObjectId myId ){    //<?>==wildCard pattern
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username=authentication.getName();
            boolean removed = journalEntryService.deleteById(myId, username);
            if(removed){
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }else{
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);

            }
        }
        @PutMapping("/id/{myId}")
        public ResponseEntity<?>putJournalEntryById(@PathVariable ObjectId myId, @RequestBody JournalEntry newEntry) {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userName=authentication.getName();
            User user =userService.findByUserName(userName);
            List<JournalEntry> collect=user.getJournalEntries().stream().filter(x -> x.getId().equals(myId)).collect(Collectors.toList());
            if(!collect.isEmpty()) {
                Optional<JournalEntry> journalEntry = journalEntryService.findById(myId);
                if (journalEntry.isPresent()) {
                    JournalEntry old = journalEntry.get();
                    old.setTitle(newEntry.getTitle()!= null && !newEntry.getTitle().equals("") ? newEntry.getTitle() : old.getTitle() ) ;
                    old.setContent(newEntry.getContent()!= null && !newEntry.getContent().equals("") ? newEntry.getContent() : old.getContent() );
                    journalEntryService.saveEntry(old);
                    return new ResponseEntity<>(HttpStatus.OK);
                }

            }

          return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
}




