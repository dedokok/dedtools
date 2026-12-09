/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.dedokok.systems.profiles;

import com.dedokok.DedTools;
import com.dedokok.events.game.GameJoinedEvent;
import com.dedokok.gui.tabs.builtin.CoreAuxProtectTab;
import com.dedokok.systems.System;
import com.dedokok.systems.Systems;
import com.dedokok.systems.hud.Hud;
import com.dedokok.systems.modules.Modules;
import com.dedokok.utils.Utils;
import com.dedokok.utils.classes.CoreProtect.LangClass;
import com.dedokok.utils.files.StreamUtils;
import com.dedokok.utils.misc.NbtUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.ReportedException;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.Tag;
import org.apache.commons.io.FilenameUtils;
import org.jspecify.annotations.NonNull;

import java.io.File;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

public class CoreAuxLangs extends System<CoreAuxLangs> implements Iterable<LangClass> {
    public static final File FOLDER = new File(DedTools.FOLDER, "coreauxlangs");

    private List<Profile> profiles = new ArrayList<>();

    public CoreAuxLangs() {
        super("coreauxlangs");
    }

    public static CoreAuxLangs get() {
        return Systems.get(CoreAuxLangs.class);
    }

    public void add(Profile profile) {
        if (!profiles.contains(profile)) profiles.add(profile);
        profile.save();
        save();
    }

    public void remove(Profile profile) {
        if (profiles.remove(profile)) profile.delete();
        save();
    }

    public Profile get(String name) {
        for (Profile profile : this) {
            if (profile.name.get().equalsIgnoreCase(name)) {
                return profile;
            }
        }

        return null;
    }

    public List<Profile> getAll() {
        return profiles;
    }

    @Override
    public File getFile() {
        return new File(FOLDER, "coreauxlangs.nbt");
    }

    @EventHandler
    private void onGameJoined(GameJoinedEvent event) {
        if(CoreAuxProtectTab.chosedCPLang ==null) return;
        for(LangClass lang : this){
            loadLang()
        }

        for (Profile profile : this) {
            if (profile.loadOnJoin.get().contains(Utils.getWorldName())) {
                profile.load();
            }
        }
    }

    public boolean isEmpty() {
        return profiles.isEmpty();
    }

    @Override
    public @NonNull Iterator<LangClass> iterator() {
        return profiles.iterator();
    }

    @Override
    public CompoundTag toTag() {
        CompoundTag tag = new CompoundTag();
        tag.put("coreauxlangs", NbtUtils.listToTag(profiles));
        return tag;
    }

    public void loadLang() {




        File file = getFile();
        if (file == null) return;

        try {
            if (folder != null) file = new File(folder, file.getName());

            if (file.exists()) {
                try {
                    fromTag(NbtIo.read(file.toPath()));
                } catch (ReportedException e) {
                    String backupName = FilenameUtils.removeExtension(file.getName()) + "-" + ZonedDateTime.now().format(DATE_TIME_FORMATTER) + ".backup.nbt";
                    File backup = new File(file.getParentFile(), backupName);

                    try {
                        Files.move(file.toPath(), backup.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                    } catch (AtomicMoveNotSupportedException _) {
                        StreamUtils.copy(file, backup);
                    }

                    DedTools.LOG.error("Error loading {}. Possibly corrupted?", this.name, e);
                    DedTools.LOG.info("Saved settings backup to '{}'.", backup);
                }
            }
        } catch (IOException e) {
            DedTools.LOG.error("Error loading {}. Possibly corrupted?", this.name, e);
        }



        ArrayList<LangClass> langs = new ArrayList<>();
        ListTag list_langs = tag.getListOrEmpty("langs");

        for (Tag tagII : list_langs) {
            CompoundTag tagI = (CompoundTag) tagII;
            LangClass lang = new LangClass();

            lang.lang_name=tagI.getStringOr("name","null");
            LinkedHashMap<String,String> lang_rows =  new LinkedHashMap<>();
            ListTag list_rows =  tagI.getListOrEmpty("rows");
            for (Tag tagR : list_rows) {
                CompoundTag tagRow = (CompoundTag) tagR;
                String row_name = tagRow.getStringOr("row_name","null");
                String row_value = tagRow.getStringOr("row_value","null");
                lang_rows.put(row_name,row_value);
            }

            lang.rows = lang_rows;



            langs.add(lang);

        }

        return langs;
    }



    @Override
    public CoreAuxLangs fromTag(CompoundTag tag) {
        profiles = NbtUtils.listFromTag(tag.getListOrEmpty("coreauxlangs"), Profile::new);

        for (File file : FOLDER.listFiles()) {
            if (file.isDirectory() && get(file.getName()) == null) {
                Profile p = new Profile();
                p.name.set(file.getName());

                LangClass lang = new LangClass();
                lang.lang_name = file.getName();

                add(p);
            }
        }

        return this;
    }
}
