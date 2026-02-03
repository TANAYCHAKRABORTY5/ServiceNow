package com.learn.jobprofile.services;


import com.learn.jobprofile.entity.UsersType;
import com.learn.jobprofile.repository.UsersRepository;
import com.learn.jobprofile.repository.UsersTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsersTypeService {

    private final UsersTypeRepository usersTypeRepository;

    public List<UsersType> getAll(){
        return usersTypeRepository.findAll();
    }
}
