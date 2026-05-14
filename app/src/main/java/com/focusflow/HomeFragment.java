package com.focusflow;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.os.CountDownTimer;
import android.widget.ProgressBar;
import android.widget.Button;
import android.widget.TextView;
import java.util.Locale;

public class HomeFragment extends Fragment {
    private static final long FOCUS_DURATION_MILLIS = 1_500_000L;

    private TextView tvTimer;
    private Button btnStart;
    private CountDownTimer countDownTimer;
    private boolean isTimerRunning = false;
    private long timeLeftInMillis = FOCUS_DURATION_MILLIS; // 25 minutes
    private ProgressBar progressTimer;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        
        tvTimer = view.findViewById(R.id.tv_timer);
        btnStart = view.findViewById(R.id.btn_start_timer);
        progressTimer = view.findViewById(R.id.progress_timer);
        updateCountDownText();
        
        btnStart.setOnClickListener(v -> {
            if (isTimerRunning) {
                stopTimer();
            } else {
                startTimer();
            }
        });
        
        return view;
    }

    private void startTimer() {
        // Initialize and start a CountDownTimer for the given focus duration
        countDownTimer = new CountDownTimer(timeLeftInMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeftInMillis = millisUntilFinished;
                updateCountDownText();
                updateProgressBar();
            }

            @Override
            public void onFinish() {
                isTimerRunning = false;
                countDownTimer = null;
                timeLeftInMillis = FOCUS_DURATION_MILLIS;
                btnStart.setText("START DEEP FOCUS");
                
                // Safely navigate to the complete screen if the fragment is still attached
                if (isAdded() && getView() != null) {
                    Navigation.findNavController(getView()).navigate(R.id.action_home_to_complete);
                }
            }
        }.start();

        isTimerRunning = true;
        btnStart.setText("GIVE UP");
    }

    private void stopTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
            countDownTimer = null;
        }
        isTimerRunning = false;
        timeLeftInMillis = FOCUS_DURATION_MILLIS;
        updateCountDownText();
        updateProgressBar();
        btnStart.setText("START DEEP FOCUS");
    }

    private void updateCountDownText() {
        int minutes = (int) (timeLeftInMillis / 1000) / 60;
        int seconds = (int) (timeLeftInMillis / 1000) % 60;
        String timeLeftFormatted = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds);
        tvTimer.setText(timeLeftFormatted);
    }
    
    private void updateProgressBar() {
        if (progressTimer != null) {
            int progress = (int) ((float) timeLeftInMillis / FOCUS_DURATION_MILLIS * 100);
            progressTimer.setProgress(progress);
        }
    }

    @Override
    public void onDestroyView() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
            countDownTimer = null;
        }
        isTimerRunning = false;
        tvTimer = null;
        btnStart = null;
        super.onDestroyView();
    }
}
