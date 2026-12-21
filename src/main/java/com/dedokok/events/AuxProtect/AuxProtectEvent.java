package com.dedokok.events.AuxProtect;

import com.dedokok.DedTools;
import com.dedokok.events.Cancellable;
import com.dedokok.utils.classes.CoreProtect.MessagesTypes;
import net.minecraft.network.chat.Component;

public class AuxProtectEvent {
    public static class Message extends Cancellable {
        protected static final Message INSTANCE = new Message();
        public MessagesTypes type;

        public Component message;
        public String username;
        public Long time;
        public String item;
        public String entity;
        public String text;
        public Integer amount;
        public String inventory;
        public Double damage;
        public Integer x;
        public Integer y;
        public Integer z;
        public String world;
        public Integer pitch;
        public Integer yaw;
        public Integer pageNow;
        public Integer pageMax;

        public static Message get(MessagesTypes type, Component message, String username, Long time,
                                  String item, String entity, String text, Integer amount,
                                  String inventory, Double damage, Integer x, Integer y, Integer z,
                                  String world, Integer pitch, Integer yaw,
                                  Integer pageNow, Integer pageMax) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.item = item;
            INSTANCE.entity = entity;
            INSTANCE.text = text;
            INSTANCE.amount = amount;
            INSTANCE.inventory = inventory;
            INSTANCE.damage = damage;
            INSTANCE.x = x;
            INSTANCE.y = y;
            INSTANCE.z = z;
            INSTANCE.pitch = pitch;
            INSTANCE.yaw = yaw;
            INSTANCE.world = world;
            INSTANCE.pageNow = pageNow;
            INSTANCE.pageMax = pageMax;
            return INSTANCE;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static final class Builder {
            private MessagesTypes type;
            private Component message;
            private String username;
            private Long time;
            private String item;
            private String entity;
            private String text;
            private Integer amount;
            private String inventory;
            private Double damage;
            private Integer x;
            private Integer y;
            private Integer z;
            private String world;
            private Integer pitch;
            private Integer yaw;
            private Integer pageNow;
            private Integer pageMax;

            public Builder type(MessagesTypes v){ this.type = v; return this; }
            public Builder message(Component v){ this.message = v; return this; }
            public Builder username(String v){ this.username = v; return this; }
            public Builder time(Long v){ this.time = v; return this; }
            public Builder item(String v){ this.item = v; return this; }
            public Builder entity(String v){ this.entity = v; return this; }
            public Builder text(String v){ this.text = v; return this; }
            public Builder amount(Integer v){ this.amount = v; return this; }
            public Builder inventory(String v){ this.inventory = v; return this; }
            public Builder damage(Double v){ this.damage = v; return this; }
            public Builder x(Integer v){ this.x = v; return this; }
            public Builder y(Integer v){ this.y = v; return this; }
            public Builder z(Integer v){ this.z = v; return this; }
            public Builder world(String v){ this.world = v; return this; }
            public Builder pitch(Integer v){ this.pitch = v; return this; }
            public Builder yaw(Integer v){ this.yaw = v; return this; }
            public Builder pageNow(Integer v){ this.pageNow = v; return this; }
            public Builder pageMax(Integer v){ this.pageMax = v; return this; }

            public Message build() {
                return Message.get(
                        type, message, username, time,
                        item, entity, text, amount,
                        inventory, damage, x, y, z,
                        world, pitch, yaw, pageNow, pageMax
                );
            }
        }
    }

    public static class Row extends Cancellable {
        protected static final Row INSTANCE = new Row();
        public MessagesTypes type;

        public Component message;
        public String username;
        public Long time;
        public String item;
        public String target_entity;
        public String text;
        public Integer amount;
        public String inventory;
        public Double damage;

