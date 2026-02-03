package com.learn.jobprofile.services;

import com.learn.jobprofile.entity.RecruiterProfile;
import com.learn.jobprofile.entity.Users;
import com.learn.jobprofile.repository.RecruiterProfileRepository;
import com.learn.jobprofile.repository.UsersRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class RecruiterProfileService {
    private final RecruiterProfileRepository recruiterProfileRepository;
    private final UsersRepository usersRepository;

    public Optional<RecruiterProfile> getOne(Integer id){
        return recruiterProfileRepository.findById(id);
    }

    public RecruiterProfile addNew(RecruiterProfile recruiterProfile) {
        return recruiterProfileRepository.save(recruiterProfile);
    }

    public RecruiterProfile getCurrentRecruiterProfile() {
        Authentication authentication=  SecurityContextHolder.getContext().getAuthentication();
        if(!(authentication instanceof AnonymousAuthenticationToken)){
            String currentUsername = authentication.getName();
            Users users=  usersRepository.findByEmail(currentUsername).orElseThrow(() -> new UsernameNotFoundException("User ot found "));
            Optional<RecruiterProfile> recruiterProfile =getOne(users.getUserId());
            return recruiterProfile.orElse(null);
        }else return null;
    }
}
