package com.itheima.ui;

import com.itheima.bean.User;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Login {
    private final ArrayList<User> users = new ArrayList<>();
    private final Random random = new Random();
    private final Scanner input;

    public Login(Scanner input) {
        this.input = input;
        users.add(new User("heima10000", "demo", "demo123"));
    }

    public void start() {
        System.out.println("┌──────────────────────────────┐");
        System.out.println("│         文字格斗游戏         │");
        System.out.println("└──────────────────────────────┘");
        System.out.println("试玩账号 demo    密码 demo123");
        System.out.println("账号只在本次运行中有效，请勿使用真实密码。");
        while (true) {
            System.out.println("\n[1] 登录    [2] 注册    [3] 退出");
            System.out.print("请选择 > ");
            switch (input.nextLine().trim()) {
                case "1" -> {
                    User user = login();
                    if (user != null) {
                        new FightingGame(input).start(user.getUsername());
                    }
                }
                case "2" -> register();
                case "3" -> {
                    System.out.println("再见！");
                    return;
                }
                default -> System.out.println("请输入 1、2 或 3。");
            }
        }
    }

    private User findUser(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }

    private String newId() {
        while (true) {
            String id = "heima" + (10000 + random.nextInt(90000));
            if (users.stream().noneMatch(user -> user.getId().equals(id))) {
                return id;
            }
        }
    }

    private void register() {
        String name;
        while (true) {
            System.out.print("用户名（3~16 位英文字母或数字，回车返回）> ");
            name = input.nextLine().trim();
            if (name.isEmpty()) return;
            if (!name.matches("[a-zA-Z0-9]{3,16}") || name.matches("[0-9]+")) {
                System.out.println("用户名应为 3~16 位字母或数字，不能是纯数字。");
            } else if (findUser(name) != null) {
                System.out.println("用户名已存在，请换一个。");
            } else {
                break;
            }
        }
        while (true) {
            System.out.print("设置密码（3~8 位，字母和数字组合，回车返回）> ");
            String password = input.nextLine();
            if (password.isEmpty()) return;
            if (!password.matches("[a-zA-Z0-9]{3,8}") || password.matches("[0-9]+")
                    || password.matches("[a-zA-Z]+")) {
                System.out.println("密码必须同时含有字母和数字，长度 3~8 位。");
                continue;
            }
            System.out.print("再次输入密码 > ");
            if (!password.equals(input.nextLine())) {
                System.out.println("两次密码不一致，请重新设置。");
                continue;
            }
            User user = new User(newId(), name, password);
            users.add(user);
            System.out.printf("注册成功！%s 的编号为 %s，请登录。%n", name, user.getId());
            return;
        }
    }

    private String newCode() {
        String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            code.append(letters.charAt(random.nextInt(letters.length())));
        }
        code.insert(random.nextInt(5), random.nextInt(10));
        return code.toString();
    }

    private User login() {
        System.out.print("用户名（回车返回）> ");
        String name = input.nextLine().trim();
        if (name.isEmpty()) return null;
        User user = findUser(name);
        if (user == null) {
            System.out.println("该用户名尚未注册。");
            return null;
        }

        while (!user.isLocked()) {
            System.out.print("密码（回车返回）> ");
            String password = input.nextLine();
            if (password.isEmpty()) return null;
            // 验证码输错只刷新验证码，不扣密码尝试次数。
            while (true) {
                String code = newCode();
                System.out.printf("验证码 [%s]（忽略大小写，回车返回）> ", code);
                String answer = input.nextLine().trim();
                if (answer.isEmpty()) return null;
                if (code.equalsIgnoreCase(answer)) break;
                System.out.println("验证码错误，请重新输入。");
            }
            if (user.checkPassword(password)) {
                System.out.println("登录成功，欢迎你，" + name + "！");
                return user;
            }
            System.out.printf("密码错误，剩余 %d 次机会。%n", user.getAttemptsLeft());
        }
        System.out.println("连续输错 3 次密码，该账号已锁定。重启游戏后重置。");
        return null;
    }
}