        public static Row get(MessagesTypes type, Component message, String username, Long time, String item, String entity, String text, Integer amount, String inventory, Double damage) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.item = item;
            INSTANCE.target_entity = entity;
            INSTANCE.text = text;
            INSTANCE.amount = amount;
            INSTANCE.inventory = inventory;
            INSTANCE.damage = damage;
            DedTools.EVENT_BUS.post(Message.builder()
                    .type(type).message(message).username(username).time(time)
                    .item(item).entity(entity).text(text).amount(amount)
                    .inventory(inventory).damage(damage)
                    .build()
            );
            return INSTANCE;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static final class Builder {
            private MessagesTypes type;
            private Component message;
            private String username;
            private Long time;
            private String item;
            private String entity;
            private String text;
            private Integer amount;
            private String inventory;
            private Double damage;

            public Builder type(MessagesTypes v){ this.type = v; return this; }
            public Builder message(Component v){ this.message = v; return this; }
            public Builder username(String v){ this.username = v; return this; }
            public Builder time(Long v){ this.time = v; return this; }
            public Builder item(String v){ this.item = v; return this; }
            public Builder entity(String v){ this.entity = v; return this; }
            public Builder text(String v){ this.text = v; return this; }
            public Builder amount(Integer v){ this.amount = v; return this; }
            public Builder inventory(String v){ this.inventory = v; return this; }
            public Builder damage(Double v){ this.damage = v; return this; }

            public Row build() {
                return Row.get(
                        type, message, username, time,
                        item, entity, text, amount,
                        inventory, damage
                );
            }
        }
    }



    public static class RowBucket extends Cancellable {
        protected static final RowBucket INSTANCE = new RowBucket();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String fish;
        public int count;
        public static RowBucket get(MessagesTypes type, Component message, String username, long time, String fish, int count) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.fish = fish;
            INSTANCE.count = count;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time)
                    .entity(fish).amount(count)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowBucketPlace extends Cancellable {
        protected static final RowBucketPlace INSTANCE = new RowBucketPlace();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String fish;
        public int count;
        public static RowBucketPlace get(MessagesTypes type, Component message, String username, long time,  String fish, int count) {
            RowBucket.get(type,message,username,time,fish,count);
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.fish = fish;
            INSTANCE.count = count;
            DedTools.EVENT_BUS.post(RowBucket.get(type,message,username,time,fish,count));
            return INSTANCE;
        }
    }

    public static class RowBucketBreak extends Cancellable {
        protected static final RowBucketBreak INSTANCE = new RowBucketBreak();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String fish;
        public int count;
        public static RowBucketBreak get(MessagesTypes type, Component message, String username, long time,  String fish, int count) {
            RowBucketBreak.get(type,message,username,time,fish,count);
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.fish = fish;
            INSTANCE.count = count;
            DedTools.EVENT_BUS.post(RowBucket.get(type,message,username,time,fish,count));
            return INSTANCE;
        }
    }

    public static class RowElytra extends Cancellable {
        protected static final RowElytra INSTANCE = new RowElytra();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public static RowElytra get(MessagesTypes type, Component message, String username, long time) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowElytraStart extends Cancellable {
        protected static final RowElytraStart INSTANCE = new RowElytraStart();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public static RowElytraStart get(MessagesTypes type, Component message, String username, long time) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            DedTools.EVENT_BUS.post(RowElytra.get(type,message,username,time));
            return INSTANCE;
        }
    }

