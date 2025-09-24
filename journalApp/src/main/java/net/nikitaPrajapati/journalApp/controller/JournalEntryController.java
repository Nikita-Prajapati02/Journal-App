/*package net.nikitaPrajapati.journalApp.Controller;

import net.nikitaPrajapati.journalApp.entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    private Map<Long, JournalEntry> journalEntries = new HashMap<>();
    @GetMapping
    public List<JournalEntry> getAll(){   //localhost:8080/journal GET

        return new ArrayList<>(journalEntries.values());
    }
    @PostMapping
    public boolean creatEntry(@RequestBody JournalEntry myEntry){  //localhost:8080/journal POST
         journalEntries.put(myEntry.getId(),myEntry);
         return true;
    }
    @GetMapping("/id/{myId}")
    public JournalEntry getJournalEntryById(@PathVariable long myId){
        return journalEntries.get(myId);
    }
    @DeleteMapping("/id/{myId}")
    public JournalEntry deleteJournalEntryById(@PathVariable long myId){
        return journalEntries.remove(myId);
    }
    @PutMapping("/id/{Id}")
    public JournalEntry putJournalEntryById(@PathVariable long Id,@RequestBody JournalEntry myEntry){
        return journalEntries.put(Id,myEntry);
    }

}*/
