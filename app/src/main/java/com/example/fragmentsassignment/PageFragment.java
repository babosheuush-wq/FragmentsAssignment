package com.example.fragmentsassignment;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/** Fragment بسيط بيعرض نص، وبنستخدمه لكل الصفحات. */
public class PageFragment extends Fragment {

    private static final String ARG_TEXT = "text";

    public PageFragment() {
        super(R.layout.fragment_page);
    }

    public static PageFragment newInstance(String text) {
        PageFragment fragment = new PageFragment();
        Bundle args = new Bundle();
        args.putString(ARG_TEXT, text);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        TextView textView = view.findViewById(R.id.textView);
        textView.setText(requireArguments().getString(ARG_TEXT));
    }
}
