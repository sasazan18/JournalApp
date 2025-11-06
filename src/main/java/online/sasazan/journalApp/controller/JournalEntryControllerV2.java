package online.sasazan.journalApp.controller;

import online.sasazan.journalApp.entity.JournalEntry;
import online.sasazan.journalApp.service.JournalEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/journal-api")
public class JournalEntryControllerV2 {

    @Autowired
    private JournalEntryService journalEntryService;

    // get all entries
    @GetMapping
    public ResponseEntity<?> getAll(){
        List<JournalEntry> all = journalEntryService.getAll();
        if(all!= null && !all.isEmpty()){
            return new ResponseEntity<>(
                    all, HttpStatus.OK
            );
        }
        return new ResponseEntity<>(
                HttpStatus.NOT_FOUND
        );
    }
    // create entry
    @PostMapping
    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry myEntry){
        try {
            myEntry.setDate(LocalDateTime.now());
            journalEntryService.saveEntry(myEntry);
            return new ResponseEntity<>(
                    myEntry, HttpStatus.CREATED
            );
        }
        catch (Exception e){
            return new ResponseEntity<>(
                    HttpStatus.BAD_REQUEST
            );

        }
    }
    // find by id
    @GetMapping("/id/{myId}")
    public ResponseEntity<?> getJournalEntryById(@PathVariable ObjectId myId){
        Optional<JournalEntry> journalEntry = journalEntryService.findById(myId);
        if(journalEntry.isPresent()){
            return new ResponseEntity<>(
                journalEntry.get(), HttpStatus.OK
            );
        }
        return new ResponseEntity<>(
                HttpStatus.NOT_FOUND
        );
    }

    // delete by id
    @DeleteMapping("/id/{myId}")
    public ResponseEntity<?> deleteEntryById(@PathVariable ObjectId myId){
        journalEntryService.deleteById(myId);
        return new ResponseEntity<>(
                HttpStatus.NO_CONTENT
        );
    }

    // update by id
    @PutMapping("/id/{myId}")
    public ResponseEntity<?> updateJournalById(@PathVariable ObjectId myId, @RequestBody JournalEntry newEntry){
        Optional<JournalEntry> oldEntry = journalEntryService.findById(myId);
        if (oldEntry.isPresent()){
            oldEntry.get().setTitle(newEntry.getTitle()!=null && !newEntry.getTitle().isEmpty()? newEntry.getTitle() : oldEntry.get().getTitle());
            oldEntry.get().setContent(newEntry.getContent()!=null && !newEntry.getContent().isEmpty()? newEntry.getContent() : oldEntry.get().getContent());
            journalEntryService.saveEntry(oldEntry.get());
            return new ResponseEntity<>(
                    oldEntry, HttpStatus.OK
            );
        }
        return new ResponseEntity<>(
                HttpStatus.NOT_FOUND
        );

    }
}
