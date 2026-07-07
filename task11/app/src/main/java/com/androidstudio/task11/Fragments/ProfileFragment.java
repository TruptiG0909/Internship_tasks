package com.androidstudio.task11.Fragments;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.fragment.app.Fragment;

import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.androidstudio.task11.R;

public class ProfileFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_profile, container, false);
        Toast.makeText(getActivity(),"Profile Opened",Toast.LENGTH_SHORT).show();

       EditText etFragmentUsername, etFragmentEmailID, etFragmentPhoneNumber,etFragmentPassword;
       Button btnFragmentSaveChanges;

        etFragmentUsername=view.findViewById(R.id.etFragmentUsername);
        etFragmentEmailID =view.findViewById(R.id.etFragmentEmailID);
        etFragmentPhoneNumber =view.findViewById(R.id.etFragmentPhoneNumber);
        etFragmentPassword=view.findViewById(R.id.etFragmentPassword);
        btnFragmentSaveChanges =view.findViewById(R.id.btnFragmentSaveChanges);

        SharedPreferences preferences;
        preferences= PreferenceManager.getDefaultSharedPreferences(getActivity());
        String username = preferences.getString("username", "");
        String phone = preferences.getString("phone", "");
        String email = preferences.getString("email","");
        String password =preferences.getString("password","");

        etFragmentUsername.setText(username);
        etFragmentPhoneNumber.setText(phone);
        etFragmentEmailID.setText(email);
        etFragmentPassword.setText(password);

        btnFragmentSaveChanges.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                String updatedUsername = etFragmentUsername.getText().toString();
                String updatedEmail = etFragmentEmailID.getText().toString();
                String updatedPhone = etFragmentPhoneNumber.getText().toString();
                String updatedPassword = etFragmentPassword.getText().toString();

                SharedPreferences preferences =
                        PreferenceManager.getDefaultSharedPreferences(getActivity());
                SharedPreferences.Editor editor = preferences.edit();

                editor.putString("username", updatedUsername);
                editor.putString("email", updatedEmail);
                editor.putString("phone", updatedPhone);
                editor.putString("password", updatedPassword);

                editor.apply();

                Toast.makeText(getActivity(), "Profile Updated Successfully", Toast.LENGTH_SHORT).show();
            }
    });
        return view;

    }
}