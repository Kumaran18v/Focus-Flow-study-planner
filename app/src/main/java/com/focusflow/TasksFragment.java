package com.focusflow;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;

import android.widget.LinearLayout;
import android.widget.TextView;
import com.focusflow.data.AppDatabase;
import com.focusflow.data.Task;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TasksFragment extends Fragment {
    private LinearLayout tasksContainer;
    private AppDatabase db;
    private final ExecutorService diskExecutor = Executors.newSingleThreadExecutor();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_task_list, container, false);
        
        tasksContainer = view.findViewById(R.id.tasks_container);
        db = AppDatabase.getDatabase(getContext());
        
        view.findViewById(R.id.btn_add_dummy_task).setOnClickListener(v -> {
            addDummyTask();
        });
        
        loadTasks();
        
        return view;
    }

    private void addDummyTask() {
        diskExecutor.execute(() -> {
            Task newTask = new Task("New Deep Focus Goal #" + (int)(Math.random() * 100));
            db.taskDao().insertTask(newTask);
            
            // Use view post to safely update UI on main thread without leaking Activity context
            if (tasksContainer != null) {
                tasksContainer.post(this::loadTasks);
            }
        });
    }

    private void loadTasks() {
        diskExecutor.execute(() -> {
            List<Task> tasks = db.taskDao().getAllTasks();

            if (tasksContainer != null) {
                tasksContainer.post(() -> {
                    if (!isAdded() || tasksContainer == null) {
                        return;
                    }
                    tasksContainer.removeAllViews();
                    for (Task task : tasks) {
                        addTaskView(task);
                    }
                });
            }
        });
    }

    private void addTaskView(Task task) {
        LayoutInflater inflater = LayoutInflater.from(getContext());
        MaterialCardView card = (MaterialCardView) inflater.inflate(R.layout.item_task_card, tasksContainer, false);
        TextView tv = card.findViewById(R.id.tv_task_title);
        tv.setText(task.title);
        tasksContainer.addView(card);
    }

    @Override
    public void onDestroyView() {
        tasksContainer = null;
        super.onDestroyView();
    }

    @Override
    public void onDestroy() {
        diskExecutor.shutdown();
        super.onDestroy();
    }
}
