package com.focusflow;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.widget.ImageView;
import android.widget.TextView;

public class CompleteFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_session_complete, container, false);
        
        view.findViewById(R.id.btn_done).setOnClickListener(v -> 
            Navigation.findNavController(v).popBackStack(R.id.homeFragment, false)
        );
        
        return view;
    }
}
