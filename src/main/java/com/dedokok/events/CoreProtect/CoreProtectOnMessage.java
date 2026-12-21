package com.dedokok.events.CoreProtect;

import com.dedokok.DedTools;
import com.dedokok.events.Cancellable;
import com.dedokok.utils.classes.CoreProtect.CoreAuxLangs;
import com.dedokok.utils.classes.CoreProtect.LangClass;
import com.dedokok.utils.classes.CoreProtect.LangRowClass;
import com.dedokok.utils.classes.CoreProtect.MessagesTypes;
import com.dedokok.utils.classes.CoreProtect.PluginType;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CoreProtectOnMessage {
    static LangClass messagesTypes;
    public boolean onMessage(Component message, boolean overlay){
        messagesTypes = CoreAuxLangs.get().chooseLang(PluginType.CoreProtect);

        cancelled = false;
        String message_text = message.getString().replaceAll("§.","");//removeColors(message.getString());
        if(message_text.contains("Page")){
            int a = 0;
            a++;
        }
        for(LangRowClass langRow : messagesTypes.rows){
            if(langRow.type == MessagesTypes.systemPagesBack || langRow.type == MessagesTypes.systemPagesNext || langRow.type == MessagesTypes.systemPagesBoth){
                int b = 0;
                b++;
            }
            if(checkMessage(langRow,message_text)){
                getValues(langRow,message);
            }
        }
        return !cancelled;

    }


    public static boolean checkMessage(LangRowClass langRow, String message){

        if(langRow==null || langRow.value==null){
            return false;
        }
        try {
            Pattern pattern = Pattern.compile(langRow.value);
            Matcher matcher = pattern.matcher(message);
            return matcher.find();
        }
        catch(Exception e){
            //System.out.println(e.getMessage());
            return false;
        }
    }


    public static void getValues(LangRowClass langRow, Component message){
        String message_text = message.getString().replaceAll("§.","");
        switch(langRow.type){
            case rowBlockPlace:
            case rowBlockBreak:
            case rowKill:
            case rowUsername:
            case rowText:
            case rowClick: {
                long time = getTimeFromRow(message);
                String value = getGroup(langRow, message_text, 2);
                String username = getGroup(langRow, message_text, 1);
                getEvent(langRow.type,message,username,value,time,null,null,null);
                break;
            }
            case rowItemPickup:
            case rowItemDrop:
            case rowItemThrew:
            case rowItemDeposited:
            case rowItemWithdrew:
            //case rowInventoryAdd:
           // case rowInventoryRemove:
            case rowContainerRemove:
            case rowContainerAdd:{
                long time = getTimeFromRow(message);
                String value = getGroup(langRow, message_text, 3);
                String username = getGroup(langRow, message_text, 1);
                int amount = -1;
                try {
                    amount = Integer.parseInt(getGroup(langRow, message_text, 2));
                }
                catch (NumberFormatException _){}
                if(amount==-1)return;
                getEvent(langRow.type,message,username,value,time,null,amount,null);
                break;
            }
            case rowSessionJoin:
            case rowSessionExit:{
                long time = getTimeFromRow(message);
                String username = getGroup(langRow, message_text, 1);
                getEvent(langRow.type,message,username,null,time,null,null,null);
                break;
            }

            case systemFoundSummaryRowsAmount:{
                String amount_str =  getGroup(langRow, message_text, 1);
                amount_str = amount_str.replace(",","");
                int  amount = 0;
                try {
                    amount = Integer.parseInt(amount_str);
                }
                catch (NumberFormatException _){}
                //getEvent(type,message,null,null,-1,null,amount);
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.System.get(langRow.type,message,amount,null,null,null,null,null,null,null));
                post(CoreProtectEvent.systemFoundSummaryRowsAmount.get(langRow.type,message,amount));
                break;
            }

            case systemCords:{
                Integer x = null,y=null,z=null;
                String world = null;
                try{
                    x = Integer.parseInt(getGroup(langRow,message_text,1));
                    y = Integer.parseInt(getGroup(langRow,message_text,2));
                    z = Integer.parseInt(getGroup(langRow,message_text,3));
                    world =  getGroup(langRow,message_text,4);
                }
                catch (NumberFormatException _){}
                if(x==null || y==null || z==null || world == null){
                    return;
                }
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.System.get(langRow.type,message,null,x,y,z,null,null,null,null));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.SystemCords.get(langRow.type,message,x,y,z,world));
                break;
            }

            case systemPagesNext:
            case systemPagesBack:
            case systemPagesBoth:{
                int pageNow = -1, maxPages = -1;
                try{
                    pageNow = Integer.parseInt(getGroup(langRow,message_text,1));
                    maxPages = Integer.parseInt(getGroup(langRow,message_text,2));
                }
                catch (NumberFormatException _){}
                if(pageNow==-1 || maxPages==-1){
                    return;
                }

                getEvent(langRow.type,message,null,null,null,null,pageNow,maxPages);
                break;
            }

            case systemNoData:{
                String block = getGroup(langRow,message_text,1);
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.System.get(langRow.type,message,null,null,null,null,null,null,null,block));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.SystemNoData.get(langRow.type,message,block));
                break;
            }

            case systemTeleport:{
                int x=-1,y=-1,z=-1;
                String world = null;
                try{
                    x = Integer.parseInt(getGroup(langRow,message_text,1));
                    y = Integer.parseInt(getGroup(langRow,message_text,2));
                    z = Integer.parseInt(getGroup(langRow,message_text,3));
                    world =  getGroup(langRow,message_text,4);
                }
                catch (NumberFormatException _){}
                if(x==-1 || y==-1 || z==-1 || world == null){
                    return;
                }
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.System.get(langRow.type,message,null,x,y,z,null,null,world,null));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.SystemTeleport.get(langRow.type,message,x,y,z,world));
                break;
            }

            case systemInspectorContainer:
            case systemInspectorInteraction:
            case systemInspectorCords:{
                int x=-1,y=-1,z=-1;
                try{
                    x = Integer.parseInt(getGroup(langRow,message_text,1));
                    y = Integer.parseInt(getGroup(langRow,message_text,2));
                    z = Integer.parseInt(getGroup(langRow,message_text,3));
                }
                catch (NumberFormatException _){}
                if(x==-1 || y==-1 || z==-1){
                    return;
                }
                switch(langRow.type){
                    case systemInspectorContainer: {
                        post(com.dedokok.events.CoreProtect.CoreProtectEvent.SystemInspectorContainer.get(langRow.type,message,x,y,z));
                        break;
                    }
                    case systemInspectorInteraction: {
                        post(com.dedokok.events.CoreProtect.CoreProtectEvent.SystemInspectorInteraction.get(langRow.type,message,x,y,z));
                        break;
                    }
                    case systemInspectorCords:{
                        post(com.dedokok.events.CoreProtect.CoreProtectEvent.SystemInspectorCords.get(langRow.type,message,x,y,z));
                        break;
                    }
                }

                post(com.dedokok.events.CoreProtect.CoreProtectEvent.System.get(langRow.type,message,null,x,y,z,null,null,null,null));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.SystemInspector.get(langRow.type,message,x,y,z));

                break;
            }

            case systemWaitLookup:
            case systemResults:
            case systemEnabled:
            case systemDisabled:
            case systemDataBaseBusy:
            case systemNothingFound:
            case systemPleaseWait:{
                getEvent(langRow.type,message,null,null,null,null,null,null);
                break;
            }




        }
    }


    private static boolean cancelled;


    public static void getEvent(MessagesTypes type, Component message, String username, String value, Long time, String addStrValue, Integer amount, Integer addInt){

        switch(type){
            //1 value (username)
            case rowSessionJoin:{
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.Row.get(type,message,username,time,null,null,null,null,null,null,null));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowSession.get(type,message,username,time));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowSessionJoin.get(type,message,username,time));
                break;
            }
            case rowSessionExit:{
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.Row.get(type,message,username,time,null,null,null,null,null,null,null));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowSession.get(type,message,username,time));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowSessionExit.get(type,message,username,time));
                break;
            }


            //2 values (username, item/block/entity/newUsername)
            case rowBlockPlace: {
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.Row.get(type,message,username,time,value,null,null,null,null,null,null));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowBlock.get(type,message,username,time,value));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowBlockPlace.get(type,message,username,time,value));
                break;
            }
            case rowBlockBreak:{
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.Row.get(type,message,username,time,value,null,null,null,null,null,null));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowBlock.get(type,message,username,time,value));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowBlockBreak.get(type,message,username,time,value));
                break;
            }
            case rowKill:{
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.Row.get(type,message,username,time,null,null,value,null,null,null,null));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowKill.get(type,message,username,time,value));
                break;
            }
            case rowUsername:{
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.Row.get(type,message,username,time,null,null,null,value,null,null,null));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowUsername.get(type,message,username,time,value));
                break;
            }
            case rowText:{
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.Row.get(type,message,username,time,null,null,null,null,value,null,null));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowText.get(type,message,username,time,value));
                break;
            }
            case rowClick: {
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.Row.get(type,message,username,time,null,null,null,null,null,value,null));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowClick.get(type,message,username,time,value));
                break;
            }


            //3 values (username, amount, item/block)
            case rowItemPickup:{
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.Row.get(type,message,username,time,null,value,null,null,null,null,amount));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowItem.get(type,message,username,time,value,amount));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowItemPickup.get(type,message,username,time,value,amount));
                break;
            }
            case rowItemDrop:{
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.Row.get(type,message,username,time,null,value,null,null,null,null,amount));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowItem.get(type,message,username,time,value,amount));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowItemDrop.get(type,message,username,time,value,amount));
                break;
            }
            case rowItemThrew:{
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.Row.get(type,message,username,time,null,value,null,null,null,null,amount));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowItem.get(type,message,username,time,value,amount));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowItemThrew.get(type,message,username,time,value,amount));
                break;
            }
            case rowItemDeposited:{
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.Row.get(type,message,username,time,null,value,null,null,null,null,amount));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowItem.get(type,message,username,time,value,amount));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowItemDeposited.get(type,message,username,time,value,amount));
                break;
            }
            case rowItemWithdrew:{
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.Row.get(type,message,username,time,null,value,null,null,null,null,amount));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowItem.get(type,message,username,time,value,amount));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowItemWithdrew.get(type,message,username,time,value,amount));
                break;
            }
