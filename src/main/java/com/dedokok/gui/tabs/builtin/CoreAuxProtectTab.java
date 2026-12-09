package com.dedokok.gui.tabs.builtin;

import com.dedokok.events.meteor.SaveSettingsEvent;
import com.dedokok.gui.GuiTheme;
import com.dedokok.gui.GuiThemes;
import com.dedokok.gui.screens.CoreAuxProtectScreen;
import com.dedokok.gui.tabs.Tab;
import com.dedokok.gui.tabs.TabScreen;
import com.dedokok.gui.tabs.WindowTabScreen;
import com.dedokok.gui.widgets.WLabel;
import com.dedokok.gui.widgets.containers.WContainer;
import com.dedokok.gui.widgets.containers.WVerticalList;
import com.dedokok.gui.widgets.containers.WWindow;
import com.dedokok.gui.widgets.input.WDropdown;
import com.dedokok.gui.widgets.input.WTextBox;
import com.dedokok.systems.modules.Feature.CirclePlayer.CirclePlayerBlockFactory;
import com.dedokok.systems.modules.Feature.CirclePlayer.CirclePlayerClass;
import com.dedokok.systems.modules.Feature.CirclePlayerCommand;
import com.dedokok.systems.modules.Module;
import com.dedokok.utils.classes.CoreProtect.LangClass;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.Tag;

import java.util.*;

public class CoreAuxProtectTab extends Tab {
    public CoreAuxProtectTab() {
        super("CoreAuxProtect");
    }
    @Override
    public TabScreen createScreen(GuiTheme theme) {
        return new CoreAuxProtectScreen(theme,this);
    }

    public static String chosedCPLang = null;

    @Override
    public boolean isScreen(Screen screen) {
        return screen instanceof CoreAuxProtectScreen;
    }

    public class CoreAuxProtectScreen extends WindowTabScreen {


        public CoreAuxProtectScreen(GuiTheme theme, Tab tab) {
            super(theme, tab);
            theme.settings.onActivated();
        }

        private WContainer settingsContainer;

        LinkedHashMap<String,String> testSettings = new  LinkedHashMap<>();
        ArrayList<LangClass>langs = new ArrayList<>();



        @Override
        public void initWidgets() {
            //WTable table = add(theme.table()).pad(3).top().widget();

            langs.add(new LangClass("lang1"));
            langs.add(new LangClass("lang2"));
            LangClass lang3 = new LangClass("lang3");
            langs.add(lang3);
            langs.add(new LangClass("lang4"));
            langs.add(new LangClass("lang5"));


            //WHorizontalList opts = add(theme.horizontalList()).expandX().widget();
            settingsContainer = add(theme.verticalList()).expandX().widget();
            //settingsContainer.add(theme.horizontalSeparator()).expandX();
            settingsContainer.add(theme.label("CoreProtect Settings")).expandX();
            WDropdown<String>dropdown = settingsContainer.add(theme.dropdownString(lang3,langs)).expandX().widget();


        }





        public CompoundTag toTag() {
            CompoundTag tag = new CompoundTag();

            ListTag list_langs = new ListTag();

            for (LangClass lang : langs) {
                CompoundTag mTag = new CompoundTag();
                mTag.putString("name", lang.lang_name);
                ListTag list_rows = new ListTag();
                for(String lang_row : lang.rows.keySet()){
                    CompoundTag tagRow = new CompoundTag();
                    tagRow.putString("row_name", lang_row);
                    tagRow.putString("row_value", lang.rows.get(lang_row));
                    list_rows.add(tagRow);
                }
                mTag.put("rows", list_rows);



                list_langs.add(mTag);
            }
            tag.put("langs", list_langs);
            return tag;
        }

        public static ArrayList<LangClass> readCommandsFromTag(CompoundTag tag) {
            ArrayList<LangClass> langs = new ArrayList<>();
            ListTag list_langs = tag.getListOrEmpty("langs");

            for (Tag tagII : list_langs) {
                CompoundTag tagI = (CompoundTag) tagII;
                LangClass lang = new LangClass();

                lang.lang_name=tagI.getStringOr("name","null");
                LinkedHashMap<String,String>lang_rows =  new LinkedHashMap<>();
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
        public TabScreen fromTag(CompoundTag tag) {

            langs.clear();
            langs = readCommandsFromTag(tag);

            return this;
        }

//        @EventHandler
//        public void saveSettingsEvent(SaveSettingsEvent event) {
//            CompoundTag tag = toTag();
//            nbt.put(f.getName(), NbtIo.read(f.toPath()));
//        }
    }




}
