package com.itheima;

import com.itheima.ui.Login;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            new Login(input).start();
        } catch (NoSuchElementException endOfInput) {
            // 终端关闭输入（例如 Ctrl+Z）时正常退出。
            System.out.println("输入已结束。");
        }
    }
}
