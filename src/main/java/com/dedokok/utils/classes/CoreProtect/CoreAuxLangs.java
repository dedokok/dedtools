/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.dedokok.utils.classes.CoreProtect;

import com.dedokok.DedTools;
import com.dedokok.events.game.MinecraftStartedEvent;
import com.dedokok.systems.System;
import com.dedokok.systems.Systems;
import com.dedokok.utils.misc.NbtUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.nbt.CompoundTag;
import org.jspecify.annotations.NonNull;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CoreAuxLangs extends System<CoreAuxLangs> implements Iterable<LangClass> {
    public static final File FOLDER = new File(DedTools.FOLDER, "coreauxlangs");

    private List<LangClass>langs = new ArrayList<>();

    public CoreAuxLangs() {
        super("coreauxlangs");
    }
    public static LangClass chosedCPLang = null, chosedAPLang = null, chosedLang=null;


    public static CoreAuxLangs get() {
        return Systems.get(CoreAuxLangs.class);
    }

    public void add(LangClass lang) {
        if (!langs.contains(lang)) langs.add(lang);
        lang.save();
        save();
    }
    public void insert(LangClass lang, int index) {
        for(int i = index; i < langs.size(); i++) {
            langs.get(i).id++;
        }
        langs.add(index, lang);
        lang.save();
        save();
    }
    public void copyLang(LangClass lang) {
        LangClass new_lang = new LangClass(lang);
        new_lang.id++;
        int index = 0;
        for(LangClass lang_temp : langs) {
            if(lang_temp.id==lang.id){
                index++;
                insert(new_lang, index);
                return;
            }
            index++;
        }

    }

    public LangClass chooseLang(PluginType plugin){
        switch(plugin){
            case PluginType.AuxProtect -> {
                if(chosedAPLang==null){
                    chooseLangs(plugin);
                }
                return chosedAPLang;
            }
            case PluginType.CoreProtect -> {
                if(chosedCPLang == null){
                    chooseLangs(plugin);
                }
                return chosedCPLang;
            }
        }
        return null;
    }


    public void remove(LangClass lang) {
        //LangClass lang = langs.get(id);
        langs.remove(lang);
        if(lang.isChosed){
            for(LangClass lang_temp : langs){
                if(lang_temp.plugin==lang.plugin){
                    lang_temp.isChosed=true;
                    break;
                }
            }
        }
        lang.delete();
        save();
    }

    public LangClass get(String name) {
        for (LangClass lang : this) {

            if(lang.lang_name.equalsIgnoreCase(name)){
                return lang;
            }
        }

        return null;
    }

    public List<LangClass> getAll() {
        return langs;
    }

    @Override
    public File getFile() {
        return new File(FOLDER, "coreauxlangs.nbt");
    }

    public boolean isEmpty() {
        return langs.isEmpty();
    }

    @Override
    public @NonNull Iterator<LangClass> iterator() {
        return langs.iterator();
    }

    @Override
    public CompoundTag toTag() {
        CompoundTag tag = new CompoundTag();
        tag.put("coreauxlangs", NbtUtils.listToTag(langs));
        return tag;
    }


    @Override
    public CoreAuxLangs fromTag(CompoundTag tag) {
        langs = NbtUtils.listFromTag(tag.getListOrEmpty("coreauxlangs"), LangClass::new);


        for (File file : FOLDER.listFiles()) {
            if (file.isDirectory() && get(file.getName()) == null) {
                LangClass lang = new LangClass();
                lang.lang_name = file.getName();
                lang.id=langs.size();
                add(lang);
            }
        }

        return this;
    }

    public void chooseLangs(PluginType plugin) {
        List<LangClass> langs = CoreAuxLangs.get().getAll();
        for(LangClass lang : langs){
            if(lang.plugin == plugin && lang.isChosed){
                switch(plugin){
                    case PluginType.CoreProtect -> chosedCPLang = lang;
                    case PluginType.AuxProtect -> chosedAPLang = lang;
                }
                return;
            }
        }
    }

    @EventHandler
    private void onMinecraftStarted(MinecraftStartedEvent event) {
        for(PluginType plugin : PluginType.values()){
            chooseLangs(plugin);
        }

        if(!langs.isEmpty()) return;
        createDefLangs();



    }

    public LangClass defaultLangCP;
    public LangClass defaultLangAP;
    public void createDefLangs() {
        defaultLangCP = new LangClass(PluginType.CoreProtect, "defaultCPLang", (new ArrayList<>(List.of(
                new LangRowClass(MessagesTypes.rowBlockPlace, "^.+ ago . (.+) placed (.+)\\.$"),
                new LangRowClass(MessagesTypes.rowBlockBreak, "^.+ ago . (.+) broke (.+)\\.$"),
                new LangRowClass(MessagesTypes.rowItemPickup, "^.+ ago . (.+) picked up x(.+) (.+)\\.$"),
                new LangRowClass(MessagesTypes.rowItemDrop,"^.+ ago . (.+) dropped x(.+) (.+)\\.$"),
                new LangRowClass(MessagesTypes.rowItemThrew,"^.+ ago . (.+) threw x(.+) (.+)\\.$"),
                new LangRowClass(MessagesTypes.rowSessionJoin,"^.+ ago . (.+) logged in\\.$"),
                new LangRowClass(MessagesTypes.rowSessionExit,"^.+ ago . (.+) logged out\\.$"),
                new LangRowClass(MessagesTypes.rowItemDeposited,"^.+ ago . (.+) deposited x(.+) (.+)\\.$"),
                new LangRowClass(MessagesTypes.rowItemWithdrew,"^.+ ago . (.+) withdrew x(.+) (.+)\\.$"),
                new LangRowClass(MessagesTypes.rowKill,"^.+ ago . (.+) killed (.+)\\.$"),
                new LangRowClass(MessagesTypes.rowUsername,"^.+ ago . (.+) logged in as (.+)\\.$"),
                new LangRowClass(MessagesTypes.rowText,"^.+ ago . (.+): (.+)\\.$"),
                new LangRowClass(MessagesTypes.rowClick,"^.+ ago . (.+) clicked (.+)\\.$"),
                new LangRowClass(MessagesTypes.rowContainerAdd,"^.+ ago . (.+) added x(.+) (.+)\\.$"),
                new LangRowClass(MessagesTypes.rowContainerRemove,"^.+ ago . (.+) removed x(.+) (.+)\\.$"),
                //26.2 new LangRowClass(MessagesTypes.systemFoundRowsAmount,"^CoreProtect - (.+) rows? found\\.$"),
                new LangRowClass(MessagesTypes.systemFoundSummaryRowsAmount,"^----- CoreProtect \\| (.+) rows found\\."),
                new LangRowClass(MessagesTypes.systemWaitLookup,"^CoreProtect - Lookup searching\\. Please wait\\.\\.\\.$"),
                //26.2 new LangRowClass(MessagesTypes.systemResults,"^----- CoreProtect Lookup Results -----$"),
                new LangRowClass(MessagesTypes.systemResults,"^----- CoreProtect \\|  Lookup Results -----$"),

                //----- CoreProtect |  Lookup Results -----
                new LangRowClass(MessagesTypes.systemCords,"\\^ \\(x(.+)\\/y(.+)\\/z(.+)\\/(\\S+)\\)"),
                new LangRowClass(MessagesTypes.systemPagesNext,"^Page (\\d+)\\/(\\d+) ▶ \\(.+\\)$"),
                new LangRowClass(MessagesTypes.systemPagesBoth,"^◀ Page (\\d+)\\/(\\d+) ▶ \\(.+\\)$"),
                new LangRowClass(MessagesTypes.systemPagesBack,"^◀ Page (\\d+)\\/(\\d+) \\(.+\\)$"),
                new LangRowClass(MessagesTypes.systemEnabled,"^CoreProtect - Inspector now enabled\\.$"),
                new LangRowClass(MessagesTypes.systemDisabled,"^CoreProtect - Inspector now disabled\\.$"),
                new LangRowClass(MessagesTypes.systemDataBaseBusy,"^CoreProtect - Database busy\\. Please try again later\\.$"),
                new LangRowClass(MessagesTypes.systemNoData,"^CoreProtect - No data found at (.+)\\.$"),
                new LangRowClass(MessagesTypes.systemNothingFound,"^CoreProtect - No results found\\.$"),
                new LangRowClass(MessagesTypes.systemInspectorCords,"^----- CoreProtect ----- \\(x(.+)\\/y(.+)\\/z(.+)\\)$"),
                new LangRowClass(MessagesTypes.systemInspectorContainer,"^----- Container Transactions ----- \\(x(.+)\\/y(.+)\\/z(.+)\\)$"),
                new LangRowClass(MessagesTypes.systemInspectorInteraction,"^----- Player Interactions ----- \\(x(.+)\\/y(.+)\\/z(.+)\\)$"),
                new LangRowClass(MessagesTypes.systemTeleport,"^CoreProtect - Teleported to x(.+)\\/y(.+)\\/z(.+)\\/(.+)\\.$"),
                new LangRowClass(MessagesTypes.systemPleaseWait,"^CoreProtect - Please wait a moment and try again\\.$")
        ))));
        defaultLangCP.isDefault = true;
        defaultLangCP.plugin=PluginType.CoreProtect;
        defaultLangCP.isChosed=true;
        defaultLangCP.id = langs.size();



        defaultLangAP = new LangClass(PluginType.AuxProtect, "defaultAPLang",(new ArrayList<>(List.of(
                new LangRowClass(MessagesTypes.rowAPBucketPlace,"ago \\+ (.+) caught fish (.+) \\[View\\] \\[x(.+)\\]"),
                new LangRowClass(MessagesTypes.rowAPBucketBreak,"ago - (.+) released fish (.+) \\[View\\] \\[x(.+)\\]"),
                new LangRowClass(MessagesTypes.rowAPElytraStart,"ago \\+ (.+) started flying"),
                new LangRowClass(MessagesTypes.rowAPElytraStop,"ago - (.+) stopped flying"),
                new LangRowClass(MessagesTypes.rowAPEntityPlace,"ago \\+ (.+) placed entity (.+)"),
                new LangRowClass(MessagesTypes.rowAPEntityBreak,"ago - (.+) destroyed entity (.+)"),
                new LangRowClass(MessagesTypes.rowAPInvPlus,"ago \\+ (.+) opened (.+) \\[(.+) items in inventory\\.\\]"),
                new LangRowClass(MessagesTypes.rowAPInvMinus,"ago - (.+) closed (.+) \\[(.+) items in inventory\\.\\]"),
                new LangRowClass(MessagesTypes.rowAPInventoryJoin,"ago - (.+) inventory join \\[View\\]"),
                new LangRowClass(MessagesTypes.rowAPInventoryQuiet,"ago - (.+) inventory quit \\[View\\]   "),
                new LangRowClass(MessagesTypes.rowAPItemframePlace,"ago \\+ (.+) add itemframe (.+) \\[View\\] \\[x(.+)\\]"),
                new LangRowClass(MessagesTypes.rowAPItemframeBreak,"ago - (.+) remove itemframe (.+) \\[View\\] \\[x(.+)\\]"),
                new LangRowClass(MessagesTypes.rowAPLeashPlus,"ago \\+ (.+) leashed (.+)"),
                new LangRowClass(MessagesTypes.rowAPLeashMinus,"ago - (.+) unleashed (.+)"),
                new LangRowClass(MessagesTypes.rowAPMountPlus,"ago \\+ (.+) mounted (.+)"),
                new LangRowClass(MessagesTypes.rowAPMountMinus,"ago - (.+) unmounted (.+)"),
                new LangRowClass(MessagesTypes.rowAPPluginLoadPlus,"ago \\+ (.+) loaded plugin (.+)"),
                new LangRowClass(MessagesTypes.rowAPPluginloadMinus,"ago - (.+) unloaded plugin (.+)"),
                new LangRowClass(MessagesTypes.rowAPSessionPlus,"ago \\+ (.+) logged in"),
                new LangRowClass(MessagesTypes.rowAPSessionMinus,"ago - (.+) logged out"),
                new LangRowClass(MessagesTypes.rowAPTPOn,"ago \\+ (.+) teleported to"),
                new LangRowClass(MessagesTypes.rowAPTPFrom,"ago - (.+) teleported from"),
                new LangRowClass(MessagesTypes.rowAPAnvil,"ago - (.+) anvilled (.+) \\[View\\]"),
                new LangRowClass(MessagesTypes.rowAPBreakItem_Count,"ago - (.+) broke item (.+) \\[View\\] \\[x(.+)\\]"),
                new LangRowClass(MessagesTypes.rowAPBreakItem_CountDamage,"ago - (.+) broke item (.+) \\[View\\] \\[x(.+), (.+) damage\\]"),
                new LangRowClass(MessagesTypes.rowAPChat,"ago - (.+) said (.+)"),
                new LangRowClass(MessagesTypes.rowAPCommand,"ago - (.+) executed (.+)"),
                new LangRowClass(MessagesTypes.rowAPConsume,"(.+) consumed (.+)"),
                new LangRowClass(MessagesTypes.rowAPCraft,"ago - (.+) crafted (.+) \\[x(.+)\\]"),
                new LangRowClass(MessagesTypes.rowAPDrop,"ago - (.+) dropped (.+) \\[x(.+)\\]"),
                new LangRowClass(MessagesTypes.rowAPEnchantCountDamage,"ago - (.+) enchanted (.+) \\[View\\] \\[x(.+), (.+) damage\\]"),
                new LangRowClass(MessagesTypes.rowAPEnchantCount," - (.+) enchanted (.+) \\[View\\] \\[x(.+)\\]"),
                new LangRowClass(MessagesTypes.rowAPExplode,"ago - (.+) caused explosion of (.+)"),
                new LangRowClass(MessagesTypes.rowAPGamemode,"ago - (.+) switched gamemode to (.+)"),
                new LangRowClass(MessagesTypes.rowAPGrab,"ago - (.+) grabbed (.+)"),
                new LangRowClass(MessagesTypes.rowAPHurt,"ago - (.+) hurt (.+) \\[(.+), (.+)HP\\]"),
                new LangRowClass(MessagesTypes.rowAPIP,"ago - (.+) Unique IP (.+)"),
                new LangRowClass(MessagesTypes.rowAPKick,"ago - (.+) was kicked \\[(.+)\\]"),
                new LangRowClass(MessagesTypes.rowAPKill_HP,"ago - (.+) killed (.+) \\[(.+)HP\\]"),
                new LangRowClass(MessagesTypes.rowAPKill_WeaponHP,"ago - (.+) killed (.+) \\[(.+), (.+)HP\\]"),
                new LangRowClass(MessagesTypes.rowAPKill_WeaponHPView,"ago - (.+) killed (.+) \\[View Inv\\] \\[(.+), (.+)HP\\]\n"),
                new LangRowClass(MessagesTypes.rowAPLand,"ago - (.+) projectile landed (.+)"),
                new LangRowClass(MessagesTypes.rowAPLaunchJust,"ago - (.+) launched (.+)"),
                new LangRowClass(MessagesTypes.rowAPLaunch_ViewCount,"ago - (.+) launched (.+) \\[View\\] \\[x(.+)\\]"),
                new LangRowClass(MessagesTypes.rowAPLightning,"ago - (.+) struck lightning"),
                new LangRowClass(MessagesTypes.rowAPNametag,"ago - (.+) name tagged (.+) \\[(.+)\\]"),
                new LangRowClass(MessagesTypes.rowAPPickup,"ago - (.+) picked up (.+) \\[x(.+)\\]"),
                new LangRowClass(MessagesTypes.rowAPPos,"ago - (.+) position"),
                new LangRowClass(MessagesTypes.rowAPRaidSpawn,"ago - (.+) spawned raider (.+)"),
                new LangRowClass(MessagesTypes.rowAPRaidTrigger,"ago - (.+) triggered raid"),
                new LangRowClass(MessagesTypes.rowAPRespawn,"ago - (.+) respawned"),
                new LangRowClass(MessagesTypes.rowAPSmith,"ago - (.+) upgraded to (.+) (.+) \\[View\\]"),
                new LangRowClass(MessagesTypes.rowAPTame,"ago - (.+) tamed (.+)"),
                new LangRowClass(MessagesTypes.rowAPTotem,"ago - (.+) used totem"),
                new LangRowClass(MessagesTypes.rowAPUsername,"ago - (.+) username (.+)"),
                //new LangRowClass(MessagesTypes.systemCords,"\\(x(\\d+)\\/y(\\d+)\\/z(\\d+)\\/(.+)\\)"),
                new LangRowClass(MessagesTypes.systemAPSearching,"^Searching database\\.\\.\\.$"),
                new LangRowClass(MessagesTypes.systemAPResults,"^－－－－－－  AuxProtect Results  －－－－－－$"),
                new LangRowClass(MessagesTypes.systemAPCordsPitchYaw,"\\(x(.+)\\/y(.+)\\/z(.+)\\/(.+)\\) \\(p(.+)\\/y(.+)\\)"),
                new LangRowClass(MessagesTypes.systemAPCordsJust,"\\(x(.+)\\/y(.+)\\/z(.+)\\/(.+)\\)"),
                new LangRowClass(MessagesTypes.systemAPPages,"\\(◄◄ ◄  ► ►►\\)  Page \\(\\d+\\/\\d+\\) \\d+ total entries\\.")
        ))));
        defaultLangAP.isDefault=true;
        defaultLangAP.plugin=PluginType.AuxProtect;
        defaultLangAP.isChosed=true;
        defaultLangAP.id = langs.size();

        if(langs.isEmpty()) {
            langs.add(defaultLangAP);
            langs.add(defaultLangCP);
        }
    };

    public static ArrayList<RowOriginalTextClass> rowOriginals = new ArrayList<>(List.of(
            new RowOriginalTextClass(MessagesTypes.rowBlockPlace, "04.20/h ago + dedushka_1 placed deepslate_diamond_ore.", "Block place rows."),
            new RowOriginalTextClass(MessagesTypes.rowBlockBreak, "04.20/h ago - dedushka_1 broke deepslate_diamond_ore.", "Block break rows."),
            new RowOriginalTextClass(MessagesTypes.rowItemPickup, "04.20/h ago + dedushka_1 picked up x42 cooked_beef.","Item pickup rows."),
            new RowOriginalTextClass(MessagesTypes.rowItemDrop, "04.20/h ago - dedushka_1 dropped x42 leather.","Item drop rows."),
            new RowOriginalTextClass(MessagesTypes.rowItemThrew, "04.20/h ago - dedushka_1 threw x1 ender_pearl.","Item threw rows (ender pearl, for example)."),
            new RowOriginalTextClass(MessagesTypes.rowItemDeposited, "4.20/h ago - dedushka_1 deposited x1 bow.","Add item to enderchest."),
            new RowOriginalTextClass(MessagesTypes.rowItemWithdrew, "04.20/h ago - dedushka_1 withdrew x1 ender_pearl.","Remove item from enderchest."),
            new RowOriginalTextClass(MessagesTypes.rowSessionJoin, "04.20/h ago + dedushka_1 logged in.","Join to the server rows."),
            new RowOriginalTextClass(MessagesTypes.rowSessionExit, "04.20/h ago - dedushka_1 logged out.","Rows of leave from the server event."),
            new RowOriginalTextClass(MessagesTypes.rowKill, "04.20/h ago - dedushka_1 killed enderman.", "Kill rows (user and killed entity)."),
            new RowOriginalTextClass(MessagesTypes.rowUsername, "04.20/h ago - dedushka_1 logged in as dedushka_1.", "Usernames rows."),
            new RowOriginalTextClass(MessagesTypes.rowText, "04.20/h ago - dedushka_1: i love this server!", "Chat/Command/Sign rows."),
            new RowOriginalTextClass(MessagesTypes.rowClick, "04.20/h ago - dedushka_1 clicked spruce_trapdoor.", "Click rows (noteblocks, doors etc.)."),
            new RowOriginalTextClass(MessagesTypes.rowContainerRemove, "04.20/h ago - dedushka_1 removed x42 end_stone.", "Container remove rows. (from chests, shulker boxes, furnaces etc.)."),
            new RowOriginalTextClass(MessagesTypes.rowContainerAdd, "04.20/h ago + dedushka_1 added x42 end_stone.", "Container add rows. (from chests, shulker boxes, furnaces etc.)."),
            new RowOriginalTextClass(MessagesTypes.systemFoundSummaryRowsAmount, "----- CoreProtect | 42 rows found. -----", "Rows amount from #summary lookup."),
            new RowOriginalTextClass(MessagesTypes.systemWaitLookup, "CoreProtect - Lookup searching. Please wait...", "Message after you type '/co lookup'."),
            new RowOriginalTextClass(MessagesTypes.systemResults, "----- CoreProtect |  Lookup Results -----", "First message of '/co lookup' results."),
            new RowOriginalTextClass(MessagesTypes.systemCords, "                 ^ (x4242/y42/z-424/world)", "Coordinates under the rows in '/co lookup' results."),
            new RowOriginalTextClass(MessagesTypes.systemPagesNext, "Page 1/6 ▶ (1 | 2 | 3 ... 6)", "Pages messages where you can just next pages."),
            new RowOriginalTextClass(MessagesTypes.systemPagesBack, "◀ Page 2/6 (1 | 2 | 3 | 4 | 5 | 6)", "Pages messages where you can just back pages."),
            new RowOriginalTextClass(MessagesTypes.systemPagesBoth, "◀ Page 2/6 ▶ (1 | 2 | 3 | 4 | 5 | 6)", "Pages messages where you can next and back pages."),
            new RowOriginalTextClass(MessagesTypes.systemEnabled, "CoreProtect - Inspector now enabled.", "Message after you enable inspector via '/co i'."),
            new RowOriginalTextClass(MessagesTypes.systemDisabled, "CoreProtect - Inspector now disabled.", "Message after you disable inspector via '/co i'."),
            new RowOriginalTextClass(MessagesTypes.systemDataBaseBusy, "CoreProtect - Database busy. Please try again later.", "Message when you spam inspetor or '/co lookup' search."),
            new RowOriginalTextClass(MessagesTypes.systemNoData, "CoreProtect - No data found at deepslate.", "Message after nothing found via '/co i' click somewhere."),
            new RowOriginalTextClass(MessagesTypes.systemNothingFound, "CoreProtect - No results found.", "Message after nothing found via '/co lookup'."),
            new RowOriginalTextClass(MessagesTypes.systemInspectorCords,"----- CoreProtect ----- (x-4242/y42/z-424)", "First message of inspector results on normal block."),
            new RowOriginalTextClass(MessagesTypes.systemInspectorContainer,"----- Container Transactions ----- (x-4242/y42/z-424)", "First message of inspector results on container block."),
            new RowOriginalTextClass(MessagesTypes.systemInspectorInteraction,"----- Player Interactions ----- (x-4242/y42/z-424)", "First message of inspector results on clickable block (doors, note block etc.)."),
            new RowOriginalTextClass(MessagesTypes.systemTeleport, "CoreProtect - Teleported to x-4242/y42/z-424/world.", "Message after teleport to cords via '/co tp' or click to the cords message."),
            new RowOriginalTextClass(MessagesTypes.systemPleaseWait, "CoreProtect - Please wait a moment and try again.", "...I dont remember when it happens."),


            new RowOriginalTextClass(MessagesTypes.rowAPBucketPlace, "04.20h ago + dedushka_1 caught fish #tropical_fish [View] [x1]","Get fish in bucket message."),
            new RowOriginalTextClass(MessagesTypes.rowAPBucketBreak, "04.20h ago - dedushka_1 released fish tropical_fish_bucket [View] [x1]","Remove fish from bucket"),
            new RowOriginalTextClass(MessagesTypes.rowAPElytraStart, "04.20h ago + dedushka_1 started flying","Started flying on elytra"),
            new RowOriginalTextClass(MessagesTypes.rowAPElytraStop, "04.20h ago - dedushka_1 stopped flying","Stopped flying on elytra"),
            new RowOriginalTextClass(MessagesTypes.rowAPEntityPlace, "04.20h ago + dedushka_1 placed entity #cherry_boat","Place entity"),
            new RowOriginalTextClass(MessagesTypes.rowAPEntityBreak, "04.20h ago - dedushka_1 destroyed entity #cherry_boat","Break entity"),
            new RowOriginalTextClass(MessagesTypes.rowAPInvPlus, "04.20h ago + dedushka_1 opened #barrel [42 items in inventory.]","Open someones inv"),
            new RowOriginalTextClass(MessagesTypes.rowAPInvMinus, "04.20h ago - dedushka_1 closed dedushka_1 [42 items in inventory.]","Close someones inv"),
            new RowOriginalTextClass(MessagesTypes.rowAPInventoryJoin, "04.20h ago - dedushka_1 inventory join [View]","Player inventory on join"),
            new RowOriginalTextClass(MessagesTypes.rowAPInventoryQuiet, "04.20h ago - dedushka_1 inventory quit [View]","Player inventory on quit"),
            new RowOriginalTextClass(MessagesTypes.rowAPItemframePlace, "04.20h ago + dedushka_1 add itemframe filled_map [View] [x42]","Add item in itemframe"),
            new RowOriginalTextClass(MessagesTypes.rowAPItemframeBreak, "04.20h ago - dedushka_1 remove itemframe filled_map [View] [x42]","Remove item from itemframe"),
            new RowOriginalTextClass(MessagesTypes.rowAPLeashPlus, "04.20h ago + dedushka_1 leashed #chicken","Leash mob"),
            new RowOriginalTextClass(MessagesTypes.rowAPLeashMinus, "04.20h ago - dedushka_1 unleashed #chicken","Unleash mob"),
            new RowOriginalTextClass(MessagesTypes.rowAPMountPlus, "04.20h ago + dedushka_1 mounted #cherry_boat","Mount mob"),
            new RowOriginalTextClass(MessagesTypes.rowAPMountMinus, "04.20h ago - dedushka_1 unmounted #cherry_boat","Unmount mob"),
            new RowOriginalTextClass(MessagesTypes.rowAPPluginLoadPlus, "04.20h ago + #console loaded plugin auxprotect","Load auxprotect"),
            new RowOriginalTextClass(MessagesTypes.rowAPPluginloadMinus, "04.20h ago - #console unloaded plugin auxprotect","Unload auxprotect"),
            new RowOriginalTextClass(MessagesTypes.rowAPSessionPlus, "04.20h ago + dedushka_1 logged in","Join to the server"),
            new RowOriginalTextClass(MessagesTypes.rowAPSessionMinus, "04.20h ago - dedushka_1 logged out","Leave from server"),
            new RowOriginalTextClass(MessagesTypes.rowAPTPOn, "04.20h ago + dedushka_1 teleported to","Teleport by '/ap tp' or click to cords message"),
            new RowOriginalTextClass(MessagesTypes.rowAPTPFrom, "04.20h ago - dedushka_1 teleported from","Teleport by '/ap tp' or click to cords message"),
            new RowOriginalTextClass(MessagesTypes.rowAPAnvil, "04.20h ago - dedushka_1 anvilled name_tag [View]","Anvil something"),
            new RowOriginalTextClass(MessagesTypes.rowAPBreakItem_Count, "04.20h ago - #despawn broke item bamboo [View] [x42]","Break item (despawn, fire etc.)"),
            new RowOriginalTextClass(MessagesTypes.rowAPBreakItem_CountDamage, "04.20h ago - dedushka_1 broke item copper_shovel [View] [x42, 42 damage]","Break item (despawn, fire etc.) with damage"),
            new RowOriginalTextClass(MessagesTypes.rowAPChat, "04.20h ago - dedushka_1 said i love this server!","Chat message"),
            new RowOriginalTextClass(MessagesTypes.rowAPCommand, "04.20h ago - dedushka_1 executed /hackadmindonatemegacommand","Command message"),
            new RowOriginalTextClass(MessagesTypes.rowAPConsume, "dedushka_1 consumed cooked_mutton","Eating message"),
            new RowOriginalTextClass(MessagesTypes.rowAPCraft, "04.20h ago - dedushka_1 crafted spruce_boat [x42]","Craft something message"),
            new RowOriginalTextClass(MessagesTypes.rowAPDrop, "04.20h ago - #fox dropped feather [x42]","Drop something message"),
            new RowOriginalTextClass(MessagesTypes.rowAPEnchantCountDamage, "04.20h ago - dedushka_1 enchanted diamond_axe [View] [x42, 42 damage]","Enchant item with count and damage"),
            new RowOriginalTextClass(MessagesTypes.rowAPEnchantCount, "04.20h ago - dedushka_1 enchanted diamond_leggings [View] [x42]","Enchant item with count"),
            new RowOriginalTextClass(MessagesTypes.rowAPExplode, "04.20h ago - dedushka_1 caused explosion of #wind_charge","Explode message"),
            new RowOriginalTextClass(MessagesTypes.rowAPGamemode, "04.20h ago - dedushka_1 switched gamemode to spectator","Change gamemode message"),
            new RowOriginalTextClass(MessagesTypes.rowAPGrab, "04.20h ago - dedushka_1 grabbed #arrow","Grab something from ground message (trident, arroe etc.)"),
            new RowOriginalTextClass(MessagesTypes.rowAPHurt, "04.20h ago - #env hurt dedushka_1 [FLY_INTO_WALL, 4.2HP]","Hurt mob or player message"),
            new RowOriginalTextClass(MessagesTypes.rowAPIP, "04.20h ago - dedushka_1 Unique IP 42.42.42.42","Player ip message"),
            new RowOriginalTextClass(MessagesTypes.rowAPKick, "04.20h ago - dedushka_1 was kicked [Timed out]","Kick player message"),
            new RowOriginalTextClass(MessagesTypes.rowAPKill_HP, "04.20h ago - #zombie killed #villager [3.0HP]","Entity or player kill message with hp"),
            new RowOriginalTextClass(MessagesTypes.rowAPKill_WeaponHP, "04.20h ago - dedushka_1 killed #skeleton [netherite_sword, 4.2HP]","Entity or player kill message with hp and weapon"),
            new RowOriginalTextClass(MessagesTypes.rowAPKill_WeaponHPView, "04.20h ago - #env killed dedushka_1 [View Inv] [FIRE_TICK, 4.2HP]","Entity or player kill message with hp and weapon"),
            new RowOriginalTextClass(MessagesTypes.rowAPLand, "04.20h ago - #skeleton projectile landed #arrow","Lang something (arrow,trident etc.)"),
            new RowOriginalTextClass(MessagesTypes.rowAPLaunchJust, "04.20h ago - #skeleton launched #arrow","Launch something (arrow, trident etc.)"),
            new RowOriginalTextClass(MessagesTypes.rowAPLaunch_ViewCount, "04.20h ago - dedushka_1 launched #egg [View] [x1]","Launch something with count(egg, snowball etc.)"),
            new RowOriginalTextClass(MessagesTypes.rowAPLightning, "04.20h ago - #env struck lightning","Lightning message (from enviroment or player or something else)"),
            new RowOriginalTextClass(MessagesTypes.rowAPNametag, "04.20h ago - dedushka_1 name tagged #zombie [BossZombie]","Mob rename message"),
            new RowOriginalTextClass(MessagesTypes.rowAPPickup, "04.20h ago - dedushka_1 picked up birch_log [x42]","Item pickup message"),
            new RowOriginalTextClass(MessagesTypes.rowAPPos, "04.20h ago - dedushka_1 position","Position message"),
            new RowOriginalTextClass(MessagesTypes.rowAPRaidSpawn, "04.20h ago - #raid spawned raider #vindicator","Raid mob spawn message"),
            new RowOriginalTextClass(MessagesTypes.rowAPRaidTrigger, "04.20h ago - dedushka_1 triggered raid","Player raid trigger"),
            new RowOriginalTextClass(MessagesTypes.rowAPRespawn, "04.20h ago - dedushka_1 respawned","Player respawn"),
            new RowOriginalTextClass(MessagesTypes.rowAPSmith, "04.20h ago - dedushka_1 upgraded to netherite diamond_pickaxe [View]","Smith something (upgrade or template)"),
            new RowOriginalTextClass(MessagesTypes.rowAPTame, "04.20h ago - dedushka_1 tamed #wolf","Tame mob"),
            new RowOriginalTextClass(MessagesTypes.rowAPTotem, "04.20h ago - dedushka_1 used totem","Use totem"),
            new RowOriginalTextClass(MessagesTypes.rowAPUsername, "04.20h ago - dedushka_1 username dedushka_1","Player's usernames"),
            new RowOriginalTextClass(MessagesTypes.systemAPSearching,"Searching database…","Message after '/ap lookup'"),
            new RowOriginalTextClass(MessagesTypes.systemAPResults,"－－－－－－  AuxProtect Results  －－－－－－","First '/ap lookup' results message"),
            new RowOriginalTextClass(MessagesTypes.systemAPBusy,"The database is currently busy. Try again later or check the console for more information.","Message when you spam with lookup"),
            new RowOriginalTextClass(MessagesTypes.systemAPCordsPitchYaw,"                 (x4242/y42/z-424/world_the_end) (p42/y42)","Cords with pitch and yaw"),
            new RowOriginalTextClass(MessagesTypes.systemAPCordsJust,"                ^ (x4242/y42/z-4242/survival)","Cords without pitch and yaw"),
            new RowOriginalTextClass(MessagesTypes.systemAPPages,"(◄◄ ◄  ► ►►)  Page (2/4) 42 total entries.","Pages message")
    ));
}
