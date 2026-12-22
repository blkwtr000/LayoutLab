package com.blkwtr000.layoutlab;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Objects;

/**
 * 实验二入口：列出四个布局练习，点击进入对应界面。
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bind(R.id.btn_linear, LinearLayoutActivity.class);
        bind(R.id.btn_table, TableLayoutActivity.class);
        bind(R.id.btn_constraint1, Constraint1Activity.class);
        bind(R.id.btn_constraint2, Constraint2Activity.class);
    }

    private void bind(int viewId, final Class<?> target) {
        View view = findViewById(viewId);
        view.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, Objects.requireNonNull(target))));
    }
}