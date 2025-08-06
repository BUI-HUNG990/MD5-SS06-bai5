package com.example.ss6_b5.service;

import com.example.ss6_b5.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class UserService {

    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        users.add(new User("Nguyễn Văn A", 25, new Date(98, 3, 10), "a@example.com", "0909123456"));
        users.add(new User("Trần Thị B", 30, new Date(93, 4, 12), "b@example.com", "0912123456"));
        users.add(new User("Lê Văn C", 28, new Date(95, 5, 15), "c@example.com", "0922123456"));
        users.add(new User("Phạm Thị D", 32, new Date(91, 6, 18), "d@example.com", "0933123456"));
        users.add(new User("Ngô Văn E", 27, new Date(96, 7, 20), "e@example.com", "0944123456"));
        users.add(new User("Đỗ Thị F", 24, new Date(99, 8, 22), "f@example.com", "0955123456"));
        users.add(new User("Hoàng Văn G", 26, new Date(97, 9, 25), "g@example.com", "0966123456"));
        users.add(new User("Phan Thị H", 29, new Date(94, 10, 28), "h@example.com", "0977123456"));
        users.add(new User("Vũ Văn I", 31, new Date(92, 11, 30), "i@example.com", "0988123456"));
        users.add(new User("Bùi Thị J", 33, new Date(90, 0, 2), "j@example.com", "0999123456"));
        return users;
    }
}

