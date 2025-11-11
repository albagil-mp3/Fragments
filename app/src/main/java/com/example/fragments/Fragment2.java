package com.example.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class Fragment2 extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment2, container, false);

        Button btnFragment1 = view.findViewById(R.id.btn_fragment1);
        Button btnFragment2 = view.findViewById(R.id.btn_fragment2);

        // Botón para ir al Fragmento 1
        btnFragment1.setOnClickListener(v -> {
            if (getActivity() != null) {
                ((MainActivity) getActivity()).loadFragment(new Fragment1());
            }
        });

        // Botón para ir al Fragmento 2 (ya estamos aquí)
        btnFragment2.setOnClickListener(v -> {
            if (getActivity() != null) {
                ((MainActivity) getActivity()).loadFragment(new Fragment2());
            }
        });

        return view;
    }
}

