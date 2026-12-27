package com.example.digital_evm.Controller;

import com.example.digital_evm.DTO.GeminiRequest;
import com.example.digital_evm.Entity.Voter;
import com.example.digital_evm.Service.GeminiService;
import com.example.digital_evm.Service.UserDetailsServiceImpl;
import com.example.digital_evm.Service.VoterService;
import com.example.digital_evm.Utils.JwtUtil;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/voter")
@Tag(name = "Authenticated APIs for voters" , description = "All business logic APIs")
public class VoterController {
    @Autowired
    private VoterService voterService;

    //Main api for vote cast to any specific Party
    @PostMapping("/cast-vote/{partyName}") //AUTHENTICATED API
    public ResponseEntity<?> castVote(@PathVariable String partyName){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String adharNumber = authentication.getName();
        voterService.castVote(adharNumber,partyName);
        return new ResponseEntity<>("VOTE CASTED SUCCESFULLY TO THE PARTY: " + partyName,HttpStatus.OK);
    }


    //for user to fetch their data(vote details) from cloud database
    @GetMapping("/get-vote-details") //AUTHENTICATED API
    public ResponseEntity<?> getVoterByAdhar(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();//currently logged in user ki details
        String adharNumber = authentication.getName();
        return new ResponseEntity<>(voterService.getVoter(adharNumber),HttpStatus.FOUND);
    }

    //for user to reset their password
    @PutMapping("/reset-password")//AUTHENTICATED API
    public ResponseEntity<?> resetPasswordofVoter(@RequestBody Voter voter){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication(); //details of authenticated user
        voterService.resetPassword(authentication.getName(),voter.getPassword());
        return new ResponseEntity<>("Password reset sucessfully",HttpStatus.CREATED);
    }
}
