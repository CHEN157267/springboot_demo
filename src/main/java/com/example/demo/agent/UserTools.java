package com.example.demo.agent;

import com.example.demo.dto.UserView;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
@Component
public class UserTools {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private final UserService userService;
    public UserTools(UserService userService) {
        this.userService = userService;
    }

    //@Tool 的 description —— 是写给模型看的，不是写给人看的注释
    @Tool(description = "查询所有用户列表，返回用户名和创建时间。当用户问'有哪些用户''一共几个人''所有人的信息'时使用。不返回密码。")
    public List<UserView> getUser() {
        List<UserView> users = new ArrayList<>();
        for (User user : userService.getUser())
            users.add(toView(user));
        return users;
    }
    @Tool(description = "根据用户 ID 查询单个用户，返回 id、用户名和创建时间。当用户问‘id 为 X 的用户’‘第 X 号’时使用。查不到时返回空。")
    public UserView getUserById(@ToolParam(description = "用户id,必须是正整数")Long id) {
        if (id == null || id <= 0)
            return null;
        User user = userService.getUserById(id);
        if (user == null)
                return null;
            return toView(user);
        }
        @Tool(description = "测试方法")
        public String test() {
            return "this is a test";
        }
        private UserView toView(User user){
            return new UserView(user.getId(), user.getUsername(), user.getCreateTime() == null ? null : user.getCreateTime().format(FMT));
        }

}
