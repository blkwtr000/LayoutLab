package com.blkwtr000.layoutlab;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.switchmaterial.SwitchMaterial;

/**
 * 约束布局练习二：太空订票界面。
 * 顶部三个标签用 chain 等分，DCA / MARS 两个色块与中间的换向图标水平对齐，
 * One Way 胶囊与开关组成一行，星球图在剩余空间居中，DEPART 固定在底部。
 */
public class Constraint2Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_constraint2);

        TextView pillTrip = findViewById(R.id.pill_trip);
        SwitchMaterial switchTrip = findViewById(R.id.switch_trip);
        Button depart = findViewById(R.id.btn_depart);

        switchTrip.setOnCheckedChangeListener((view, checked) ->
                pillTrip.setText(checked ? R.string.trip_round : R.string.trip_one_way));

        depart.setOnClickListener(v ->
                Toast.makeText(this,
                        getString(R.string.depart_toast, pillTrip.getText().toString()),
                        Toast.LENGTH_SHORT).show());
    }
}