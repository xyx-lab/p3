package org.example.p3.controller;

import org.example.p3.common.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    // 登录接口（公开）
    @PostMapping("/login")
    public Result<String> login(@RequestParam String username, @RequestParam String password) {
        String data = "用户[" + username + "]登录成功，生成Token：xxx-xxx-xxx";
        return Result.success(data);
    }

    // 新增用户（公开）
    @PostMapping
    public Result<String> createUser() {
        String data = "新增用户操作成功，用户信息已入库";
        return Result.success(data);
    }

    // 查询用户（公开）
    @GetMapping("/{id}")
    public Result<String> getUser(@PathVariable("id") Long id) {
        String data = "查询成功，正在返回ID为" + id + "的用户信息";
        return Result.success(data);
    }

    // 删除用户（敏感，需鉴权）
    @DeleteMapping("/{id}")
    public Result<String> deleteUser(@PathVariable("id") Long id) {
        String data = "删除成功，ID为" + id + "的用户信息已移除";
        return Result.success(data);
    }

    // 修改用户（敏感，需鉴权）
    @PutMapping("/{id}")
    public Result<String> updateUser(@PathVariable("id") Long id) {
        String data = "修改成功，ID为" + id + "的用户信息已更新";
        return Result.success(data);
    }
}