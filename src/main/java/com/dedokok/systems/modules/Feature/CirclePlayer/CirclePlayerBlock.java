package com.dedokok.systems.modules.Feature.CirclePlayer;

import com.dedokok.gui.WidgetScreen;
import com.dedokok.settings.*;
import com.dedokok.systems.modules.Feature.CirclePlayerCommand;
import com.dedokok.utils.RegExUtils;
import com.dedokok.utils.misc.ISerializable;
import com.dedokok.utils.render.color.SettingColor;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

import java.util.Optional;

import static com.dedokok.DedTools.mc;

public class CirclePlayerBlock implements ISerializable<CirclePlayerBlock> {
    public final Settings settings = new Settings();
    public static final String type = "AutoReceive";
    public WidgetScreen screen = null;

    public CirclePlayerBlock() {}


    protected final SettingGroup sgGeneral = settings.createGroup("Sends");
    public boolean enabled = true;
    public void enable(){
        enabled=!enabled;
    }

    public final Setting<String> commandSetting = sgGeneral.add(new StringSetting.Builder()
            .name("send-string")
            .description("What you need to send (%nickname% will be replaced with target name)")
            .defaultValue("msg %nickname% hello")
            .build()
    );
    public final Setting<CirclePlayerCommand.MessageTypes> sendTypeSetting = sgGeneral.add(new EnumSetting.Builder<CirclePlayerCommand.MessageTypes>()
            .name("send-type")
            .description("What type of string need to send")
            .defaultValue(CirclePlayerCommand.MessageTypes.Command)
            .build()
    );


    @Override
    public CompoundTag toTag() {
        CompoundTag tag = new CompoundTag();
        tag.put("settings", settings.toTag());

        return tag;
    }

    public void reload(){
        if(screen==null)return;
        screen.reload();
    }




    @Override
    public CirclePlayerBlock fromTag(CompoundTag tag) {
        CompoundTag settingsTag = (CompoundTag) tag.get("settings");
        if (settingsTag != null) settings.fromTag(settingsTag);

        return this;
    }

    public String getTypeName() {
        return type;
    }

    public CirclePlayerBlock copy() {
        return new CirclePlayerBlock().fromTag(toTag());
    }
}
