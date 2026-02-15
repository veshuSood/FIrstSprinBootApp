package com.SpringBootBasics.ChallengeApp;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/challenges")
public class ChallengeController {
   private ChallengeService challengeService;
   public ChallengeController(ChallengeService challengeService){
       this.challengeService=challengeService;
   }

    @GetMapping
    public ResponseEntity<List<Challenge>> getAllChallenges(){
        return  new ResponseEntity<>(challengeService.getAllChallenges(),HttpStatus.OK);
    }
    @GetMapping("/{month}")
    public ResponseEntity<Challenge> getChallenge(@PathVariable String month){
        Challenge challenge= challengeService.getChallenge(month);
        if(challenge!=null) return new ResponseEntity<>(challenge, HttpStatus.OK);
        else return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<String> addChallenge(@RequestBody Challenge challenge){
        boolean challengeIsAdded=challengeService.addChallenges(challenge);
       if(challengeIsAdded) return new ResponseEntity<>("Challenge added successfully",HttpStatus.OK);
       else  return new ResponseEntity<>("Challenge not added",HttpStatus.NOT_FOUND);
    }
    @PutMapping("/{id}")
    public ResponseEntity<String> updateChallenge(@PathVariable Long id,@RequestBody Challenge updatedChallenge){
       boolean isUpdatedChallenge=challengeService.updateChallenge(id,updatedChallenge);
       if(isUpdatedChallenge) return new ResponseEntity<>("Challenge is updated",HttpStatus.OK);
       else return new ResponseEntity<>("Challenge is not updated",HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteChallenge(@PathVariable Long id){
        boolean isDeletedChallenge=challengeService.deleteChallenge(id);
        if(isDeletedChallenge) return new ResponseEntity<>("Challenge is deleted",HttpStatus.OK);
        else return new ResponseEntity<>("Challenge is not deleted",HttpStatus.NOT_FOUND);
    }

}
