package com.androidstudio.task11;

import android.content.Intent;
import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceManager;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;

import android.content.SharedPreferences;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Registration_Activity extends AppCompatActivity {

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        preferences= PreferenceManager.getDefaultSharedPreferences(Registration_Activity.this);
        editor =preferences.edit();

        EditText etRegistration_username , etRegistration_EmailID,etRegistration_Phone,etRegistration_Password,etRegistration_ConfirmPassword;
             Button btnRegistration_Signup;
             TextView tvRegistrationLogIn;
             CheckBox cbRegistrationShowPassword;

        etRegistration_username =findViewById(R.id.etRegistration_username);
        etRegistration_EmailID=findViewById(R.id.etRegistration_EmailID);
        etRegistration_Phone=findViewById(R.id.etRegistration_Phone);
        etRegistration_Password=findViewById(R.id.etRegistration_Password);
        etRegistration_ConfirmPassword=findViewById(R.id.etRegistration_ConfirmPassword);
        btnRegistration_Signup=findViewById(R.id.btnRegistration_Signup);
        tvRegistrationLogIn =findViewById(R.id.tvRegistrationLogIn);
        cbRegistrationShowPassword=findViewById(R.id.cbRegistrationShowPassword);

        tvRegistrationLogIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent i=new Intent(Registration_Activity.this, Login_Activity.class);
                startActivity(i);
                finish();
            }
        });

        cbRegistrationShowPassword.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked)
            {
                if(isChecked)
                {
                    etRegistration_Password.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                    etRegistration_ConfirmPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());

                }else
                {
                    etRegistration_Password.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    etRegistration_ConfirmPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
            }
        });

        btnRegistration_Signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String  phone= etRegistration_Phone.getText().toString();
                String email =etRegistration_EmailID.getText().toString();
                String username =etRegistration_username.getText().toString();
                String password= etRegistration_Password.getText().toString();
                String confirm_password= etRegistration_ConfirmPassword.getText().toString();

                if(username.length() < 8|| username.isEmpty())
                {
                    etRegistration_username.setError("Please Enter the Valid Username ");
                }
                else if (phone.length() != 10 )
                {
                    etRegistration_Phone.setError("Invalid Phone Number.");
                }
                else if (password.isEmpty())
                {
                    etRegistration_Password.setError("Please Enter the password");
                }
                else if (password.length() < 8)
                {
                    etRegistration_Password.setError("Password is too short");
                }
                else if(email.isEmpty())
                {
                    etRegistration_EmailID.setError("Please Enter the Email");
                } else if (confirm_password.isEmpty())
                {
                etRegistration_ConfirmPassword.setError("Please Enter THe Password");
                }
                else if (!confirm_password.equals(password) )
                {
                    etRegistration_ConfirmPassword.setError("Incorrect Password");
                }
                else
                {
                    editor.clear();
                    editor.putString("username", username);
                    editor.putString("password", password);
                    editor.putString("email",email);
                    editor.putString("phone",phone);
                    editor.apply();

                    Toast.makeText( Registration_Activity.this,"Registration Successful", Toast.LENGTH_SHORT).show();

                    Intent i=new Intent(Registration_Activity.this, Login_Activity.class);
                    startActivity(i);
                    finish();
                }
            }
        });
    }
}