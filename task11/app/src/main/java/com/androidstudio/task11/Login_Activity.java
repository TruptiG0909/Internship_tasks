package com.androidstudio.task11;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Login_Activity extends AppCompatActivity {
    SharedPreferences preferences;
    SharedPreferences.Editor editor;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        preferences= PreferenceManager.getDefaultSharedPreferences(Login_Activity.this);
        editor = preferences.edit();
        boolean isLogin= preferences.getBoolean("isLogin",false);
        if(isLogin)
        {
            Intent i=new Intent(Login_Activity.this,HomeActivity.class);
            startActivity(i);
            finish();
        }

        EditText etLogin_username,etLogin_Password;
        CheckBox cbLogin_ShowPassword;
        Button btnLogin;
        TextView tvLogin_Signin;

        etLogin_username=findViewById(R.id.etLogin_username);
        etLogin_Password=findViewById(R.id.etLogin_Password);
        btnLogin=findViewById(R.id.btnLogin);
        tvLogin_Signin=findViewById(R.id.tvLogin_Signin);
        cbLogin_ShowPassword=findViewById(R.id.cbLogin_ShowPassword);

        cbLogin_ShowPassword.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if(isChecked)
                {
                    etLogin_Password.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                }
                else
                {
                    etLogin_Password.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
            }
        });

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String entered_user = etLogin_username.getText().toString();
                String entered_password = etLogin_Password.getText().toString();

                String saved_username = preferences.getString("username", "");
                String saved_password = preferences.getString("password", "");

                if(entered_user.isEmpty())
                {
                    etLogin_username.setError("Enter username");
                }
                else if(entered_password.isEmpty())
                {
                    etLogin_Password.setError("Enter password");
                }
                else if(entered_user.equals(saved_username) && entered_password.equals(saved_password))
                {
                    editor.putBoolean("isLogin", true);
                    editor.apply();

                    Toast.makeText(Login_Activity.this, " Login Successfull ", Toast.LENGTH_SHORT).show();

                    Intent i=new Intent(Login_Activity.this, HomeActivity.class);

                    startActivity(i);
                    finish();
                }
                else
                {
                    etLogin_username.setError("Invalid username");
                    etLogin_Password.setError("Invalid Password");
                    Toast.makeText(Login_Activity.this,"User Must be Registered first to login",Toast.LENGTH_SHORT).show();
                }
            }
        });
        tvLogin_Signin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Login_Activity.this,Registration_Activity.class);
                startActivity(i);
                finish();
            }
        });
    }
}