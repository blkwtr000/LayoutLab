package com.blkwtr000.layoutlab.compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp

/** 一条待办任务 */
data class Task(val id: Int, val text: String, val done: Boolean)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                TaskScreen()
            }
        }
    }
}

/**
 * Compose 任务列表：
 * 初始 3 项、已完成 1 项；点“添加任务”追加“复习 LazyColumn”；
 * 勾选后完成数与文字删除线同步变化。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskScreen() {
    var tasks by remember {
        mutableStateOf(
            listOf(
                Task(1, "完成实验二四个布局练习", true),
                Task(2, "复习 ConstraintLayout 约束链", false),
                Task(3, "把工程推送到 GitHub", false)
            )
        )
    }
    var nextId by remember { mutableStateOf(4) }
    val doneCount = tasks.count { it.done }

    Scaffold(
        topBar = { TopAppBar(title = { Text("任务清单") }) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Text(
                text = "共 ${tasks.size} 项 · 已完成 $doneCount 项",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(Modifier.height(12.dp))

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                items(tasks, key = { it.id }) { task ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = task.done,
                            onCheckedChange = { checked ->
                                tasks = tasks.map {
                                    if (it.id == task.id) it.copy(done = checked) else it
                                }
                            }
                        )
                        Text(
                            text = task.text,
                            style = MaterialTheme.typography.bodyLarge,
                            textDecoration = if (task.done) {
                                TextDecoration.LineThrough
                            } else {
                                TextDecoration.None
                            }
                        )
                    }
                }
            }

            Spacer(Modifier.height(12.dp))
            Button(
                onClick = {
                    tasks = tasks + Task(nextId, "复习 LazyColumn", false)
                    nextId += 1
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("添加任务")
            }
        }
    }
}