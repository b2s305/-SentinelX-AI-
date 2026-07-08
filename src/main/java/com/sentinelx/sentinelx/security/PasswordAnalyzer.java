package com.sentinelx.sentinelx.security;

public class PasswordAnalyzer {

    public static int score(String password){

        int score=0;

        if(password.length()>=8)
            score+=20;

        if(password.length()>=12)
            score+=20;

        if(password.matches(".*[A-Z].*"))
            score+=15;

        if(password.matches(".*[a-z].*"))
            score+=15;

        if(password.matches(".*[0-9].*"))
            score+=15;

        if(password.matches(".*[!@#$%^&*()].*"))
            score+=15;

        return Math.min(score,100);
    }

    public static String strength(int score){

        if(score<40)
            return "Weak";

        if(score<70)
            return "Medium";

        if(score<90)
            return "Strong";

        return "Very Strong";
    }

}