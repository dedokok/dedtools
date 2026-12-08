package com.dedokok.events.AuxProtect;

import com.dedokok.DedTools;
import com.dedokok.events.Cancellable;
import com.dedokok.systems.modules.Feature.CoreProtectTweaks;
import com.dedokok.utils.classes.CoreProtect.MessagesTypes;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;

import java.lang.System;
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

    //public static String cordsPattern = "\\(x(\\d+)\\/y(\\d+)\\/z(\\d+)\\/(.+)\\)";

    static HashMap<com.dedokok.utils.classes.CoreProtect.MessagesTypes,String>messagesTypes = new HashMap<>();

    //int all_messages_count = 0;
   // int counted_messages_count = 0;
    private static boolean cancelled;

    public boolean onMessage(Component message, boolean overlay){
        //if(!CoreProtectTweaks.waitResults)return true;
        //CoreProtectTweaks.Languages lang = Modules.get().get(CoreProtectTweaks.class).timeZoneSetting.get();
        messagesTypes = messagesTypesENG;
        cancelled = false;

        String message_text = message.getString().replaceAll("§.","");//removeColors(message.getString());



        for(com.dedokok.utils.classes.CoreProtect.MessagesTypes type : messagesTypes.keySet()){

            if(checkMessage(type,message_text) && type!=MessagesTypes.systemAPCordsJust && type!=MessagesTypes.systemAPCordsPitchYaw){
                getValues(type,message, messagesTypes.get(type));
//                if(type==MessagesTypes.rowAPPos){
//                    all_messages_count++;
//                    System.out.println("Всего сообщений позиций получил: "+all_messages_count);
//                }


                //аукс просто кривой, поэтому там в одном сообщении и координаты, и сама записб,
                // поэтому вот так вот проверяю
                String cordsRegex = checkAuxCoordsMessage(message_text);
                if(cordsRegex!=null){
                    getValues(MessagesTypes.systemCords,message,cordsRegex);
                }
                break;
            }
        }
        return !cancelled;

    }


