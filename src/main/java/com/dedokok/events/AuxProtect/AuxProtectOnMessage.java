package com.dedokok.events.AuxProtect;

import com.dedokok.DedTools;
import com.dedokok.events.Cancellable;
import com.dedokok.utils.classes.CoreProtect.LangClass;
import com.dedokok.utils.classes.CoreProtect.LangRowClass;
import com.dedokok.utils.classes.CoreProtect.MessagesTypes;
import com.dedokok.utils.classes.CoreProtect.PluginType;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import com.dedokok.utils.classes.CoreProtect.CoreAuxLangs;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.dedokok.events.AuxProtect.AuxProtectEvent.*;

public class AuxProtectOnMessage {
    public static HashMap<MessagesTypes,String> messagesTypesENG = new HashMap<>(Map.ofEntries(
            Map.entry(MessagesTypes.rowAPBucketPlace,"ago \\+ (.+) caught fish (.+) \\[View\\] \\[x(.+)\\]"),
            Map.entry(MessagesTypes.rowAPBucketBreak,"ago - (.+) released fish (.+) \\[View\\] \\[x(.+)\\]"),
            Map.entry(MessagesTypes.rowAPElytraStart,"ago \\+ (.+) started flying"),
            Map.entry(MessagesTypes.rowAPElytraStop,"ago - (.+) stopped flying"),
            Map.entry(MessagesTypes.rowAPEntityPlace,"ago \\+ (.+) placed entity (.+)"),
            Map.entry(MessagesTypes.rowAPEntityBreak,"ago - (.+) destroyed entity (.+)"),
            Map.entry(MessagesTypes.rowAPInvPlus,"ago \\+ (.+) opened (.+) \\[(.+) items in inventory\\.\\]"),
            Map.entry(MessagesTypes.rowAPInvMinus,"ago - (.+) closed (.+) \\[(.+) items in inventory\\.\\]"),
            Map.entry(MessagesTypes.rowAPInventoryJoin,"ago - (.+) inventory join \\[View\\]"),
            Map.entry(MessagesTypes.rowAPInventoryQuiet,"ago - (.+) inventory quit \\[View\\]   "),
            Map.entry(MessagesTypes.rowAPItemframePlace,"ago \\+ (.+) add itemframe (.+) \\[View\\] \\[x(.+)\\]"),
            Map.entry(MessagesTypes.rowAPItemframeBreak,"ago - (.+) remove itemframe (.+) \\[View\\] \\[x(.+)\\]"),
            Map.entry(MessagesTypes.rowAPLeashPlus,"ago \\+ (.+) leashed (.+)"),
            Map.entry(MessagesTypes.rowAPLeashMinus,"ago - (.+) unleashed (.+)"),
            Map.entry(MessagesTypes.rowAPPluginLoadPlus,"ago \\+ (.+) loaded plugin (.+)"),
            Map.entry(MessagesTypes.rowAPPluginloadMinus,"ago - (.+) unloaded plugin (.+)"),
            Map.entry(MessagesTypes.rowAPSessionPlus,"ago \\+ (.+) logged in"),
            Map.entry(MessagesTypes.rowAPSessionMinus,"ago - (.+) logged out"),
            Map.entry(MessagesTypes.rowAPTPOn,"ago \\+ (.+) teleported to"),
            Map.entry(MessagesTypes.rowAPTPFrom,"ago - (.+) teleported from"),
            Map.entry(MessagesTypes.rowAPAnvil,"ago - (.+) anvilled (.+) \\[View\\]"),
            Map.entry(MessagesTypes.rowAPBreakItem_Count,"ago - (.+) broke item (.+) \\[View\\] \\[x(.+)\\]"),
            Map.entry(MessagesTypes.rowAPBreakItem_CountDamage,"ago - (.+) broke item (.+) \\[View\\] \\[x(.+), (.+) damage\\]"),
            Map.entry(MessagesTypes.rowAPChat,"ago - (.+) said (.+)"),
            Map.entry(MessagesTypes.rowAPCommand,"ago - (.+) executed (.+)"),
            Map.entry(MessagesTypes.rowAPConsume,"(.+) consumed (.+)"),
            Map.entry(MessagesTypes.rowAPCraft,"ago - (.+) crafted (.+) \\[x(.+)\\]"),
            Map.entry(MessagesTypes.rowAPDrop,"ago - (.+) dropped (.+) \\[x(.+)\\]"),
            Map.entry(MessagesTypes.rowAPEnchantCountDamage,"ago - (.+) enchanted (.+) \\[View\\] \\[x(.+), (.+) damage\\]"),
            Map.entry(MessagesTypes.rowAPEnchantCount," - (.+) enchanted (.+) \\[View\\] \\[x(.+)\\]"),
            Map.entry(MessagesTypes.rowAPExplode,"ago - (.+) caused explosion of (.+)"),
            Map.entry(MessagesTypes.rowAPGamemode,"ago - (.+) switched gamemode to (.+)"),
            Map.entry(MessagesTypes.rowAPGrab,"ago - (.+) grabbed (.+)"),
            Map.entry(MessagesTypes.rowAPHurt,"ago - (.+) hurt (.+) \\[(.+), (.+)HP\\]"),
            Map.entry(MessagesTypes.rowAPInventory,"ago - (.+) inventory (?:join|quit) \\[View\\]"),
            Map.entry(MessagesTypes.rowAPIP,"ago - (.+) Unique IP (.+)"),
            Map.entry(MessagesTypes.rowAPKick,"ago - (.+) was kicked \\[(.+)\\]"),
            Map.entry(MessagesTypes.rowAPKill_HP,"ago - (.+) killed (.+) \\[(.+)HP\\]"),
            Map.entry(MessagesTypes.rowAPKill_WeaponHP,"ago - (.+) killed (.+) \\[(.+), (.+)HP\\]"),
            Map.entry(MessagesTypes.rowAPKill_WeaponHPView,"ago - (.+) killed (.+) \\[View Inv\\] \\[(.+), (.+)HP\\]\n"),
            Map.entry(MessagesTypes.rowAPLand,"ago - (.+) projectile landed (.+)"),
            Map.entry(MessagesTypes.rowAPLaunchJust,"ago - (.+) launched (.+)"),
            Map.entry(MessagesTypes.rowAPLaunch_ViewCount,"ago - (.+) launched (.+) \\[View\\] \\[x(.+)\\]"),
            Map.entry(MessagesTypes.rowAPLightning,"ago - (.+) struck lightning"),
            Map.entry(MessagesTypes.rowAPNametag,"ago - (.+) name tagged (.+) \\[(.+)\\]"),
            Map.entry(MessagesTypes.rowAPPickup,"ago - (.+) picked up (.+) \\[x(.+)\\]"),
            Map.entry(MessagesTypes.rowAPPos,"ago - (.+) position"),
            Map.entry(MessagesTypes.rowAPRaidSpawn,"ago - (.+) spawned raider (.+)"),
            Map.entry(MessagesTypes.rowAPRaidTrigger,"ago - (.+) triggered raid"),
            Map.entry(MessagesTypes.rowAPRespawn,"ago - (.+) respawned"),
            Map.entry(MessagesTypes.rowAPSmith,"ago - (.+) upgraded to (.+) (.+) \\[View\\]"),
            Map.entry(MessagesTypes.rowAPTame,"ago - (.+) tamed (.+)"),
            Map.entry(MessagesTypes.rowAPTotem,"ago - (.+) used totem"),
            Map.entry(MessagesTypes.rowAPUsername,"ago - (.+) username (.+)"),
            //Map.entry(MessagesTypes.systemCords,"\\(x(\\d+)\\/y(\\d+)\\/z(\\d+)\\/(.+)\\)"),
            Map.entry(MessagesTypes.systemAPSearching,"^Searching database\\.\\.\\.$"),
            Map.entry(MessagesTypes.systemAPResults,"^－－－－－－  AuxProtect Results  －－－－－－$"),
            Map.entry(MessagesTypes.systemAPCordsPitchYaw,"\\(x(.+)\\/y(.+)\\/z(.+)\\/(.+)\\) \\(p(.+)\\/y(.+)\\)"),
            Map.entry(MessagesTypes.systemAPCordsJust,"\\(x(.+)\\/y(.+)\\/z(.+)\\/(.+)\\)")


    ));


