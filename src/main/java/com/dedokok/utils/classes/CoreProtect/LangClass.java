package com.dedokok.utils.classes.CoreProtect;

import com.dedokok.DedTools;
import com.dedokok.utils.misc.ISerializable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class LangClass implements ISerializable<LangClass> {
    public String lang_name;
    public ArrayList<LangRowClass> rows = new ArrayList<>();
    public PluginType plugin;
    public boolean isExpanded;
    public boolean isDefault;
    public boolean isChosed;
    public int id;

    public LangClass() {}
    public LangClass(PluginType plugin,String lang_name) {
        this.plugin = plugin;
        this.lang_name = lang_name;
    }
    public LangClass(PluginType plugin, String lang_name, ArrayList<LangRowClass> rows) {
        this.plugin = plugin;
        this.lang_name = lang_name;
        this.rows = rows;
    }
    public LangClass(LangClass lang){
        this.plugin = lang.plugin;
        this.lang_name = lang.lang_name;
        this.rows = new ArrayList<>(lang.rows);
        this.isExpanded = lang.isExpanded;
    }

    public LangClass(Tag tag) {
        fromTag((CompoundTag) tag);
    }

    public void save() {
        File folder = getFile();
    }

    public void delete() {
        try {
            FileUtils.deleteDirectory(getFile());
        } catch (IOException e) {
            DedTools.LOG.warn(e.getMessage());
        }
    }
    public File getFile() {
        return new File(CoreAuxLangs.FOLDER, lang_name);
    }

    @Override
    public CompoundTag toTag() {
        //CompoundTag tag = new CompoundTag();

        //tag.put("settings", settings.toTag());


        CompoundTag mTag = new CompoundTag();
        mTag.putString("name", lang_name);
        mTag.putBoolean("expanded", isExpanded);
        mTag.putBoolean("default", isDefault);
        mTag.putBoolean("chosed", isChosed);
        mTag.putString("plugin", plugin.name());
        mTag.putInt("id", id);
        ListTag list_rows = new ListTag();
        for(LangRowClass lang_row : rows){
            CompoundTag tagRow = new CompoundTag();
            tagRow.putString("row_name", lang_row.type.name());
            tagRow.putString("row_value", lang_row.value);
            list_rows.add(tagRow);
        }
        mTag.put("rows", list_rows);
        return mTag;
    }
    //public String getValue(MessagesTypes)


    static int index = 0;
    @Override
    public LangClass fromTag(CompoundTag tag) {
        if (tag.contains("name") && tag.contains("rows")) {
            //CompoundTag tagI = (CompoundTag) tagII;
            //LangClass lang = new LangClass();

            lang_name=tag.getStringOr("name","null");
            isExpanded = tag.getBooleanOr("expanded",false);
            isDefault = tag.getBooleanOr("default",false);
            isChosed = tag.getBooleanOr("chosed",false);
            plugin = PluginType.valueOf(tag.getStringOr("plugin","null"));
            id = tag.getIntOr("id", -1);
            //LinkedHashMap<String,String> lang_rows =  new LinkedHashMap<>();
            ListTag list_rows =  tag.getListOrEmpty("rows");
            for (Tag tagR : list_rows) {
                CompoundTag tagRow = (CompoundTag) tagR;
                String row_name = tagRow.getStringOr("row_name","null");
                String row_value = tagRow.getStringOr("row_value","null");
                //MessagesTypes.valueOf(row_name);
                rows.add(new LangRowClass(MessagesTypes.valueOf(row_name),row_value));
            }

            //lang.rows = lang_rows;
        }
        //id=new Integer(index);
        index++;
        return this;
    }

    public void editRow(MessagesTypes type, String newValue){
        for(LangRowClass lang_row : rows){
            if(lang_row.type.equals(type)){
                lang_row.value = newValue;
            }
        }
    }
    @Override
    public String toString() {
        return lang_name;
    }


}
