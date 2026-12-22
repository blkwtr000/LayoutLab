package com.blkwtr000.layoutlab;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/**
 * 线性布局练习：4 列 × 4 行网格。
 * 结构上是一个水平 LinearLayout 内嵌 4 个竖直 LinearLayout，
 * 每列 layout_weight 均为 1，单元格再纵向等分，因此得到整齐的 4×4 表格。
 */
public class LinearLayoutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_linear);
    }
}