    static LangClass messagesTypes = null;

    private static boolean cancelled;




    public boolean onMessage(Component message, boolean overlay){

        messagesTypes = CoreAuxLangs.get().chooseLang(PluginType.AuxProtect);

        cancelled = false;

        String message_text = message.getString().replaceAll("§.","");//removeColors(message.getString());



        for(LangRowClass langRow : messagesTypes.rows){

            if(checkMessage(langRow,message_text) && langRow.type!=MessagesTypes.systemAPCordsJust && langRow.type!=MessagesTypes.systemAPCordsPitchYaw){
                getValues(langRow,message);


                //аукс просто кривой, поэтому там в одном сообщении и координаты, и сама записб,
                // поэтому вот так вот проверяю наличие координат
                LangRowClass cordsRegex = checkAuxCoordsMessage(message_text);
                if(cordsRegex!=null){
                    getValues(cordsRegex,message);
                }
                break;
            }
        }
        return !cancelled;

    }



static boolean checkForEmptyClickEvent(Component message){
        ClickEvent clickEvent = message.getSiblings().get(0).getStyle().getClickEvent();
        return clickEvent==null;
    }

    public static void getValues(LangRowClass langRow, Component message) {
        String message_text = message.getString().replaceAll("§.", "");//removeColors(message.getString());
        switch (langRow.type) {
            case rowAPElytraStart:
            case rowAPElytraStop:
            case rowAPInventoryJoin:
            case rowAPInventoryQuiet:
            case rowAPSessionPlus:
            case rowAPSessionMinus:
            case rowAPTPOn:
            case rowAPTPFrom:
            case rowAPLightning:
            case rowAPRaidTrigger:
            case rowAPRespawn:
            case rowAPTotem:
            case rowAPPos: {
                if(checkForEmptyClickEvent(message))return;
                long time = getTimeFromRow(message);
                String username = getGroup(langRow, message_text, 1);
                getEvent(langRow.type, message, username, time, null, null, null, null,null, null);
                break;
            }
            case systemAPCordsPitchYaw:
            case systemAPCordsJust:
            case systemCords: {
                Integer x = null,y=null,z=null,pitch = 0,yaw = 0;
                String world = null;
                try{
                    x = Integer.parseInt(getGroup(langRow,message_text,1));
                    y = Integer.parseInt(getGroup(langRow,message_text,2));
                    z = Integer.parseInt(getGroup(langRow,message_text,3));
                    world =  getGroup(langRow,message_text,4);
                    if(langRow.type==MessagesTypes.systemAPCordsPitchYaw){
                        pitch = Integer.parseInt(getGroup(langRow,message_text,5));
                        yaw =  Integer.parseInt(getGroup(langRow,message_text,6));
                    }
                }
                catch (NumberFormatException _){}
                if(x==null || y==null || z==null || world == null){
                    return;
                }
                post(AuxProtectEvent.System.get(langRow.type,message,x,y,z,world,pitch,yaw,null,null));
                post(SystemCords.get(langRow.type,message,x,y,z,world,pitch,yaw));
                break;
            }
            case systemAPResults:
            case systemAPSearching:{
                getEvent(langRow.type,message,null,null, null, null, null, null,null, null);
                break;
            }
            case rowAPEntityBreak:
            case rowAPEntityPlace:
            case rowAPLeashPlus:
            case rowAPLeashMinus:
            case rowAPLand:
            case rowAPLaunchJust:
            case rowAPRaidSpawn:
            case rowAPExplode:
            case rowAPMountPlus:
            case rowAPMountMinus:
            case rowAPTame:{
                long time = getTimeFromRow(message);
                String username = getGroup(langRow,message_text,1);
                String target_entity = getGroup(langRow,message_text,2);
                getEvent(langRow.type, message, username, time, target_entity, null, null, null,null, null);
                break;
            }
            case rowAPBucketPlace:
            case rowAPBucketBreak:{
                long time = getTimeFromRow(message);
                String username =  getGroup(langRow,message_text,1);
                String fish = getGroup(langRow,message_text,2);
                Integer count = Integer.parseInt(getGroup(langRow,message_text,3));
                getEvent(langRow.type,message,username,time,fish,null,count,null,null, null);
                break;
            }
            case rowAPInvPlus:
            case rowAPInvMinus:{
                long time = getTimeFromRow(message);
                String username =  getGroup(langRow,message_text,1);
                String inventory = getGroup(langRow,message_text,2);
                Integer count = Integer.parseInt(getGroup(langRow,message_text,3));
                getEvent(langRow.type,message,username,time,null,null,count,null, inventory, null);
                break;
            }
            case rowAPCraft:
            case rowAPDrop:
            case rowAPPickup:
            case rowAPItemframePlace:
            case rowAPItemframeBreak:
            case rowAPBreakItem_Count:
            case rowAPEnchantCount:{
                long time = getTimeFromRow(message);
                String username =  getGroup(langRow,message_text,1);
                String item = getGroup(langRow,message_text,2);
                Integer count = Integer.parseInt(getGroup(langRow,message_text,3));
                getEvent(langRow.type,message,username,time,null,item,count,null, null, null);
                break;
            }
            case rowAPChat:
            case rowAPGamemode:
            case rowAPCommand:
            case rowAPIP:
            case rowAPKick:
            case rowAPPluginLoadPlus:
            case rowAPPluginloadMinus:{
                long time = getTimeFromRow(message);
                String username =  getGroup(langRow,message_text,1);
                String text = getGroup(langRow,message_text,2);
                getEvent(langRow.type,message,username,time,null,null,null,text, null, null);
                break;
            }
            case rowAPAnvil:
            case rowAPConsume:
            case rowAPGrab:{
                long time = getTimeFromRow(message);
                String username =  getGroup(langRow,message_text,1);
                String item = getGroup(langRow,message_text,2);
                getEvent(langRow.type,message,username,time,null,item,null,null, null, null);
                break;
            }
            case rowAPBreakItem_CountDamage:
            case rowAPEnchantCountDamage:{
                long time = getTimeFromRow(message);
                String username =  getGroup(langRow,message_text,1);
                String item = getGroup(langRow,message_text,2);
                Integer count = Integer.parseInt(getGroup(langRow,message_text,3));
                Double damage = Double.parseDouble(getGroup(langRow,message_text,4));
                getEvent(langRow.type,message,username,time,null,item,count,null,null,damage);
                break;
            }
            case rowAPHurt:
            case rowAPKill_WeaponHP:
            case rowAPKill_WeaponHPView:{
                long time = getTimeFromRow(message);
                String username =  getGroup(langRow,message_text,1);
                String target_entity =  getGroup(langRow,message_text,2);
                String reason = getGroup(langRow,message_text,3);
                Double damage =  Double.parseDouble(getGroup(langRow,message_text,4));
                getEvent(langRow.type,message,username,time,target_entity,null,null,reason,null,damage);
                break;
            }
            case rowAPKill_HP:{
                long time = getTimeFromRow(message);
                String username =  getGroup(langRow,message_text,1);
                String target_entity =  getGroup(langRow,message_text,2);
                Double damage =  Double.parseDouble(getGroup(langRow,message_text,4));
                getEvent(langRow.type,message,username,time,target_entity,null,null,null,null,damage);
                break;
            }
            case rowAPNametag:{
                long time = getTimeFromRow(message);
                String username =  getGroup(langRow,message_text,1);
                String target_entity =  getGroup(langRow,message_text,2);
                String text = getGroup(langRow,message_text,3);
                getEvent(langRow.type,message,username,time,target_entity,null,null,text,null,null);
                break;
            }
            case rowAPSmith:{
                long time = getTimeFromRow(message);
                String username =  getGroup(langRow,message_text,1);
                String level = getGroup(langRow,message_text,2);
                String item =  getGroup(langRow,message_text,3);
                getEvent(langRow.type,message,username,time,null,item,null,level,null,null);
                break;
            }




        }
    }


