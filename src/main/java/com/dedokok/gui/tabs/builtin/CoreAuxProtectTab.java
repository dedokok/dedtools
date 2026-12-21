package com.dedokok.gui.tabs.builtin;

import com.dedokok.gui.GuiTheme;
import com.dedokok.gui.renderer.GuiRenderer;
import com.dedokok.gui.tabs.Tab;
import com.dedokok.gui.tabs.TabScreen;
import com.dedokok.gui.tabs.WindowTabScreen;
import com.dedokok.gui.widgets.containers.*;
import com.dedokok.gui.widgets.input.WDropdown;
import com.dedokok.gui.widgets.input.WTextBox;
import com.dedokok.gui.widgets.pressable.WButton;
import com.dedokok.gui.widgets.pressable.WMinus;
import com.dedokok.settings.IntSetting;
import com.dedokok.settings.Setting;
import com.dedokok.settings.SettingGroup;
import com.dedokok.settings.Settings;
import com.dedokok.utils.classes.CoreProtect.CoreAuxLangs;
import com.dedokok.utils.classes.CoreProtect.*;
import net.minecraft.client.gui.screens.Screen;

public class CoreAuxProtectTab extends Tab {
    public CoreAuxProtectTab() {
        super("CoreAuxProtect");
    }
    @Override
    public TabScreen createScreen(GuiTheme theme) {
        return new CoreAuxProtectScreen(theme, this);
    }







    @Override
    public boolean isScreen(Screen screen) {
        return screen instanceof CoreAuxProtectScreen;
    }

    public static class CoreAuxProtectScreen extends WindowTabScreen {
        public final Settings settings = new Settings();
        private final SettingGroup sgGeneral = settings.getDefaultGroup();

        private final Setting<Integer> originalTextWidth = sgGeneral.add(new IntSetting.Builder()
                .name("original-text-width")
                .description("Width of original text textBox")
                .defaultValue(200)
                .sliderMin(100)
                .sliderMax(1000)
                .onChanged(value -> {
                    reload();
                })
                .build()
        );
        private final Setting<Integer> rowNameWidth = sgGeneral.add(new IntSetting.Builder()
                .name("rowName-width")
                .description("Width of rowName textBox")
                .defaultValue(200)
                .sliderMin(100)
                .sliderMax(1000)
                .onChanged(value -> {
                    reload();
                })
                .build()
        );

        private final Setting<Integer> rowValueWidth = sgGeneral.add(new IntSetting.Builder()
                .name("rowValue-width")
                .description("Width of rowValue textBox")
                .defaultValue(200)
                .sliderMin(100)
                .sliderMax(1000)
                .onChanged(value -> {
                    reload();
                })
                .build()
        );



        public CoreAuxProtectScreen(GuiTheme theme, Tab tab) {
            super(theme, tab);

            theme.settings.onActivated();
        }

        private WContainer settingsContainer;


        public LangClass choseLang(CoreAuxLangs langs, PluginType plugin){

            LangClass newLang = null;
            for(LangClass lang : langs){
                if(lang.plugin == plugin && lang.isChosed){
                    newLang=lang;
                    break;
                }
            }
            if(newLang==null){
                newLang = getFirstLand(langs,plugin);
            }

            switch(plugin){
                case PluginType.CoreProtect -> {
                    CoreAuxLangs.chosedCPLang = newLang;
                    break;
                }
                case PluginType.AuxProtect -> {
                    CoreAuxLangs.chosedAPLang = newLang;
                    break;
                }
            }
            return newLang;
        }

        LangClass getFirstLand(CoreAuxLangs langs, PluginType plugin){
            for(LangClass lang : langs){
                if(lang.plugin==plugin){
                    return lang;
                }
            }
            return null;
        }

        @Override
        public void initWidgets() {
            settingsContainer = add(theme.verticalList()).expandX().widget();
            settingsContainer.add(theme.settings(settings)).expandX();
            initCPAPWidgets(PluginType.CoreProtect);
            settingsContainer.add(theme.horizontalSeparator()).expandX();
            initCPAPWidgets(PluginType.AuxProtect);
        }

        void changeLang(PluginType plugin, LangClass newLang){
            switch(plugin){
                case PluginType.CoreProtect -> {
                    CoreAuxLangs.chosedCPLang.isChosed = false;
                    CoreAuxLangs.chosedCPLang = newLang;
                    break;
                }
                case PluginType.AuxProtect -> {
                    CoreAuxLangs.chosedAPLang.isChosed = false;
                    CoreAuxLangs.chosedAPLang = newLang;
                    break;
                }
            }
            newLang.isChosed=true;
            CoreAuxLangs.chosedLang = newLang;
        }


