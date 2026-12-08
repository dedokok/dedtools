package com.dedokok.utils.classes.CoreProtect;

import com.dedokok.events.AuxProtect.AuxProtectEvent;
import com.dedokok.events.CoreProtect.CoreProtectEvent;
import net.minecraft.network.chat.Component;

public class RowFromRecordClass {
    public MessagesTypes type;
    public Integer history_id;
    public String message;
    public String username;
    public Long time;
    public String block;
    public String item;
    public String entity;
    public String newUsername;
    public String text;
    public String clicked;
    public Integer amount;
    public Integer x;
    public Integer y;
    public Integer z;
    public String world;
    public Integer pageNow;
    public Integer pageMax;
    public RowFromRecordClass(MessagesTypes type, Component message, String username, Long time, String block, String item,
                              String entity, String newUsername, String text, String clicked, Integer amount,
                              Integer x, Integer y, Integer z, Integer pageNow, Integer pageMax, String world){
        this.type = type;
        this.message = message.getString();
        this.username = username;
        this.time = time;
        this.block = block;
        this.item = item;
        this.entity = entity;
        this.newUsername = newUsername;
        this.text = text;
        this.clicked = clicked;
        this.amount = amount;
        this.x = x;
        this.y = y;
        this.z = z;
        this.pageNow = pageNow;
        this.pageMax = pageMax;
        this.world = world;
    }

    public RowFromRecordClass(CoreProtectEvent.Row event){
        this.type = event.type;
        String str = event.message.getString().replaceAll("^.+ назад . ","");
        this.message = str;
        this.username = event.username;
        this.time = event.time;
        this.block = event.block;
        this.item = event.item;
        this.entity = event.entity;
        this.newUsername = event.newUsername;
        this.text = event.text;
        this.clicked = event.clicked;
        this.amount = event.amount;
    }
    public RowFromRecordClass(AuxProtectEvent.Row event){
        this.type = event.type;
        String str = event.message.getString().replaceAll("^.+ назад . ","");
        this.message = str;
        this.username = event.username;
        this.time = event.time;
        this.item = event.item;
        this.text = event.text;
        this.amount = event.amount;
    }
    public RowFromRecordClass(){}
}
