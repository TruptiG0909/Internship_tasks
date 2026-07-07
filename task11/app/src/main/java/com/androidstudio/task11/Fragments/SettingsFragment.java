package com.androidstudio.task11.Fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import com.androidstudio.task11.R;

public class SettingsFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_settings, container, false);
        Toast.makeText(getActivity(), "Settings opened", Toast.LENGTH_SHORT).show();

        ImageView ivHelp_Support,ivFeedback_Query,ivTerms_conditons,ivAbout;

        ivHelp_Support=view.findViewById(R.id.ivHelp_Support);
        ivFeedback_Query=view.findViewById(R.id.ivFeedback_Query);
        ivTerms_conditons=view.findViewById(R.id.ivTerms_conditons);
        ivAbout=view.findViewById(R.id.ivAbout);

        ivHelp_Support.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getActivity(),"Help & Support is clicked", Toast.LENGTH_SHORT).show();;
            }
        });

        ivFeedback_Query.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getActivity(),"Feedback & Support Clicked",Toast.LENGTH_SHORT).show();
            }
        });

        ivTerms_conditons.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getActivity(),"Term & Condiotions is Clicked",Toast.LENGTH_SHORT).show();
            }
        });

        ivAbout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getActivity(),"About is Clicked",Toast.LENGTH_SHORT).show();
            }
        });
        return view;
    }
}