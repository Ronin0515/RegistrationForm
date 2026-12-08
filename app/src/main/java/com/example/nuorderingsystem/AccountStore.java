package com.example.nuorderingsystem;

import android.content.Context;
import android.content.SharedPreferences;

import java.security.MessageDigest;

public class AccountStore {

    private static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences("account", Context.MODE_PRIVATE);
    }

    private static String hash(String s) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] d = md.digest(s.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : d) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            return s;
        }
    }

    public static void save(Context c, String name, String email, String contact, String password) {
        prefs(c).edit()
                .putString("name", name)
                .putString("email", email.toLowerCase())
                .putString("contact", contact)
                .putString("pass", hash(password))
                .apply();
    }

    public static boolean exists(Context c) {
        return prefs(c).contains("email");
    }

    public static boolean checkLogin(Context c, String email, String password) {
        SharedPreferences p = prefs(c);
        return email.toLowerCase().equals(p.getString("email", ""))
                && hash(password).equals(p.getString("pass", ""));
    }

    public static boolean verifyIdentity(Context c, String email, String contact) {
        SharedPreferences p = prefs(c);
        return exists(c)
                && email.toLowerCase().equals(p.getString("email", ""))
                && contact.equals(p.getString("contact", ""));
    }

    public static void resetPassword(Context c, String newPassword) {
        prefs(c).edit().putString("pass", hash(newPassword)).apply();
    }

    public static String getName(Context c) {
        return prefs(c).getString("name", "student");
    }
}