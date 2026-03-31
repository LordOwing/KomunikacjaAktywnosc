package com.example.komunikacjaaktywno;


import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FirstFragment extends Fragment {

    private TextView textFromActivity;

    public FirstFragment() {
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_first, container, false);

        textFromActivity = view.findViewById(R.id.textFromActivity);

        return view;
    }


    public void updateText(String newText) {
        if (textFromActivity != null) {
            textFromActivity.setText(newText);
        }
    }
}