package com.Geetha.digitalLibrary.enums;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

@JsonDeserialize
@JsonSerialize

public enum SubscriptionType {
    NOT_SUBSCRIBED("Not Subscribed",0,0),//0
    PLUS("Plus",2,7),//1
    PRO("Pro",5,15),//2
    PREMIUM("Premium",10,30);//3
    private final String name;
    private final int bookLimit;
    private final int expiryDays;

    SubscriptionType(String name,int bookLimit, int expiryDays)
    {
        this.name = name;
        this.bookLimit = bookLimit;
        this.expiryDays = expiryDays;
    }

    public int getExpiryDays(){
        return expiryDays;
    }
    public String getName(){
        return name;
    }
    public int getBookLimit(){
        return bookLimit;
    }
}
