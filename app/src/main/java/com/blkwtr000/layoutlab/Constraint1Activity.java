package com.blkwtr000.layoutlab;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * 约束布局练习一：计算器界面。
 * 16 个按键分为 4 行，每行是一条水平链（horizontal chain，spread），
 * 行与行之间通过 layout_constraintTop_toBottomOf 纵向串起来。
 */
public class Constraint1Activity extends AppCompatActivity implements View.OnClickListener {

    private final StringBuilder expression = new StringBuilder();
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_constraint1);
        tvResult = findViewById(R.id.tv_result);

        int[] keyIds = {
                R.id.b7, R.id.b8, R.id.b9, R.id.b_div,
                R.id.b4, R.id.b5, R.id.b6, R.id.b_mul,
                R.id.b1, R.id.b2, R.id.b3, R.id.b_sub,
                R.id.b_dot, R.id.b0, R.id.b_eq, R.id.b_add
        };
        for (int id : keyIds) {
            findViewById(id).setOnClickListener(this);
        }
        // 长按结果条清空，方便重新输入
        tvResult.setOnLongClickListener(v -> {
            expression.setLength(0);
            tvResult.setText(R.string.calc_result);
            Toast.makeText(this, "已清空", Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    @Override
    public void onClick(View v) {
        String key = ((Button) v).getText().toString();
        if ("=".equals(key)) {
            tvResult.setText(Calc.evaluate(expression.toString()));
            expression.setLength(0);
            return;
        }
        expression.append(key);
        tvResult.setText(expression);
    }
}