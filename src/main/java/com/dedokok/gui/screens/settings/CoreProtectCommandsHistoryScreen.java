/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.dedokok.gui.screens.settings;

import com.dedokok.DedTools;
import com.dedokok.gui.GuiTheme;
import com.dedokok.gui.WindowScreen;
import com.dedokok.gui.utils.Cell;
import com.dedokok.gui.widgets.WLabel;
import com.dedokok.gui.widgets.WWidget;
import com.dedokok.gui.widgets.containers.WTable;
import com.dedokok.gui.widgets.containers.WVerticalList;
import com.dedokok.gui.widgets.input.WTextBox;
import com.dedokok.gui.widgets.pressable.WButton;
import com.dedokok.gui.widgets.pressable.WPressable;
import com.dedokok.renderer.Texture;
import com.dedokok.systems.config.Config;
import com.dedokok.utils.RegExUtils;
import com.dedokok.utils.classes.CoreProtect.HistoryRecordClass;
import com.dedokok.utils.classes.Vein;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.dedokok.DedTools.mc;
import static com.dedokok.systems.modules.Feature.CoreAuxProtectTweaks.connection;

public class CoreProtectCommandsHistoryScreen extends WindowScreen {

    private ArrayList<HistoryRecordClass>history = new ArrayList<>();

    private WVerticalList list;
    private final WTextBox filter;

    private String filterText = "";


    protected WTable table;

    public CoreProtectCommandsHistoryScreen(GuiTheme theme) {
        super(theme, "Select row");
        getHistories();
        filter = super.add(theme.textBox("")).minWidth(400).expandX().widget();
        filter.setFocused(true);
        filter.action = () -> {
            filterText = filter.get().trim();

            list.clear();
            initWidgets();
        };

        list = super.add(theme.verticalList()).expandX().widget();

    }

    @Override
    public <W extends WWidget> Cell<W> add(W widget) {
        return list.add(widget);
    }


    boolean afterReload = false;
    @Override
    public void initWidgets() {
        if(afterReload){
            int a = 0;
            a++;
            afterReload=false;
        }


        table = add(theme.table()).expandX().widget();

        initTable();

    }



    protected void initTable() {
        WTable left = abc(true);
    }


    protected void invalidateTable() {
        table.clear();
        initTable();
    }

    private WTable abc(boolean isLeft) {
        // Create
        Cell<WTable> cell = this.table.add(theme.table()).top();
        if (Config.get().syncListSettingWidths.get()) cell.group("sync-width");
        WTable table = cell.widget();

        //final int[] rowIdx = {0};
        if(history!=null) {
            history.forEach(t -> {
                if(!RegExUtils.isFind(t.command,filterText))return;
                //WWidget widget = getValueWidget(t);
                //if(widget!=null) {
                table.add(theme.label("" + t.id)).minWidth(60).expandX().widget();
                WTextBox textBox = table.add(theme.textBox(t.command)).minWidth(600).expandX().widget();
                textBox.enabled = false;
                table.add(theme.label("" + t.rowsAmount)).minWidth(60).expandX().widget();
                WButton button = table.add(theme.button("open")).minWidth(60).expandX().widget();
                button.action = () ->{
                    //if(screen==null)return;
                    CoreProtectHistoryRowScreen screen2 = new CoreProtectHistoryRowScreen(theme,t.id);
                    // screen2.onClosed(() -> );
                    mc.gui.setScreen(screen2);
                };

                WPressable button_remove = table.add(theme.minus()).expandCellX().right().widget();
                button_remove.action = () ->{
                    removeHistory(t);
                };
                table.row();
                //}
            });
        }


        if (!table.cells.isEmpty()){
            cell.expandX();
        }

        return table;
    }

    public void removeHistory(HistoryRecordClass record) {
        if(connection==null){
            DedTools.LOG.warn("connection is null");
            return;
        }
        Thread.startVirtualThread(() -> {
            history.remove(record);
            String sql = "DELETE FROM rows WHERE history_id = ?";
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setInt(1, record.id);
                pstmt.executeUpdate();

            } catch (SQLException e) {
                e.printStackTrace();
                return;
            }
            sql = "DELETE FROM history WHERE id = ?";
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setInt(1, record.id);
                pstmt.executeUpdate();

            } catch (SQLException e) {
                e.printStackTrace();
                return;
            }
            afterReload=true;
            mc.execute(() -> {
                invalidateTable();
            });
        });

    }

    protected String[] getValueNames(Vein value) {
        return new String[]{
                value.rows.getFirst().getUser(),
                //BuiltInRegistries.BLOCK.getKey(BuiltInRegistries.BLOCK.getValue(Identifier.parse(value.getBlock()))).toString(),
        };
    }

    public boolean isFind(String pattern_str,String value){
        try {
            String regex = pattern_str;
            Pattern pattern = Pattern.compile(regex);
            Matcher matcher = pattern.matcher(value);
            return matcher.find();
        }
        catch(Exception _){

        }
        return false;
    }


    public void getHistories(){
        if(connection==null){
            DedTools.LOG.warn("connection is null");
            return;
        }
       // ArrayList<HistoryRecordClass> monkeyList = new ArrayList<>();
        String sql = "SELECT * FROM history ORDER BY id DESC";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)){
            ResultSet rs = pstmt.executeQuery();
            while(rs.next()) {
                int id = rs.getInt("id");
                String command = rs.getString("command");
                int rows_amount = rs.getInt("rows_amount");

                //monkeyList.put(username,new MonkeyClass(jail_name,username, time_left, admin_username, reason,0));
                HistoryRecordClass history_obj = new HistoryRecordClass();
                history_obj.id = id;
                history_obj.command = command;
                history_obj.rowsAmount = rows_amount;
                //mc.execute(() -> {
                    history.add(history_obj);
                //});
            }
        } catch (SQLException e) {
            DedTools.LOG.warn("Не удалось получить список обезьян");
        }

        //return monkeyList;
    }
}
