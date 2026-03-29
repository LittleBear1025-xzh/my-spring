
package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.annotation.AdminOnly;

@Service
public class UserService {
    @AdminOnly
    public void deleteUser(Long id) {
        System.out.println("执行业务：删除用户 " + id);
    }

    public void queryUser(Long id) {
        System.out.println("执行业务：查询用户 " + id);
    }

}
