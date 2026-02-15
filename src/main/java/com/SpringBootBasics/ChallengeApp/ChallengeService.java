package com.SpringBootBasics.ChallengeApp;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;
@Service

public class ChallengeService {
    private List<Challenge> challenges=new ArrayList<>();
    private Long nextId=1L;
    public ChallengeService(){

    }
    public List<Challenge> getAllChallenges(){
        return challenges;
    }
    public boolean addChallenges( Challenge challenge){
       if(challenge!=null){
           challenge.setId(nextId++);
           challenges.add(challenge);

        return true;
       }
       else {
           return false;
       }
    }

    public Challenge getChallenge(String month) {

        for (Challenge challenge:challenges) {
            if (challenge.getMonth().trim().equalsIgnoreCase(month)) return challenge;
        }
        return null;
    }

    public boolean updateChallenge(Long id, Challenge updatedChallenge) {
        for(Challenge challenge:challenges){
            if(challenge.getId().equals(id)){
                challenge.setDescription(updatedChallenge.getDescription());
                challenge.setMonth(updatedChallenge.getMonth());
                return true;
            }
        }
        return false;
    }

    public boolean deleteChallenge(Long id) {
        return challenges.removeIf(challenge -> challenge.getId().equals(id));
//        for (Challenge challenge:challenges){
//            if(challenge.getId().equals(id)){
//                challenges.remove(challenge);
//                return true;
//            }
//        }
//        return false;
    }
}
