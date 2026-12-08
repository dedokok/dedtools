package com.dedokok.utils.classes.CoreProtect;

import net.minecraft.network.chat.Component;

import java.util.ArrayList;

public class HistoryRecordClass {
    public int id;
    public String command;
    public int rowsAmount;
    public ArrayList<RowFromRecordClass> rows;
    public HistoryRecordClass(int id,String command, ArrayList<RowFromRecordClass> rows,  int rowsAmount) {
        this.id = id;
        this.command = command;
        this.rows = rows;
        this.rowsAmount = rowsAmount;
    }
    public HistoryRecordClass(){}
}