    private static void post(Cancellable event) {
        DedTools.EVENT_BUS.post(event);
        if (event.isCancelled()) cancelled = true;
    }
    public static void getEvent(com.dedokok.utils.classes.CoreProtect.MessagesTypes type, Component message, String username, Long time, String entity, String item, Integer count, String text, String inventory, Double damage) {


        switch (type) {
            case rowAPBucketPlace: {
                post(RowBucketPlace.get(type, message, username, time,entity,count));
                break;
            }
            case rowAPBucketBreak: {
                post(RowBucketBreak.get(type, message, username, time,entity,count));
                break;
            }
            case rowAPElytraStart: {
                post(RowElytraStart.get(type, message, username, time));
                break;
            }
            case rowAPElytraStop: {
                post(RowElytraStop.get(type, message, username, time));
                break;
            }
            case rowAPEntityPlace: {
                post(RowEntityPlace.get(type, message, username, time,entity));
                break;
            }
            case rowAPEntityBreak: {
                post(RowEntityBreak.get(type, message, username, time, entity));
                break;
            }
            case rowAPInvPlus: {
                post(RowInvPlus.get(type, message, username, time, inventory,count));
                break;
            }
            case rowAPInvMinus: {
                post(RowInvBreak.get(type, message, username, time,inventory,count));
                break;
            }
            case rowAPInventory: {
                post(RowInventory.get(type, message, username, time));
                break;
            }
            case rowAPInventoryJoin: {
                post(RowInventoryJoin.get(type, message, username, time));
                break;
            }
            case rowAPInventoryQuiet: {
                post(RowInventoryQuit.get(type, message, username, time));
                break;
            }
            case rowAPItemframePlace: {
                post(RowItemframePlus.get(type, message, username, time,item,count));
                break;
            }
            case rowAPItemframeBreak: {
                post(RowItemframeMinus.get(type, message, username, time,item,count));
                break;
            }
            case rowAPLeashPlus: {
                post(RowLeashPlus.get(type, message, username, time,entity));
                break;
            }
            case rowAPLeashMinus: {
                post(RowLeashMinus.get(type, message, username, time,entity));
                break;
            }
            case rowAPMountPlus: {
                post(RowMountPlus.get(type,message,username,time,entity));
                break;
            }
            case rowAPMountMinus: {
                post(RowMountMinus.get(type,message,username,time,entity));
                break;
            }
            case rowAPPluginLoadPlus: {
                post(RowPluginloadPlus.get(type, message, username, time,text));
                break;
            }
            case rowAPPluginloadMinus: {
                post(RowPluginloadMinus.get(type, message, username, time,text));
                break;
            }
            case rowAPSessionPlus: {
                post(RowSessionIn.get(type, message, username, time));
                break;
            }
            case rowAPSessionMinus: {
                post(RowSessionOut.get(type, message, username, time));
                break;
            }
            case rowAPTPOn: {
                post(RowTPOn.get(type, message, username, time));
                break;
            }
            case rowAPTPFrom: {
                post(RowTPFrom.get(type, message, username, time));
                break;
            }
            case rowAPAnvil: {
                post(RowAnvil.get(type, message, username, time,item));
                break;
            }
            case rowAPBreakItem_Count: {
                post(RowBreakItemCount.get(type, message, username, time,item,count));
                break;
            }
            case rowAPBreakItem_CountDamage: {
                post(RowBreakItemCountDamage.get(type, message, username, time,item,count,damage));
                break;
            }
            case rowAPChat: {
                post(RowChat.get(type, message, username, time,text));
                break;
            }
            case rowAPCommand: {
                post(RowCommand.get(type, message, username, time,text));
                break;
            }
            case rowAPConsume: {
               post(RowConsume.get(type, message, username, time,text));
                break;
            }
            case rowAPCraft: {
                post(RowCraft.get(type, message, username, time,item,count));
                break;
            }
            case rowAPDrop: {
                post(RowDrop.get(type, message, username, time,item,count));
                break;
            }
            case rowAPEnchantCountDamage: {
               post(RowEnchantCountDamage.get(type, message, username, time,item,count,damage));
                break;
            }
            case rowAPEnchantCount: {
                post(RowEnchantCount.get(type, message, username, time, item, count));
                break;
            }
            case rowAPExplode: {
                post(RowExplode.get(type, message, username, time, entity));
                break;
            }
            case rowAPGamemode: {
                post(RowGamemode.get(type, message, username, time, text));
                break;
            }
            case rowAPGrab: {
                post(RowGrab.get(type, message, username, time, item));
                break;
            }
            case rowAPHurt: {
                post(RowHurt.get(type, message, username, time,entity,text, damage));
                break;
            }
            case rowAPIP: {
                post(RowIP.get(type, message, username, time, text));
                break;
            }
            case rowAPKick: {
                post(RowKick.get(type, message, username, time, text));
                break;
            }
            case rowAPKill_HP: {
                post(RowKill_HP.get(type, message, username, time, entity, damage));
                break;
            }
            case rowAPKill_WeaponHP: {
                post(RowKill_WeaponHP.get(type, message, username, time, entity, damage, text));
                break;
            }
            case rowAPKill_WeaponHPView: {
                post(RowKill_WeaponHPView.get(type, message, username, time, entity, damage, text));
                break;
            }
            case rowAPLand: {
                post(RowLand.get(type, message, username, time, entity));
                break;
            }
            case rowAPLaunchJust: {
                post(RowLaunchJust.get(type, message, username, time, entity));
                break;
            }
            case rowAPLaunch_ViewCount: {
                post(RowLaunch_ViewCount.get(type, message, username, time,entity,count));
                break;
            }
            case rowAPLightning: {
                post(RowLightning.get(type, message, username, time));
                break;
            }
            case rowAPNametag: {
                post(RowNametag.get(type, message, username, time, entity, text));
                break;
            }
            case rowAPPickup: {
                post(RowPickup.get(type, message, username, time, item, count));
                break;
            }
            case rowAPPos: {
                post(RowPos.get(type, message, username, time));
                break;
            }
            case rowAPRaidSpawn: {
                post(RowRaidSpawn.get(type, message, username, time, entity));
                break;
            }
            case rowAPRaidTrigger: {
                post(RowRaidTrigger.get(type, message, username, time));
                break;
            }
            case rowAPRespawn: {
                post(RowRespawn.get(type, message, username, time));
                break;
            }
            case rowAPSmith: {
                post(RowSmith.get(type, message, username, time, text, item));
                break;
            }
            case rowAPTame: {
                post(RowTame.get(type, message, username, time, entity));
                break;
            }
            case rowAPTotem: {
                post(RowTotem.get(type, message, username, time));
                break;
            }
            case rowAPUsername: {
                post(RowUsername.get(type, message, username, time, text));
                break;
            }
            case systemAPSearching:{
                post(SystemSearching.get(type,message));
                break;
            }
            case systemAPResults:{
                post(AuxProtectEvent.System.get(type,message,null,null,null,null,null,null,null,null));
                post(SystemResults.get(type,message));
                break;
            }
        }
    }
    public static long getTimeFromRow(Component message){
        ClickEvent clickEvent = message.getSiblings().get(0).getStyle().getClickEvent();
        ClickEvent.CopyToClipboard clickEventCopy = (ClickEvent.CopyToClipboard) clickEvent;
        String time = clickEventCopy.value();
        long time_long =  Long.parseLong(time.substring(0, time.length() - 1));

        return time_long;
    }

