package com.todo;

public class TestConnection {
    public static void main(String[] args) throws Exception {
        DBConnection.getConnection().close();
        System.out.println("Connected to MySQL!");
    }
}