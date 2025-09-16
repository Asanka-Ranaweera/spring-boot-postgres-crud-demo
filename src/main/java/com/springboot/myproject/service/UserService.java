package com.springboot.myproject.service;

import com.springboot.myproject.dto.UserDTO;
import com.springboot.myproject.entity.User;
import com.springboot.myproject.repo.UserRepo;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class UserService {
    @Autowired                             // for injection (repo)
    private UserRepo userRepo;
    @Autowired
    private ModelMapper modelMapper;

    public UserDTO saveUser(UserDTO userDTO){                          // UserDTO is return type
        userRepo.save(modelMapper.map(userDTO, User.class));
        return userDTO;
    }
    public List<UserDTO> getAllUsers(){
        List<User>userList=userRepo.findAll();
        return modelMapper.map(userList,new TypeToken<List<UserDTO>>(){}.getType());
    }
    public UserDTO updateUser(UserDTO userDTO){
        userRepo.save(modelMapper.map(userDTO, User.class));
        return userDTO;
    }
    public boolean deleteUser(UserDTO userDTO){
        userRepo.delete(modelMapper.map(userDTO, User.class));
        return true;
    }

    // user id  -> user details
    // select * from user where id = 2
    public UserDTO getUserByUserID(int userId){
    User user = userRepo.getUserByUserID(userId);
    return modelMapper.map(user,UserDTO.class);
    }

    //user id , address, -> user details
    // select * from user where id = 2 and address = "kandy"
    public UserDTO getUserByUserIdAndAddress(int userId, String address){
        User user = userRepo.getUserByUserIdAndAddress(userId,address);
        return modelMapper.map(user,UserDTO.class);
    }

}
