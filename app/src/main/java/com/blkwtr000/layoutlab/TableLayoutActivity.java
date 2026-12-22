package com.blkwtr000.layoutlab;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/**
 * 表格布局练习：TableLayout 菜单表。
 * stretchColumns 指定第 2 列（快捷键列）自动拉伸，表头用 layout_span 跨两列。
 */
public class TableLayoutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_table);
    }
}