package online.sasazan.journalApp.controller;

import online.sasazan.journalApp.entity.JournalEntry;
import online.sasazan.journalApp.entity.User;
import online.sasazan.journalApp.service.JournalEntryService;
import online.sasazan.journalApp.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    @Autowired
    private JournalEntryService journalEntryService;
    @Autowired
    private UserService userService;

    // get all entries
    @GetMapping
    public ResponseEntity<?> getAllJournalEntriesOfUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User user = userService.findByUserName(userName);
        List<JournalEntry> all = user.getJournalEntries();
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
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userName = authentication.getName();
            journalEntryService.saveEntry(myEntry, userName);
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
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User user = userService.findByUserName(userName);
        List<JournalEntry> collect = user.getJournalEntries().stream().filter(x -> x.getId().equals(myId)).toList();
        if(!collect.isEmpty()){
            Optional<JournalEntry> journalEntry = journalEntryService.findById(myId);
            if(journalEntry.isPresent()){
                return new ResponseEntity<>(
                        journalEntry.get(), HttpStatus.OK
                );
            }
        }

        return new ResponseEntity<>(
                HttpStatus.NOT_FOUND
        );
    }

    // delete by id
    @DeleteMapping("/id/{myId}")
    public ResponseEntity<?> deleteEntryById(@PathVariable ObjectId myId){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        boolean removed = journalEntryService.deleteById(myId, userName);
        if(removed){
            return new ResponseEntity<>(
                    HttpStatus.NO_CONTENT
            );
        }
        else{
            return new ResponseEntity<>(
                    HttpStatus.NOT_FOUND
            );
        }
    }

    // update by id
    @PutMapping("/id/{myId}")
    public ResponseEntity<?> updateJournalById(@PathVariable ObjectId myId, @RequestBody JournalEntry newEntry){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User user = userService.findByUserName(userName);
        List<JournalEntry> collect = user.getJournalEntries().stream().filter(x -> x.getId().equals(myId)).toList();
        if(!collect.isEmpty()){
            Optional<JournalEntry> oldEntry = journalEntryService.findById(myId);
            if(oldEntry.isPresent()){
                oldEntry.get().setTitle(newEntry.getTitle()!=null && !newEntry.getTitle().isEmpty()? newEntry.getTitle() : oldEntry.get().getTitle());
                oldEntry.get().setContent(newEntry.getContent()!=null && !newEntry.getContent().isEmpty()? newEntry.getContent() : oldEntry.get().getContent());
                journalEntryService.saveEntry(oldEntry.get());
                return new ResponseEntity<>(
                        oldEntry, HttpStatus.OK
                );
            }
            else{
                return new ResponseEntity<>(
                        HttpStatus.NOT_FOUND
                );
            }
        }
        return new ResponseEntity<>(
                HttpStatus.NOT_FOUND
        );

    }
}
