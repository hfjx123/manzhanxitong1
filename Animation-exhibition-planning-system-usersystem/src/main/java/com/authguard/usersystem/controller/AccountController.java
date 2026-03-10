package com.authguard.usersystem.controller;

import com.authguard.usersystem.entity.Account;
import com.authguard.usersystem.entity.AccountRole;
import com.authguard.usersystem.service.AccountService;
import com.authguard.usersystem.util.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@RequestBody Map<String, Object> registerRequest) {
        try {
            String accountName = (String) registerRequest.get("accountName");
            String accountPassword = (String) registerRequest.get("accountPassword");
            Long roleId = registerRequest.get("roleId") != null ? Long.valueOf(registerRequest.get("roleId").toString()) : null;

            Account account = new Account();
            account.setAccountName(accountName);
            account.setAccountPassword(accountPassword);
            account.setStatus("0"); // 默认状态为0

            accountService.register(account, roleId);

            Map<String, String> response = new HashMap<>();
            response.put("message", "注册成功");
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, String> response = new HashMap<>();
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Account account) {
        try {
            Account loggedInAccount = accountService.login(account.getAccountName(), account.getAccountPassword());
            if (!"0".equals(loggedInAccount.getStatus())) {
                throw new RuntimeException("账号已被停用");
            }
            String token = JwtUtils.generateToken(loggedInAccount.getAccountName());

            Map<String, Object> response = new HashMap<>();
            response.put("status", "success");
            response.put("message", "登录成功");
            response.put("token", token);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, Object> response = new HashMap<>();
            response.put("status", "error");
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    @GetMapping("/info")
    public ResponseEntity<Map<String, Object>> getUserInfo(@RequestHeader("Authorization") String token) {
        try {
            String jwtToken = token.startsWith("Bearer ") ? token.substring(7) : token;
            String accountName = JwtUtils.parseToken(jwtToken);
            Account account = accountService.getUserByAccount(accountName);
            if (!"0".equals(account.getStatus())) {
                throw new RuntimeException("账号已被停用");
            }

            // 获取用户角色
            List<AccountRole> roles = accountService.getRolesByAccountId(account.getAccountId());

            Map<String, Object> response = new HashMap<>();
            response.put("status", "success");
            response.put("data", account);
            response.put("roles", roles); // 添加角色信息
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, Object> response = new HashMap<>();
            response.put("status", "error");
            response.put("message", "用户信息获取失败：" + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PutMapping("/updatePassword")
    public ResponseEntity<Map<String, String>> updatePassword(@RequestBody Map<String, String> requestBody) {
        try {
            String accountName = requestBody.get("accountName");
            String oldPassword = requestBody.get("oldPassword");
            String newPassword = requestBody.get("newPassword");

            boolean isUpdated = accountService.updatePassword(accountName, oldPassword, newPassword);

            Map<String, String> response = new HashMap<>();
            if (isUpdated) {
                response.put("message", "密码更新成功");
                return ResponseEntity.ok(response);
            } else {
                response.put("message", "旧密码不正确，更新失败");
                return ResponseEntity.badRequest().body(response);
            }
        } catch (RuntimeException e) {
            Map<String, String> response = new HashMap<>();
            response.put("message", "密码更新失败：" + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}