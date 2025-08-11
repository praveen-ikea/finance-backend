package com.praveen.finance.controller;

import com.praveen.finance.model.AllDetails;
import com.praveen.finance.model.User;
import com.praveen.finance.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class UserQueryResolver {

    // This class can be used to define user-related GraphQL queries
    // For example, you can add methods to fetch user details, create users, etc.
    // Currently, it is empty and can be implemented as needed.

    private final UserService userService;

    @Autowired
    public UserQueryResolver(UserService userService) {
        this.userService = userService;
    }

    @QueryMapping
    public User userById(@Argument Integer id) {
        return userService.getUserById(id);
    }

    @QueryMapping
    public List<User> users() {
        return userService.getAllUsers();
    }

    @QueryMapping
    public Map<Integer, String> allUserNames() {
        return userService.getAllUsers().stream()
//                .map(user -> Map.of(user.getId(), user.getName()))
                .collect(Collectors.toMap(User::getId, User::getName));
    }

    @MutationMapping
    public User createUser(@Argument String name, @Argument Long phone, @Argument String address, @Argument String reference, @Argument String status) {
        return userService.createUser(name, phone, address, reference, status);
    }

    @QueryMapping
    public AllDetails fetchPaymentsAndInterestByUserId(@Argument Integer userId) {
        return userService.fetchPaymentsAndInterestByUserId(userId);
    }



//    @MutationMapping
//    public User modifyUser(@Argument Integer id, @Argument String name, @Argument Float phone, @Argument String address, @Argument String reference) {
//        return userService.modifyUser(id, name, phone, address, reference);
//    }
//
//    @MutationMapping
//    public Boolean deleteUser(@Argument Integer id) {
//        return userService.deleteUser(id);
//    }

}
