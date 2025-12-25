package com.example.hospitalmanagement.Security;

import com.example.hospitalmanagement.dto.LoginRequestDto;
import com.example.hospitalmanagement.dto.LoginResponseDto;
import com.example.hospitalmanagement.dto.SignUpRequestDto;
import com.example.hospitalmanagement.dto.SignupResponseDto;
import com.example.hospitalmanagement.entity.Patient;
import com.example.hospitalmanagement.entity.User;
import com.example.hospitalmanagement.entity.type.AuthProviderType;
import com.example.hospitalmanagement.entity.type.RoleType;
import com.example.hospitalmanagement.repository.Patientrepo;
import com.example.hospitalmanagement.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final Patientrepo patientrepo;


    public LoginResponseDto login(LoginRequestDto loginRequestDto) {

        Authentication authentication =authenticationManager.authenticate(
          new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword())
        );

        User user = (User) authentication.getPrincipal();

        String token = authUtil.generateAccessToken(user);
        return new LoginResponseDto(token , user.getId());
    }

    public  User signupInternal(SignUpRequestDto signupRequestDto, AuthProviderType authProviderType, String providerId){
        User user = userRepository.findByUsername(signupRequestDto.getUsername()).orElse(null);

        if(user != null) throw new IllegalArgumentException("User already exists");

         user = User.builder()
                 .username(signupRequestDto.getUsername())
                 .providerId(providerId)
                 .providerType(authProviderType)
                 .roles(signupRequestDto.getRoles()) //Role.patient
                 .build();

         if(authProviderType == AuthProviderType.EMAIL){
             user.setPassword(passwordEncoder.encode(signupRequestDto.getPassword()));
         }

        user = userRepository.save(user);

        Patient patient = Patient.builder()
                .name(signupRequestDto.getName())
                .email(signupRequestDto.getUsername())
                .user(user)
                .build();
        patientrepo.save(patient);

         return user;
    }
    //login controller
    public SignupResponseDto signup(SignUpRequestDto signupRequestDto ) {
       User user= signupInternal(signupRequestDto,AuthProviderType.EMAIL, null);

        return new SignupResponseDto(user.getId(), user.getUsername());
    }

    @Transactional
    public ResponseEntity<LoginResponseDto> handleOAuth2LoginRequest(OAuth2User oAuth2User, String registrationId) {

        AuthProviderType providerType = authUtil.getProviderTypefromRegistrationId(registrationId);
        String providerId = authUtil.determineProviderIdFromOAuth2User(oAuth2User, registrationId);

        User user = userRepository.findByProviderIdAndProviderType(providerId, providerType).orElse(null);

        String email = oAuth2User.getAttribute("email");
        String name = oAuth2User.getAttribute("name");

        User emailUser = userRepository.findByUsername(email).orElse(null);

        if(user == null && emailUser == null){
            //signup flow
            String username = authUtil.determineUsernameFromOAuth2User(oAuth2User, registrationId, providerId);

            user = signupInternal(new SignUpRequestDto(username, null, name, Set.of(RoleType.PATIENT)),providerType,providerId);

        }
        else if(user != null){
            if(email != null && !email.isBlank() && !email.equals(user.getUsername())){
                user.setUsername(email);
                userRepository.save(user);
            }
        }
        else{
            throw new BadCredentialsException("This email already registerd with provider: "+ email);
        }
        LoginResponseDto loginResponseDto = new LoginResponseDto(authUtil.generateAccessToken(user), user.getId());
        return ResponseEntity.ok(loginResponseDto);

        //fetch providertype and providerId
        //save the providertype and provider id info with user
        // if the user has an account: directly login
        // otherwise, first signup and then login
    }
}
