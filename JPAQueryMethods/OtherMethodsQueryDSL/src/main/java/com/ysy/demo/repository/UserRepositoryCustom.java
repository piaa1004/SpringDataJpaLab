package com.ysy.demo.repository;

import com.ysy.demo.entity.User;
import java.util.List;

public interface UserRepositoryCustom {
    List<User> customQueryMethod();
}