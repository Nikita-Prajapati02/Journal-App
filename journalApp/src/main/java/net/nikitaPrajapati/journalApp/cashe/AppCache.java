/*package net.nikitaPrajapati.journalApp.cashe;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AppCache {

    @Autowired
    private ConfigJournalAppRepository configjournalAppRepository;

    public Map<String,String> appCache;

    @PostConstruct
    public void init(){
        appCache = new HashMap<>();
        List<ConfigJournalAppRepository> all = configjournalAppRepository.findAll();
        for(ConfigJournalAppRepository configJournalAppRepository:all){
            appCache.put(configJournalAppRepository.getKey(),configJournalAppRepository.getValue());
        }
    }

}*/