//            case rowInventoryAdd:{
//                post(com.dedokok.events.CoreProtect.CoreProtectEvent.Row.get(type,message,username,time,null,value,null,null,null,null,amount));
//                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowInventory.get(type,message,username,time,value,amount));
//                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowInventoryAdd.get(type,message,username,time,value,amount));
//                break;
//            }
//            case rowInventoryRemove:{
//                post(com.dedokok.events.CoreProtect.CoreProtectEvent.Row.get(type,message,username,time,null,value,null,null,null,null,amount));
//                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowInventory.get(type,message,username,time,value,amount));
//                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowInventoryRemove.get(type,message,username,time,value,amount));
//                break;
//            }
            case rowContainerRemove:{
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.Row.get(type,message,username,time,null,value,null,null,null,null,amount));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowContainer.get(type,message,username,time,value,amount));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowContainerRemove.get(type,message,username,time,value,amount));
                break;
            }
            case rowContainerAdd:{
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.Row.get(type,message,username,time,null,value,null,null,null,null,amount));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowContainer.get(type,message,username,time,value,amount));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.RowContainerAdd.get(type,message,username,time,value,amount));
                break;
            }

            case systemPagesNext:{
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.System.get(type,message,null,null,null,null,amount,addInt,null,null));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.SystemPages.get(type,message,amount,addInt));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.SystemPagesNext.get(type,message,amount,addInt));
                break;
            }
            case systemPagesBack:{
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.System.get(type,message,null,null,null,null,amount,addInt,null,null));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.SystemPages.get(type,message,amount,addInt));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.SystemPagesBack.get(type,message,amount,addInt));
                break;
            }
            case systemPagesBoth:{
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.System.get(type,message,null,null,null,null,amount,addInt,null,null));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.SystemPages.get(type,message,amount,addInt));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.SystemPagesBoth.get(type,message,amount,addInt));
                break;
            }


            case systemWaitLookup:{
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.System.get(type,message,null,null,null,null,null,null,null,null));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.SystemWaitLookup.get(type,message));
                break;
            }
            case systemResults:{
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.System.get(type,message,null,null,null,null,null,null,null,null));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.SystemResults.get(type,message));
                break;
            }
            case systemEnabled:{
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.System.get(type,message,null,null,null,null,null,null,null,null));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.SystemEnabled.get(type,message));
                break;
            }
            case systemDisabled:{
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.System.get(type,message,null,null,null,null,null,null,null,null));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.SystemDisabled.get(type,message));
                break;
            }
            case systemDataBaseBusy:{
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.System.get(type,message,null,null,null,null,null,null,null,null));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.SystemDataBaseBusy.get(type,message));
                break;
            }
            case systemNothingFound:{
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.System.get(type,message,null,null,null,null,null,null,null,null));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.SystemNothingFound.get(type,message));
                break;
            }
            case systemPleaseWait:{
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.System.get(type,message,null,null,null,null,null,null,null,null));
                post(com.dedokok.events.CoreProtect.CoreProtectEvent.SystemPleaseWait.get(type,message));
                break;
            }
        }
    }

    private static void post(Cancellable event) {
        DedTools.EVENT_BUS.post(event);
        if (event.isCancelled()) cancelled = true;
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


    public static long getTimeFromRow(Component message){
        HoverEvent hoverEvent = message.getSiblings().get(0).getStyle().getHoverEvent();
        HoverEvent.ShowText hoverEventValue = (HoverEvent.ShowText) hoverEvent;
        long timestamp = convertStringToDate(hoverEventValue.value().getString());
        return timestamp;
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
}