    public static class RowElytraStop extends Cancellable {
        protected static final RowElytraStop INSTANCE = new RowElytraStop();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public static RowElytraStop get(MessagesTypes type, Component message, String username, long time) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            DedTools.EVENT_BUS.post(RowElytra.get(type,message,username,time));
            return INSTANCE;
        }
    }

    public static class RowEntity extends Cancellable {
        protected static final RowEntity INSTANCE = new RowEntity();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String entity;
        public static RowEntity get(MessagesTypes type, Component message, String username, long time, String entity) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.entity = entity;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time).entity(entity)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowEntityPlace extends Cancellable {
        protected static final RowEntityPlace INSTANCE = new RowEntityPlace();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String entity;
        public static RowEntityPlace get(MessagesTypes type, Component message, String username, long time,  String entity) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.entity = entity;
            DedTools.EVENT_BUS.post(RowEntity.get(type,message,username,time,entity));
            return INSTANCE;
        }
    }

    public static class RowEntityBreak extends Cancellable {
        protected static final RowEntityBreak INSTANCE = new RowEntityBreak();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String entity;
        public static RowEntityBreak get(MessagesTypes type, Component message, String username, long time,  String entity) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.entity = entity;
            DedTools.EVENT_BUS.post(RowEntity.get(type,message,username,time,entity));
            return INSTANCE;
        }
    }

    public static class RowInv extends Cancellable {
        protected static final RowInv INSTANCE = new RowInv();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String inventory;
        public int items_count;
        public static RowInv get(MessagesTypes type, Component message, String username, long time,  String inventory, int items_count) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.inventory = inventory;
            INSTANCE.items_count = items_count;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time)
                    .inventory(inventory).amount(items_count)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowInvPlus extends Cancellable {
        protected static final RowInvPlus INSTANCE = new RowInvPlus();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String inventory;
        public int items_count;
        public static RowInvPlus get(MessagesTypes type, Component message, String username, long time,   String inventory, int items_count) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.inventory = inventory;
            INSTANCE.items_count = items_count;
            DedTools.EVENT_BUS.post(RowInv.get(type,message,username,time,inventory,items_count));
            return INSTANCE;
        }
    }

    public static class RowInvBreak extends Cancellable {
        protected static final RowInvBreak INSTANCE = new RowInvBreak();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String inventory;
        public int items_count;
        public static RowInvBreak get(MessagesTypes type, Component message, String username, long time,  String inventory, int items_count) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.inventory = inventory;
            INSTANCE.items_count = items_count;
            DedTools.EVENT_BUS.post(RowInv.get(type,message,username,time,inventory,items_count));
            return INSTANCE;
        }
    }

    public static class RowInventory extends Cancellable {
        protected static final RowInventory INSTANCE = new RowInventory();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public static RowInventory get(MessagesTypes type, Component message, String username, long time) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowInventoryJoin extends Cancellable {
        protected static final RowInventoryJoin INSTANCE = new RowInventoryJoin();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public static RowInventoryJoin get(MessagesTypes type, Component message, String username, long time) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            DedTools.EVENT_BUS.post(RowInventory.get(type,message,username,time));
            return INSTANCE;
        }
    }

    public static class RowInventoryQuit extends Cancellable {
        protected static final RowInventoryQuit INSTANCE = new RowInventoryQuit();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public static RowInventoryQuit get(MessagesTypes type, Component message, String username, long time) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            DedTools.EVENT_BUS.post(RowInventory.get(type,message,username,time));
            return INSTANCE;
        }
    }

    public static class RowItemframe extends Cancellable {
        protected static final RowItemframe INSTANCE = new RowItemframe();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String item;
        public int count;
        public static RowItemframe get(MessagesTypes type, Component message, String username, long time, String item, int count) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.item = item;
            INSTANCE.count = count;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time)
                    .item(item).amount(count)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowItemframePlus extends Cancellable {
        protected static final RowItemframePlus INSTANCE = new RowItemframePlus();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String item;
        public int count;
        public static RowItemframePlus get(MessagesTypes type, Component message, String username, long time, String item, int count) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.item = item;
            INSTANCE.count = count;
            DedTools.EVENT_BUS.post(RowItemframe.get(type,message,username,time,item,count));
            return INSTANCE;
        }

    }

    public static class RowItemframeMinus extends Cancellable {
        protected static final RowItemframeMinus INSTANCE = new RowItemframeMinus();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String item;
        public int count;
        public static RowItemframeMinus get(MessagesTypes type, Component message, String username, long time,  String item, int count) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.item = item;
            INSTANCE.count = count;
            DedTools.EVENT_BUS.post(RowItemframe.get(type,message,username,time,item,count));

            return INSTANCE;
        }
    }

    public static class RowLeash extends Cancellable {
        protected static final RowLeash INSTANCE = new RowLeash();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String entity;
        public static RowLeash get(MessagesTypes type, Component message, String username, long time, String entity) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.entity = entity;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time)
                    .entity(entity)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowLeashPlus extends Cancellable {
        protected static final RowLeashPlus INSTANCE = new RowLeashPlus();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String entity;
        public static RowLeashPlus get(MessagesTypes type, Component message, String username, long time, String entity) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.entity = entity;
            DedTools.EVENT_BUS.post(RowLeash.get(type,message,username,time,entity));
            return INSTANCE;
        }
    }

    public static class RowLeashMinus extends Cancellable {
        protected static final RowLeashMinus INSTANCE = new RowLeashMinus();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String entity;
        public static RowLeashMinus get(MessagesTypes type, Component message, String username, long time, String entity) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.entity = entity;
            DedTools.EVENT_BUS.post(RowLeash.get(type,message,username,time,entity));
            return INSTANCE;
        }
    }

    public static class RowMount extends Cancellable {
        protected static final RowMount INSTANCE = new RowMount();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String entity;
        public static RowMount get(MessagesTypes type, Component message, String username, long time, String entity) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.entity = entity;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time)
                    .entity(entity)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowMountPlus extends Cancellable {
        protected static final RowMountPlus INSTANCE = new RowMountPlus();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String entity;
        public static RowMountPlus get(MessagesTypes type, Component message, String username, long time, String entity) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.entity = entity;
            DedTools.EVENT_BUS.post(RowMount.get(type,message,username,time,entity));
            return INSTANCE;
        }
    }

    public static class RowMountMinus extends Cancellable {
        protected static final RowMountMinus INSTANCE = new RowMountMinus();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String entity;
        public static RowMountMinus get(MessagesTypes type, Component message, String username, long time, String entity) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.entity = entity;
            DedTools.EVENT_BUS.post(RowMount.get(type,message,username,time,entity));
            return INSTANCE;
        }
    }

    public static class RowPluginload extends Cancellable {
        protected static final RowPluginload INSTANCE = new RowPluginload();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String plugin;
        public static RowPluginload get(MessagesTypes type, Component message, String username, long time, String plugin) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.plugin = plugin;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time)
                    .text(plugin)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowPluginloadPlus extends Cancellable {
        protected static final RowPluginloadPlus INSTANCE = new RowPluginloadPlus();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String plugin;
        public static RowPluginloadPlus get(MessagesTypes type, Component message, String username, long time, String plugin) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.plugin = plugin;
            DedTools.EVENT_BUS.post(RowPluginload.get(type,message,username,time,plugin));
            return INSTANCE;
        }
    }

    public static class RowPluginloadMinus extends Cancellable {
        protected static final RowPluginloadMinus INSTANCE = new RowPluginloadMinus();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String plugin;
        public static RowPluginloadMinus get(MessagesTypes type, Component message, String username, long time, String plugin) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.plugin = plugin;
            DedTools.EVENT_BUS.post(RowPluginload.get(type,message,username,time,plugin));
            return INSTANCE;
        }
    }

    public static class RowSession extends Cancellable {
        protected static final RowSession INSTANCE = new RowSession();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public static RowSession get(MessagesTypes type, Component message, String username, long time) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time)
                    .build()
            );
            return INSTANCE;
        }
    }
    public static class RowSessionIn extends Cancellable {
        protected static final RowSessionIn INSTANCE = new RowSessionIn();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public static RowSessionIn get(MessagesTypes type, Component message, String username, long time) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            DedTools.EVENT_BUS.post(RowSession.get(type,message,username,time));
            return INSTANCE;
        }
    }
    public static class RowSessionOut extends Cancellable {
        protected static final RowSessionOut INSTANCE = new RowSessionOut();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public static RowSessionOut get(MessagesTypes type, Component message, String username, long time) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            DedTools.EVENT_BUS.post(RowSession.get(type,message,username,time));
            return INSTANCE;
        }
    }

    public static class RowTP extends Cancellable {
        protected static final RowTP INSTANCE = new RowTP();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public static RowTP get(MessagesTypes type, Component message, String username, long time) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowTPOn extends Cancellable {
        protected static final RowTPOn INSTANCE = new RowTPOn();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public static RowTPOn get(MessagesTypes type, Component message, String username, long time) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            DedTools.EVENT_BUS.post(RowTP.get(type,message,username,time));
            return INSTANCE;
        }
    }

    public static class RowTPFrom extends Cancellable {
        protected static final RowTPFrom INSTANCE = new RowTPFrom();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public static RowTPFrom get(MessagesTypes type, Component message, String username, long time) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            DedTools.EVENT_BUS.post(RowTP.get(type,message,username,time));
            return INSTANCE;
        }
    }

    public static class RowAnvil extends Cancellable {
        protected static final RowAnvil INSTANCE = new RowAnvil();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String item;
        public static RowAnvil get(MessagesTypes type, Component message, String username, long time, String item) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.item = item;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time).item(item)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowBreakItem extends Cancellable {
        protected static final RowBreakItem INSTANCE = new RowBreakItem();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String item;
        public int count;
        public double damage;
        public static RowBreakItem get(MessagesTypes type, Component message, String username, long time, String item, int count, double damage) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.item = item;
            INSTANCE.count = count;
            INSTANCE.damage = damage;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time)
                    .item(item).amount(count).damage(damage)
                    .build()
            );
            return INSTANCE;
        }
    }


    public static class RowBreakItemCount extends Cancellable {
        protected static final RowBreakItemCount INSTANCE = new RowBreakItemCount();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String item;
        public int count;
        public static RowBreakItemCount get(MessagesTypes type, Component message, String username, long time, String item,  int count) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.item = item;
            INSTANCE.count = count;
            DedTools.EVENT_BUS.post(RowBreakItem.get(type,message,username,time,item,count,-1));
            return INSTANCE;
        }
    }

    public static class RowBreakItemCountDamage extends Cancellable {
        protected static final RowBreakItemCountDamage INSTANCE = new RowBreakItemCountDamage();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String item;
        public int count;
        public double damage;
        public static RowBreakItemCountDamage get(MessagesTypes type, Component message, String username, long time,  String item, int count, double damage) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.item = item;
            INSTANCE.count=count;
            INSTANCE.damage = damage;
            DedTools.EVENT_BUS.post(RowBreakItem.get(type,message,username,time,item,count,damage));
            return INSTANCE;
        }
    }

    public static class RowChat extends Cancellable {
        protected static final RowChat INSTANCE = new RowChat();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String message_text;
        public static RowChat get(MessagesTypes type, Component message, String username, long time, String message_text) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.message_text = message_text;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time).text(message_text)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowCommand extends Cancellable {
        protected static final RowCommand INSTANCE = new RowCommand();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String command;
        public static RowCommand get(MessagesTypes type, Component message, String username, long time,  String command) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.command=command;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time).text(command)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowConsume extends Cancellable {
        protected static final RowConsume INSTANCE = new RowConsume();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String food;
        public static RowConsume get(MessagesTypes type, Component message, String username, long time,  String food) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.food = food;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time).item(food)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowCraft extends Cancellable {
        protected static final RowCraft INSTANCE = new RowCraft();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String item;
        public int count;
        public static RowCraft get(MessagesTypes type, Component message, String username, long time,  String item, int count) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.item = item;
            INSTANCE.count = count;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time).item(item).amount(count)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowDrop extends Cancellable {
        protected static final RowDrop INSTANCE = new RowDrop();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String item;
        public int count;
        public static RowDrop get(MessagesTypes type, Component message, String username, long time, String item, int count) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.item = item;
            INSTANCE.count = count;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time).item(item).amount(count)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowEnchant extends Cancellable {
        protected static final RowEnchant INSTANCE = new RowEnchant();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String item;
        public int count;
        public double damage;
        public static RowEnchant get(MessagesTypes type, Component message, String username, long time, String item, int count, double damage) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.item = item;
            INSTANCE.count = count;
            INSTANCE.damage = damage;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time)
                    .amount(count).damage(damage)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowEnchantCountDamage extends Cancellable {
        protected static final RowEnchantCountDamage INSTANCE = new RowEnchantCountDamage();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String item;
        public int count;
        public double damage;
        public static RowEnchantCountDamage get(MessagesTypes type, Component message, String username, long time, String item, int count, double damage) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.item = item;
            INSTANCE.count = count;
            INSTANCE.damage = damage;
            DedTools.EVENT_BUS.post(RowEnchant.get(type, message, username, time,item, count, damage));
            return INSTANCE;
        }
    }

    public static class RowEnchantCount extends Cancellable {
        protected static final RowEnchantCount INSTANCE = new RowEnchantCount();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String item;
        public int count;
        public static RowEnchantCount get(MessagesTypes type, Component message, String username, long time, String item, int count) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.item = item;
            INSTANCE.count = count;
            DedTools.EVENT_BUS.post(RowEnchant.get(type, message, username, time, item, count, -1));
            return INSTANCE;
        }
    }

    public static class RowExplode extends Cancellable {
        protected static final RowExplode INSTANCE = new RowExplode();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String boom_entity;
        public static RowExplode get(MessagesTypes type, Component message, String username, long time,  String boom_entity) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.boom_entity = boom_entity;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time).entity(boom_entity)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowGamemode extends Cancellable {
        protected static final RowGamemode INSTANCE = new RowGamemode();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String gamemode;
        public static RowGamemode get(MessagesTypes type, Component message, String username, long time, String gamemode) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.gamemode = gamemode;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time).text(gamemode)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowGrab extends Cancellable {
        protected static final RowGrab INSTANCE = new RowGrab();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String item;
        public static RowGrab get(MessagesTypes type, Component message, String username, long time, String item) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.item = item;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time).item(item)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowHurt extends Cancellable {
        protected static final RowHurt INSTANCE = new RowHurt();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String target_entity;
        public String reason;
        public double damage;
        public static RowHurt get(MessagesTypes type, Component message, String username, long time, String target_entity, String reason, double damage) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.target_entity = target_entity;
            INSTANCE.reason = reason;
            INSTANCE.damage = damage;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time)
                    .entity(target_entity).text(reason).damage(damage)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowIP extends Cancellable {
        protected static final RowIP INSTANCE = new RowIP();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String ip;
        public static RowIP get(MessagesTypes type, Component message, String username, long time, String ip) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.ip = ip;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time).text(ip)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowKick extends Cancellable {
        protected static final RowKick INSTANCE = new RowKick();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String reason;
        public static RowKick get(MessagesTypes type, Component message, String username, long time, String reason) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.reason = reason;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time).text(reason)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowKill extends Cancellable {
        protected static final RowKill INSTANCE = new RowKill();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String target_entity;
        public double hp;
        public String weapon;
        public static RowKill get(MessagesTypes type, Component message, String username, long time, String target_entity, double hp, String weapon) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.target_entity = target_entity;
            INSTANCE.hp = hp;
            INSTANCE.weapon = weapon;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time)
                    .entity(target_entity).damage(hp).text(weapon)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowKill_HP extends Cancellable {
        protected static final RowKill_HP INSTANCE = new RowKill_HP();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String target_entity;
        public double hp;
        public static RowKill_HP get(MessagesTypes type, Component message, String username, long time, String target_entity, double hp) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.target_entity = target_entity;
            INSTANCE.hp = hp;
            DedTools.EVENT_BUS.post(RowKill.get(type,message,username,time,target_entity,hp,null));
            return INSTANCE;
        }
    }

    public static class RowKill_WeaponHP extends Cancellable {
        protected static final RowKill_WeaponHP INSTANCE = new RowKill_WeaponHP();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String target_entity;
        public double hp;
        public String weapon;
        public static RowKill_WeaponHP get(MessagesTypes type, Component message, String username, long time,  String target_entity, double hp, String weapon) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.target_entity = target_entity;
            INSTANCE.hp = hp;
            INSTANCE.weapon = weapon;
            DedTools.EVENT_BUS.post(RowKill.get(type,message,username,time,target_entity,hp,weapon));
            return INSTANCE;
        }
    }

    public static class RowKill_WeaponHPView extends Cancellable {
        protected static final RowKill_WeaponHPView INSTANCE = new RowKill_WeaponHPView();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String target_entity;
        public double hp;
        public String weapon;
        public static RowKill_WeaponHPView get(MessagesTypes type, Component message, String username, long time, String target_entity, double hp, String weapon) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.target_entity = target_entity;
            INSTANCE.hp = hp;
            INSTANCE.weapon = weapon;
            DedTools.EVENT_BUS.post(RowKill.get(type,message,username,time,target_entity,hp,weapon));
            return INSTANCE;
        }
    }

    public static class RowLand extends Cancellable {
        protected static final RowLand INSTANCE = new RowLand();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String entity;
        public static RowLand get(MessagesTypes type, Component message, String username, long time,  String entity) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.entity = entity;
            return INSTANCE;
        }
    }

    public static class RowLaunch extends Cancellable {
        protected static final RowLaunch INSTANCE = new RowLaunch();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String entity;
        public int count;
        public static RowLaunch get(MessagesTypes type, Component message, String username, long time, String entity, int count) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.entity = entity;
            INSTANCE.count = count;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time)
                    .entity(entity).amount(count)
                    .build()
            );
            return INSTANCE;
        }
    }
    public static class RowLaunchJust extends Cancellable {
        protected static final RowLaunchJust INSTANCE = new RowLaunchJust();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String entity;
        public static RowLaunchJust get(MessagesTypes type, Component message, String username, long time, String entity) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.entity = entity;
            DedTools.EVENT_BUS.post(RowLaunch.get(type,message,username,time,entity,-1));
            return INSTANCE;
        }
    }


    public static class RowLaunch_ViewCount extends Cancellable {
        protected static final RowLaunch_ViewCount INSTANCE = new RowLaunch_ViewCount();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String entity;
        public int count;
        public static RowLaunch_ViewCount get(MessagesTypes type, Component message, String username, long time, String entity, int count) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.entity = entity;
            INSTANCE.count = count;
            DedTools.EVENT_BUS.post(RowLaunch.get(type,message,username,time,entity,count));
            return INSTANCE;
        }
    }

    public static class RowLightning extends Cancellable {
        protected static final RowLightning INSTANCE = new RowLightning();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public static RowLightning get(MessagesTypes type, Component message, String username, long time) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            return INSTANCE;
        }
    }

    public static class RowNametag extends Cancellable {
        protected static final RowNametag INSTANCE = new RowNametag();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String entity;
        public String name;
        public static RowNametag get(MessagesTypes type, Component message, String username, long time,  String entity, String name) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.entity = entity;
            INSTANCE.name = name;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time)
                    .entity(entity).text(name)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowPickup extends Cancellable {
        protected static final RowPickup INSTANCE = new RowPickup();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String item;
        public int count;
        public static RowPickup get(MessagesTypes type, Component message, String username, long time, String item, int count) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.item = item;
            INSTANCE.count = count;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time)
                    .item(item).amount(count)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowPos extends Cancellable {
        protected static final RowPos INSTANCE = new RowPos();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public static RowPos get(MessagesTypes type, Component message, String username, long time) {
            //Row.get(type,message,username,time,null,null,null,null,null);
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time)
                    .build()
            );
            return INSTANCE;
        }
    }