//    public AuxProtectClickTeleport.Coords getAuxCoords(String message, String regex){
//        //String regex = "\\n*\\(x(.+)\\/y(.+)\\/z(.+)\\/(.+)\\) ";
//
//        Pattern pattern = Pattern.compile(regex);
//        Matcher matcher = pattern.matcher(message);
//
//        if(matcher.find()) {
////            String group1 = matcher.group(2);
////            String group2 = matcher.group(3);
////            String group3 = matcher.group(4);
////            String group4 = matcher.group(5);
//
//            int x = Integer.parseInt(matcher.group(2));
//            int y = Integer.parseInt(matcher.group(3));
//            int z = Integer.parseInt(matcher.group(4));
//            String world = matcher.group(5);
//            AuxProtectClickTeleport.Coords coords = new AuxProtectClickTeleport.Coords(x, y, z, world);
//
//            return coords;
//        }
//        return null;
//    }
    public static void getValues(com.dedokok.utils.classes.CoreProtect.MessagesTypes type, Component message, String regex) {
        String message_text = message.getString().replaceAll("§.", "");//removeColors(message.getString());
        switch (type) {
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
                long time = getTimeFromRow(message);
                String username = getGroup(type, message_text, 1, regex);
                getEvent(type, message, username, time, null, null, null, null,null, null);
                break;
            }
            case systemAPCordsPitchYaw:
            case systemAPCordsJust:
            case systemCords: {
                Integer x = null,y=null,z=null,pitch = 0,yaw = 0;
                String world = null;
                try{
                    x = Integer.parseInt(getGroup(type,message_text,1,regex));
                    y = Integer.parseInt(getGroup(type,message_text,2,regex));
                    z = Integer.parseInt(getGroup(type,message_text,3,regex));
                    world =  getGroup(type,message_text,4,regex);
                    if(type==MessagesTypes.systemAPCordsPitchYaw){
                        pitch = Integer.parseInt(getGroup(type,message_text,5,regex));
                        yaw =  Integer.parseInt(getGroup(type,message_text,6,regex));
                    }
                }
                catch (NumberFormatException _){}
                if(x==null || y==null || z==null || world == null){
                    return;
                }
                post(AuxProtectEvent.System.get(type,message,x,y,z,world,pitch,yaw,null,null));
                post(SystemCords.get(type,message,x,y,z,world,pitch,yaw));
                break;
            }
            case systemAPResults:
            case systemAPSearching:{
                getEvent(type,message,null,null, null, null, null, null,null, null);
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
            case rowAPTame:{
                long time = getTimeFromRow(message);
                String username = getGroup(type,message_text,1,regex);
                String target_entity = getGroup(type,message_text,2,regex);
                getEvent(type, message, username, time, target_entity, null, null, null,null, null);
                break;
            }
            case rowAPBucketPlace:
            case rowAPBucketBreak:{
                long time = getTimeFromRow(message);
                String username =  getGroup(type,message_text,1,regex);
                String fish = getGroup(type,message_text,2,regex);
                Integer count = Integer.parseInt(getGroup(type,message_text,3,regex));
                getEvent(type,message,username,time,fish,null,count,null,null, null);
                break;
            }
            case rowAPInvPlus:
            case rowAPInvMinus:{
                long time = getTimeFromRow(message);
                String username =  getGroup(type,message_text,1,regex);
                String inventory = getGroup(type,message_text,2,regex);
                Integer count = Integer.parseInt(getGroup(type,message_text,3,regex));
                getEvent(type,message,username,time,null,null,count,null, inventory, null);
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
                String username =  getGroup(type,message_text,1,regex);
                String item = getGroup(type,message_text,2,regex);
                Integer count = Integer.parseInt(getGroup(type,message_text,3,regex));
                getEvent(type,message,username,time,null,item,count,null, null, null);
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
                String username =  getGroup(type,message_text,1,regex);
                String text = getGroup(type,message_text,2,regex);
                getEvent(type,message,username,time,null,null,null,text, null, null);
                break;
            }
            case rowAPAnvil:
            case rowAPConsume:
            case rowAPGrab:{
                long time = getTimeFromRow(message);
                String username =  getGroup(type,message_text,1,regex);
                String item = getGroup(type,message_text,2,regex);
                getEvent(type,message,username,time,null,item,null,null, null, null);
                break;
            }
            case rowAPBreakItem_CountDamage:
            case rowAPEnchantCountDamage:{
                long time = getTimeFromRow(message);
                String username =  getGroup(type,message_text,1,regex);
                String item = getGroup(type,message_text,2,regex);
                Integer count = Integer.parseInt(getGroup(type,message_text,3,regex));
                Integer damage = Integer.parseInt(getGroup(type,message_text,4,regex));
                getEvent(type,message,username,time,null,item,count,null,null,damage);
                break;
            }
            case rowAPHurt:
            case rowAPKill_WeaponHP:
            case rowAPKill_WeaponHPView:{
                long time = getTimeFromRow(message);
                String username =  getGroup(type,message_text,1,regex);
                String target_entity =  getGroup(type,message_text,2,regex);
                String reason = getGroup(type,message_text,3,regex);
                Integer damage =  Integer.parseInt(getGroup(type,message_text,4,regex));
                getEvent(type,message,username,time,target_entity,null,null,reason,null,damage);
                break;
            }
            case rowAPKill_HP:{
                long time = getTimeFromRow(message);
                String username =  getGroup(type,message_text,1,regex);
                String target_entity =  getGroup(type,message_text,2,regex);
                Integer damage =  Integer.parseInt(getGroup(type,message_text,4,regex));
                getEvent(type,message,username,time,target_entity,null,null,null,null,damage);
                break;
            }
            case rowAPNametag:{
                long time = getTimeFromRow(message);
                String username =  getGroup(type,message_text,1,regex);
                String target_entity =  getGroup(type,message_text,2,regex);
                String text = getGroup(type,message_text,3,regex);
                getEvent(type,message,username,time,target_entity,null,null,text,null,null);
                break;
            }
            case rowAPSmith:{
                long time = getTimeFromRow(message);
                String username =  getGroup(type,message_text,1,regex);
                String level = getGroup(type,message_text,2,regex);
                String item =  getGroup(type,message_text,3,regex);
                getEvent(type,message,username,time,null,item,null,level,null,null);
                break;
            }




        }
    }


    private static void post(Cancellable event) {
        DedTools.EVENT_BUS.post(event);
        if (event.isCancelled()) cancelled = true;
    }
    public static void getEvent(com.dedokok.utils.classes.CoreProtect.MessagesTypes type, Component message, String username, Long time, String entity, String item, Integer count, String text, String inventory, Integer damage) {

//        if(type.name().contains("system")){
//
//        }
//        else if(type.name().contains("row")){
//            post(Row.get(type, message, username, time,item,target_entity,text,amount,inventory,damage));
//        }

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
//        ClickEvent clickEvent = message.getSiblings().get(0).getStyle().getClickEvent();
//        ClickEvent.CopyToClipboard clickEventCopy = (ClickEvent.CopyToClipboard) clickEvent;
//        String time = clickEventCopy.value();
        ClickEvent clickEvent = message.getSiblings().get(0).getStyle().getClickEvent();
        ClickEvent.CopyToClipboard clickEventCopy = (ClickEvent.CopyToClipboard) clickEvent;
        String time = clickEventCopy.value();
        long time_long =  Long.parseLong(time.substring(0, time.length() - 1));

//        HoverEvent hoverEvent = message.getSiblings().get(0).getStyle().getHoverEvent();
//        HoverEvent.ShowText hoverEventValue = (HoverEvent.ShowText) hoverEvent;
//        long timestamp = convertStringToDate(hoverEventValue.value().getString());
        return time_long;
    }

    public static long convertStringToDate(String string){

        String regex = "^(\\d{4}(-\\d{2}){2} \\d{2}(:\\d{2}){2})";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(string);
        if(!matcher.find())return -1;

        String date_string = matcher.group(1);


        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime localDateTime = LocalDateTime.parse(date_string, formatter);
        ZoneId zoneid = ZoneId.of("Europe/Moscow");


        long seconds = localDateTime.atZone(zoneid)
                .toInstant()
                .toEpochMilli();
        return seconds/1000;
    }

    public static String getGroup(com.dedokok.utils.classes.CoreProtect.MessagesTypes type, String message, int group, String regex){
        Pattern pattern = Pattern.compile(regex);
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

    public static boolean checkMessage(com.dedokok.utils.classes.CoreProtect.MessagesTypes type, String message){
        String regex = messagesTypes.get(type);

        if(regex==null){
            return false;
        }
        try {
            //System.out.println(regex);
            Pattern pattern = Pattern.compile(regex);
            Matcher matcher = pattern.matcher(message);
            return matcher.find();
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            return false;
        }
    }

//    public boolean checkCords(String message){
//        String regex = cordsPattern;
//
//        try {
//            //System.out.println(regex);
//            Pattern pattern = Pattern.compile(regex);
//            Matcher matcher = pattern.matcher(message);
//            return matcher.find();
//        }
//        catch(Exception e){
//            System.out.println(e.getMessage());
//            return false;
//        }
//    }

    public String checkAuxCoordsMessage(String message){
        String regex = messagesTypes.get(MessagesTypes.systemAPCordsPitchYaw);
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(message);
        if(matcher.find()){
            return regex;
        }

        regex = messagesTypes.get(MessagesTypes.systemAPCordsJust);
        pattern = Pattern.compile(regex);
        matcher = pattern.matcher(message);
        if(matcher.find()){
            return regex;
        }
        return null;
    }

}



