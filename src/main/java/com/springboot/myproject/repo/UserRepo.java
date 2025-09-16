package com.springboot.myproject.repo;

import com.springboot.myproject.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface UserRepo extends JpaRepository <User,Integer> {

    @Query(value = "SELECT * FROM users WHERE id =?1",nativeQuery = true) // 1 kiyala dala tyenne pahala method eke palaweni argument eka
    User getUserByUserID(int userId);

    @Query(value = "SELECT * FROM users  WHERE id =?1 AND address =?2", nativeQuery = true)
    User getUserByUserIdAndAddress(int userId,String address);

    //update query ekak gahanawa nm @modifing eka danna one @Query wenuwata
}
