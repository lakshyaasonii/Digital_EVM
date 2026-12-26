package com.example.digital_evm.Controller;

import com.example.digital_evm.DTO.LoginRequest;
import com.example.digital_evm.DTO.VoterRequest;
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
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Auth")
@Tag(name = "Unauthenticated APIs", description = "API for Login and signup")
public class AuthController {

    @Autowired
    private VoterService voterService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserDetailsServiceImpl userDetailsService;

    @Autowired
    private JwtUtil jwtUtil;


    @PostMapping("/signup") //PUBLIC API
    public ResponseEntity<?> signUp(@Valid @RequestBody VoterRequest request){
        voterService.createVoter(request);
        return new ResponseEntity<>("VOTER SUCESSFULLY REGISTERED", HttpStatus.CREATED);
    }

    @PostMapping("/login") //PUBLIC API
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest voter){
        String adhrString = voter.getAdharNumber();
        String password = voter.getPassword();
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(adhrString,password));

        UserDetails userDetails = userDetailsService.loadUserByUsername(adhrString);

        String token = jwtUtil.generateToken(userDetails); //JWT Token generator
        return new ResponseEntity<>(token,HttpStatus.OK);
    }
}
