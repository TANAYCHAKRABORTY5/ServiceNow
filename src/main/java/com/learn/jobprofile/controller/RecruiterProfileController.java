package com.learn.jobprofile.controller;


import com.learn.jobprofile.entity.RecruiterProfile;
import com.learn.jobprofile.entity.Users;
import com.learn.jobprofile.repository.UsersRepository;
import com.learn.jobprofile.services.RecruiterProfileService;
import com.learn.jobprofile.util.FileUploadUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.util.Objects;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
@RequestMapping("/recruiter-profile")
public class RecruiterProfileController {

    private final UsersRepository usersRepository;
    private final RecruiterProfileService recruiterProfileService;

//    @GetMapping("/")
//    public String recruiterProfile(Model model){
//        Authentication authentication =  SecurityContextHolder.getContext().getAuthentication();
//        if(!(authentication instanceof AnonymousAuthenticationToken)){
//            String currentUsername = authentication.getName();
//            Users users = usersRepository.findByEmail(currentUsername).orElseThrow(() -> new UsernameNotFoundException("User cannot be found : "));
//            Optional<RecruiterProfile> recruiterProfile = recruiterProfileService.getOne(users.getUserId());
//            if(!recruiterProfile.isEmpty()){
//                model.addAttribute("profile",recruiterProfile.get());
//            }
//        }
//        return "recruiter_profile";
//    }

    @GetMapping("/")
    public String recruiterProfile(Model model){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        RecruiterProfile profile = new RecruiterProfile();

        if(!(authentication instanceof AnonymousAuthenticationToken)){
            String currentUsername = authentication.getName();

            Users users = usersRepository.findByEmail(currentUsername)
                    .orElseThrow(() -> new UsernameNotFoundException("User cannot be found"));

            profile = recruiterProfileService
                    .getOne(users.getUserId())
                    .orElse(new RecruiterProfile());
        }

        model.addAttribute("profile", profile);
        return "recruiter_profile";
    }


//    @PostMapping("/addNew")
//    public String addNew(RecruiterProfile recruiterProfile, @RequestParam("image") MultipartFile multipartFile,Model model){
//        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//        if(!(authentication instanceof  AnonymousAuthenticationToken)){
//            String currentUsername = authentication.getName();
//            Users users = usersRepository.findByEmail(currentUsername).orElseThrow(() -> new UsernameNotFoundException("User could not be found"));
//            recruiterProfile.setUserId(users);
//            recruiterProfile.setUserAccountId(users.getUserId());
//        }
//        model.addAttribute("profile",recruiterProfile);
//        String filename = "";
//        if(!multipartFile.getOriginalFilename().equals("")){
//            filename = StringUtils.cleanPath(Objects.requireNonNull(multipartFile.getOriginalFilename()));
//            recruiterProfile.setProfilePhoto(filename);
//        }
//        RecruiterProfile savedUser = recruiterProfileService.addNew(recruiterProfile);
//
//        String uploadDir = "photo/recruiter/"+savedUser.getUserAccountId();
//
//        try{
//            FileUploadUtil.saveFile(uploadDir,filename,multipartFile);
//        }catch (Exception e){
//            e.printStackTrace();
//        }
//        return "redirect:/dashboard";
//    }


    @PostMapping("/addNew")
    public String addNew(
            RecruiterProfile formProfile,
            @RequestParam("image") MultipartFile multipartFile
    ) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        Users users = usersRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        // ✅ ALWAYS load existing profile (or create new)
        RecruiterProfile profile = recruiterProfileService
                .getOne(users.getUserId())
                .orElse(new RecruiterProfile());

        // ✅ THIS LINE IS MANDATORY for @MapsId
        profile.setUserId(users);

        // ✅ Copy fields from form object
        profile.setFirstName(formProfile.getFirstName());
        profile.setLastName(formProfile.getLastName());
        profile.setCity(formProfile.getCity());
        profile.setState(formProfile.getState());
        profile.setCountry(formProfile.getCountry());
        profile.setCompany(formProfile.getCompany());

        if (!multipartFile.isEmpty()) {
            String filename = StringUtils.cleanPath(
                    Objects.requireNonNull(multipartFile.getOriginalFilename())
            );
            profile.setProfilePhoto(filename);
        }

        recruiterProfileService.addNew(profile);

        return "redirect:/dashboard/";
    }


}
