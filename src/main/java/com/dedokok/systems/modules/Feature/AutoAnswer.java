package com.dedokok.systems.modules.Feature;

import com.dedokok.events.packets.PacketEvent;
import com.dedokok.events.world.TickEvent;
import com.dedokok.gui.GuiTheme;
import com.dedokok.gui.widgets.WWidget;
import com.dedokok.gui.widgets.containers.WContainer;
import com.dedokok.gui.widgets.containers.WTable;
import com.dedokok.gui.widgets.containers.WVerticalList;
import com.dedokok.gui.widgets.pressable.WButton;
import com.dedokok.gui.widgets.pressable.WMinus;
import com.dedokok.systems.modules.Categories;
import com.dedokok.systems.modules.Feature.AutoAnswerer.AutoAnswerBlock;
import com.dedokok.systems.modules.Feature.AutoAnswerer.AutoAnswerFactory;
import com.dedokok.systems.modules.Module;
import com.dedokok.utils.classes.SendMessagesTypes;
import com.dedokok.utils.misc.text.MessageToSend;


import meteordevelopment.orbit.EventHandler;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;

import java.util.ArrayList;
import java.util.List;

public class AutoAnswer extends Module {

    public AutoAnswer() {
        super(Categories.Feature, "AutoAnswer", "AutoAnswer for messages",null);
        runInMainMenu=true;
    }

    public static ArrayList<MessageToSend>messagesToSend = new ArrayList<>();
    public static List<AutoAnswerBlock> messages = new ArrayList<>();
    private final AutoAnswerFactory factory = new AutoAnswerFactory();





    @EventHandler
    public void onPacket(PacketEvent.Receive event) {
        if(event.packet instanceof ClientboundSetTitleTextPacket title){
            mc.execute(() -> {
                for(AutoAnswerBlock instruction : messages){
                    if(instruction.getTypeSetting.get() == AutoAnswerBlock.GetTypes.Title) {
                        instruction.doMessage(title.text());
                    }
                }
            });
            return;
        }
        if(event.packet instanceof ClientboundSetSubtitleTextPacket title){
            mc.execute(() -> {
                for(AutoAnswerBlock instruction : messages){
                    if(instruction.getTypeSetting.get() == AutoAnswerBlock.GetTypes.SubTitle) {
                        instruction.doMessage(title.text());
                    }
                }
            });
            return;
        }
    }


    public void onGameMessage(Component message, boolean overlay){
        for(AutoAnswerBlock instruction : messages){
            if(instruction.getTypeSetting.get() == AutoAnswerBlock.GetTypes.Chat) {
                instruction.doMessage(message);
            }
        }
    }

    public CompoundTag toTag() {
        CompoundTag tag = super.toTag();

        ListTag list = new ListTag();
        for (AutoAnswerBlock instruction : messages) {
            CompoundTag mTag = new CompoundTag();
            mTag.putString("type", instruction.getTypeName());
            mTag.put("receive", instruction.toTag());


            list.add(mTag);
        }
        tag.put("receives", list);
        return tag;
    }

    public static List<AutoAnswerBlock> readInstructionsFromTag(CompoundTag tag, AutoAnswerFactory factory) {
        List<AutoAnswerBlock> receives = new ArrayList<>();
        ListTag list = tag.getListOrEmpty("receives");

        for (Tag tagII : list) {
            CompoundTag tagI = (CompoundTag) tagII;
            String type = tagI.getStringOr("type", "");
            AutoAnswerBlock instruction = factory.createInstruction(type);

            if (instruction != null) {
                CompoundTag instructionTag = (CompoundTag) tagI.get("receive");
                if (instructionTag != null) instruction.fromTag(instructionTag);
                receives.add(instruction);
            }
        }

        return receives;
    }
    public Module fromTag(CompoundTag tag) {
        super.fromTag(tag);

        messages.clear();
        messages = readInstructionsFromTag(tag, factory);

        return this;
    }

    @Override
    public WWidget getWidget(GuiTheme theme) {
        WVerticalList list = theme.verticalList();
        fillWidget(theme, list);
        return list;
    }

    private void fillWidget(GuiTheme theme, WVerticalList list) {
        list.clear();

        for (AutoAnswerBlock message : messages) {
            message.screen = screen;

            list.add(theme.settings(message.settings)).expandX();

            WContainer container = list.add(theme.horizontalList()).expandX().widget();


            WButton copy = container.add(theme.button("copy")).right().widget();
            copy.tooltip = "Duplicate message.";
            copy.action = () -> {
                messages.add(messages.indexOf(message), message.copy());
                fillWidget(theme, list);
            };

            WMinus remove = container.add(theme.minus()).right().widget();
            remove.tooltip = "Remove message.";
            remove.action = () -> {
                messages.remove(message);
                fillWidget(theme, list);
            };
        }

        if (!messages.isEmpty()) list.add(theme.horizontalSeparator()).expandX();

        WTable controls = list.add(theme.table()).expandX().widget();

        WButton createCommand = controls.add(theme.button("New autoreceive")).expandX().widget();
        createCommand.action = () -> {
            AutoAnswerBlock instruction = new AutoAnswerBlock();
            messages.add(instruction);
            fillWidget(theme, list);
        };

        WButton removeAll = controls.add(theme.button("Remove all messages")).expandX().widget();
        removeAll.action = () -> {
            messages.clear();
            fillWidget(theme, list);
        };
    }




    @EventHandler
    private void onTick(TickEvent.Post event) {

        if(messagesToSend.isEmpty())return;

        java.util.Iterator<MessageToSend> iterator = messagesToSend.iterator();

        while (iterator.hasNext()) {
            MessageToSend messageToSend = iterator.next();

            if (System.currentTimeMillis() - messageToSend.getTimeGet() > messageToSend.getTimeToWait()) {
                sendMessage(messageToSend.getText(),messageToSend.getType());
                iterator.remove();
            }
        }
    }


    @Override
    public void onActivate() {
        messagesToSend.clear();
    }

    @Override
    public void onDeactivate() {
        messagesToSend.clear();
    }

    private void sendMessage(String message, SendMessagesTypes type){
        if(mc==null || mc.player==null)return;
        //{
        switch(type) {
            case Command: {
                if (mc.getConnection() == null) return;
                mc.getConnection().sendCommand(message);
                break;
            }
            case Chat: {
                if (mc.getConnection() == null) return;
                mc.getConnection().sendChat(message);
                break;
            }
            case System:{
                mc.player.sendSystemMessage(Component.literal(message));
                break;
            }
        }
        //}
        mc.gui.hud.setTitle(Component.literal("Sent message").withStyle(ChatFormatting.GREEN));
        mc.gui.hud.setTimes(10, 70, 20);
    }


}