//    private static void post(Cancellable event) {
//        DedTools.EVENT_BUS.post(event);
//    }

    public static class RowRaidSpawn extends Cancellable {
        protected static final RowRaidSpawn INSTANCE = new RowRaidSpawn();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String entity;
        public static RowRaidSpawn get(MessagesTypes type, Component message, String username, long time, String entity) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.entity = entity;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time).entity(entity)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowRaidTrigger extends Cancellable {
        protected static final RowRaidTrigger INSTANCE = new RowRaidTrigger();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public static RowRaidTrigger get(MessagesTypes type, Component message, String username, long time) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowRespawn extends Cancellable {
        protected static final RowRespawn INSTANCE = new RowRespawn();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public static RowRespawn get(MessagesTypes type, Component message, String username, long time) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowSmith extends Cancellable {
        protected static final RowSmith INSTANCE = new RowSmith();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String level;
        public String item;
        public static RowSmith get(MessagesTypes type, Component message, String username, long time,  String level, String item) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.level = level;
            INSTANCE.item = item;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time)
                    .text(level).item(item)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowTame extends Cancellable {
        protected static final RowTame INSTANCE = new RowTame();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String entity;
        public static RowTame get(MessagesTypes type, Component message, String username, long time,  String entity) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.entity = entity;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time).entity(entity)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowTotem extends Cancellable {
        protected static final RowTotem INSTANCE = new RowTotem();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public static RowTotem get(MessagesTypes type, Component message, String username, long time) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time)
                    .build()
            );
            return INSTANCE;
        }
    }

    public static class RowUsername extends Cancellable {
        protected static final RowUsername INSTANCE = new RowUsername();
        public MessagesTypes type;
        public Component message;
        public String username;
        public long time;
        public String new_username;
        public static RowUsername get(MessagesTypes type, Component message, String username, long time,  String new_username) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.username = username;
            INSTANCE.time = time;
            INSTANCE.new_username = new_username;
            DedTools.EVENT_BUS.post(Row.builder()
                    .type(type).message(message).username(username).time(time).text(new_username)
                    .build()
            );
            return INSTANCE;
        }
    }


    //system
    public static class System extends Cancellable {
        protected static final System INSTANCE = new System();
        public MessagesTypes type;
        public Component message;
        public Integer x;
        public Integer y;
        public Integer z;
        public String world;
        public Integer pitch;
        public Integer yaw;
        public Integer pageNow;
        public Integer pageMax;

        public static System get(MessagesTypes type, Component message, Integer x, Integer y, Integer z, String world, Integer pitch, Integer yaw, Integer pageNow, Integer pageMax) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.x = x;
            INSTANCE.y = y;
            INSTANCE.z = z;
            INSTANCE.pitch = pitch;
            INSTANCE.yaw = yaw;
            INSTANCE.world = world;
            INSTANCE.pageNow = pageNow;
            INSTANCE.pageMax = pageMax;
            DedTools.EVENT_BUS.post(Message.builder()
                            .type(type).message(message).x(x).y(y).z(z).pitch(pitch)
                            .yaw(yaw).world(world).pageNow(pageNow).pageMax(pageMax)
                            .build()
            );

            return INSTANCE;
        }
    }

    //systemCords
    public static class SystemCords extends Cancellable {
        protected static final SystemCords INSTANCE = new SystemCords();
        public MessagesTypes type;
        public Component message;
        public int x;
        public int y;
        public int z;
        public String world;
        public int pitch;
        public int yaw;

        public static SystemCords get(MessagesTypes type, Component message, int x, int y, int z, String world, int pitch, int yaw) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.x = x;
            INSTANCE.y = y;
            INSTANCE.z = z;
            INSTANCE.world = world;
            INSTANCE.pitch = pitch;
            INSTANCE.yaw = yaw;
            return INSTANCE;
        }
    }


    //systemCordsJust
    public static class SystemCordsJust extends Cancellable {
        protected static final SystemCordsJust INSTANCE = new SystemCordsJust();
        public MessagesTypes type;
        public Component message;
        public int x;
        public int y;
        public int z;
        public int pitch;
        public int yaw;
        public String world;

        public static SystemCordsJust get(MessagesTypes type, Component message, int x, int y, int z, String world) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.x = x;
            INSTANCE.y = y;
            INSTANCE.z = z;
            INSTANCE.world = world;
            return INSTANCE;
        }
    }


    //systemCordsPitchYaw
    public static class SystemCordsPitchYaw extends Cancellable {
        protected static final SystemCordsPitchYaw INSTANCE = new SystemCordsPitchYaw();
        public MessagesTypes type;
        public Component message;
        public int x;
        public int y;
        public int z;
        public String world;
        public int pitch;
        public int yaw;

        public static SystemCordsPitchYaw get(MessagesTypes type, Component message, int x, int y, int z, String world, int pitch, int yaw) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.x = x;
            INSTANCE.y = y;
            INSTANCE.z = z;
            INSTANCE.world = world;
            INSTANCE.pitch = pitch;
            INSTANCE.yaw = yaw;

            return INSTANCE;
        }
    }

    //systemPages
    public static class SystemPages extends Cancellable {
        protected static final SystemPages INSTANCE = new SystemPages();
        public MessagesTypes type;
        public Component message;
        public int pageNow;
        public int pageMin;
        public int pageMax;
        public static SystemPages get(MessagesTypes type, Component message, int pageNow, int pageMax) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.pageNow = pageNow;
            INSTANCE.pageMax = pageMax;
            return INSTANCE;
        }
    }

    //systemPages
    public static class SystemPagesNext extends Cancellable {
        protected static final SystemPagesNext INSTANCE = new SystemPagesNext();
        public MessagesTypes type;
        public Component message;
        public int pageNow;
        public int pageMin;
        public int pageMax;
        public static SystemPagesNext get(MessagesTypes type, Component message, int pageNow, int pageMax) {            INSTANCE.setCancelled(false);
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.pageNow = pageNow;
            INSTANCE.pageMax = pageMax;
            return INSTANCE;
        }
    }
    //systemPages
    public static class SystemPagesBack extends Cancellable {
        protected static final SystemPagesBack INSTANCE = new SystemPagesBack();
        public MessagesTypes type;
        public Component message;
        public int pageNow;
        public int pageMin;
        public int pageMax;
        public static SystemPagesBack get(MessagesTypes type, Component message, int pageNow, int pageMax) {            INSTANCE.setCancelled(false);
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.pageNow = pageNow;
            INSTANCE.pageMax = pageMax;
            return INSTANCE;
        }
    }
    //systemPages
    public static class SystemPagesBoth extends Cancellable {
        protected static final SystemPagesBoth INSTANCE = new SystemPagesBoth();
        public MessagesTypes type;
        public Component message;
        public int pageNow;
        public int pageMax;
        public static SystemPagesBoth get(MessagesTypes type, Component message, int pageNow, int pageMax) {            INSTANCE.setCancelled(false);
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            INSTANCE.pageNow = pageNow;
            INSTANCE.pageMax = pageMax;
            return INSTANCE;
        }
    }

    //systemNothingFound
    public static class SystemNothingFound extends Cancellable {
        protected static final SystemNothingFound INSTANCE = new SystemNothingFound();
        public MessagesTypes type;
        public Component message;
        public static SystemNothingFound get(MessagesTypes type, Component message) {            INSTANCE.setCancelled(false);
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            return INSTANCE;
        }
    }


    //systemSearching
    public static class SystemSearching extends Cancellable {
        protected static final SystemSearching INSTANCE = new SystemSearching();
        public MessagesTypes type;
        public Component message;
        public static SystemSearching get(MessagesTypes type, Component message) {            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            return INSTANCE;
        }
    }

    //APsystemResults
    public static class SystemResults extends Cancellable {
        protected static final SystemResults INSTANCE = new SystemResults();
        public MessagesTypes type;
        public Component message;
        public static SystemResults get(MessagesTypes type, Component message) {
            INSTANCE.setCancelled(false);
            INSTANCE.type = type;
            INSTANCE.message = message;
            return INSTANCE;
        }
    }
}