        public void initCPAPWidgets(PluginType pluginType) {
            WSection protectSection = settingsContainer.add(theme.section(pluginType.name() + " Settings")).expandX().widget();
            CoreAuxLangs langs = CoreAuxLangs.get();
            if (langs.getAll().isEmpty()) {
                langs.createDefLangs();
                //langs.add(langs.defaultLangCP);
                //langs.add(langs.defaultLangAP);
                //langs.save();
            }


            CoreAuxLangs.chosedLang = choseLang(langs, pluginType);

            WDropdown<LangClass> dropdownLangs = protectSection.add(theme.dropdownString(CoreAuxLangs.chosedLang, langs.getAll(),pluginType)).widget();
            dropdownLangs.action = () -> {
                if (dropdownLangs.get() == null) return;
                changeLang(pluginType, dropdownLangs.get());
                langs.save();

            };




            protectSection.add(theme.label("Languages:")).expandX();
            for (LangClass lang : langs) {
                if (lang.plugin != pluginType) continue;
                WTable table_1 = protectSection.add(theme.table()).expandX().widget();

                WSection section = theme.section(lang.lang_name, lang.isExpanded);
                section.isTextHeaderLeft = true;
                section.action = () -> {
                    lang.isExpanded = section.isExpanded();
                };
                table_1.add(section).expandX();

                WButton copyButton = table_1.add(theme.button(GuiRenderer.COPY)).top().widget();
                copyButton.action = () -> {
                    //LangClass newLangCopy = new LangClass(lang);
                    langs.copyLang(lang);
                    reload();
                };
                copyButton.tooltip = "Copy language";

                if (!lang.isDefault) {
                    WMinus minusButton = table_1.add(theme.minus()).top().widget();
                    minusButton.action = () -> {
                        CoreAuxLangs.get().remove(lang);
                        reload();
                    };
                    minusButton.tooltip = "Delete language";
                }
                WTable table = section.add(theme.table()).expandX().widget();
                WTextBox textBox_nameLang = table.add(theme.textBox(lang.lang_name)).expandX().widget();
                textBox_nameLang.action = () -> {
                    lang.lang_name = textBox_nameLang.get();
                    section.separator.text = lang.lang_name;
                    CoreAuxLangs.get().save();

                };
                table.row();
                //if(lang.plugin==PluginType.CoreProtect) {
                table.add(theme.label("Original text")).center();
                //}
                table.add(theme.label("Message type")).center();
                table.add(theme.label("RegEx for original text")).center();
                table.row();

                for (LangRowClass langRow : lang.rows) {
                    //if(lang.plugin==PluginType.CoreProtect) {
                    RowOriginalTextClass original = getOriginalText(langRow.type);
                    //if(original==null)System.out.println(langRow.type.name());
                    WTextBox textBox_originalText = theme.textBox(original.text);
                    textBox_originalText.enabled=false;
                    textBox_originalText.tooltip = original.explanation;
                    table.add(textBox_originalText).minWidth(originalTextWidth.get()).expandX();
                    //}
                    WTextBox textBox_name = theme.textBox(langRow.type.name());
                    textBox_name.enabled = false;
                    table.add(textBox_name).minWidth(rowNameWidth.get()).expandX();
                    WTextBox textBox_value = table.add(theme.textBox(langRow.value)).minWidth(rowValueWidth.get()).expandX().widget();
                    textBox_value.action = () -> {
                        langRow.value = textBox_value.get();
                        CoreAuxLangs.get().save();
                    };
                    if(lang.isDefault){textBox_value.enabled = false;}
                    table.row();
                }
            }


            // Create
            WButton create = protectSection.add(theme.button("Create " + pluginType.name() + " Lang")).expandX().widget();
            create.tooltip = "Create new lang";
            create.action = () -> {
                LangClass newLang = getDefLang(pluginType);
                newLang.id=langs.getAll().getLast().id+1;
                newLang.lang_name = "NewLang";
                newLang.isChosed=false;
                CoreAuxLangs.get().add(newLang);
                reload();
            };
            //System.out.println("13");
        }

        RowOriginalTextClass getOriginalText(MessagesTypes type){
            for(RowOriginalTextClass original : CoreAuxLangs.rowOriginals){
                if(original.type.equals(type)){
                    return original;
                }
            }
            return null;
        }

        LangClass getDefLang(PluginType plugin){
            if(CoreAuxLangs.get().defaultLangAP ==null || CoreAuxLangs.get().defaultLangCP ==null) {
                CoreAuxLangs.get().createDefLangs();
            }
            switch(plugin){
                case PluginType.CoreProtect -> {
                    return new LangClass(CoreAuxLangs.get().defaultLangCP);
                }
                case PluginType.AuxProtect -> {
                    return new LangClass(CoreAuxLangs.get().defaultLangAP);
                }
            }
            return null;
        }



    }
}