    public static String getGroup(LangRowClass langRow, String message, int group){
        Pattern pattern = Pattern.compile(langRow.value);
        Matcher matcher = pattern.matcher(message);
        if(matcher.find()){
            if(matcher.groupCount()>=group){
                String res = matcher.group(group);
                return res;

            }
            return "-";
        }
        return "-";
    }

    public static boolean checkMessage(LangRowClass langRow, String message){
        String regex = langRow.value;

        if(regex==null){
            return false;
        }
        try {
            Pattern pattern = Pattern.compile(regex);
            Matcher matcher = pattern.matcher(message);
            return matcher.find();
        }
        catch(Exception e){
            DedTools.LOG.warn(e.getMessage());
            return false;
        }
    }

    LangRowClass getLangRowByType(MessagesTypes type){
        for(LangRowClass langRow : messagesTypes.rows){
            if(langRow.type.equals(type)){
                return langRow;
            }
        }
        return null;
    }

    public LangRowClass checkAuxCoordsMessage(String message){
        LangRowClass coordsLangRow = getLangRowByType(MessagesTypes.systemAPCordsPitchYaw);
        String regex;
        if(coordsLangRow!=null) {
            regex = coordsLangRow.value;
            Pattern pattern = Pattern.compile(regex);
            Matcher matcher = pattern.matcher(message);
            if (matcher.find()) {
                return coordsLangRow;
            }
        }

        coordsLangRow = getLangRowByType(MessagesTypes.systemAPCordsJust);
        if(coordsLangRow!=null) {
            regex = coordsLangRow.value;
            Pattern pattern = Pattern.compile(regex);
            Matcher matcher = pattern.matcher(message);
            if (matcher.find()) {
                return coordsLangRow;
            }
        }
        return null;
    }

}



