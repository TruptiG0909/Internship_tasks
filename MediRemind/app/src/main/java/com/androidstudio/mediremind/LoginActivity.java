package com.androidstudio.mediremind;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.LocusId;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    String username,password;
    int i;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        preferences= PreferenceManager.getDefaultSharedPreferences(LoginActivity.this);
        editor = preferences.edit();
        boolean isLogin= preferences.getBoolean("isLogin",false);
        if(isLogin)
        {
            Intent i=new Intent(LoginActivity.this,HomeActivity.class);
            startActivity(i);
            finish();
        }

        EditText etLoginUser, etLoginPassword;
        CheckBox cbLoginHidePassword;
        Button btnLoginUser,btnLoginCreateNewAcc;

        etLoginUser= findViewById(R.id.etLoginUser);
        etLoginPassword =findViewById(R.id.etLoginPassword);
        cbLoginHidePassword= findViewById(R.id.cbLoginHidePassword);
        btnLoginUser= findViewById(R.id.btnLoginUser);
        btnLoginCreateNewAcc=findViewById(R.id.btnLoginCreateNewAcc);

        btnLoginUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                //String username password la initializ kel etLoginUser and etloginPassword ni.

                username = etLoginUser.getText().toString();
                password = etLoginPassword.getText().toString();
                boolean Userupper =false,
                        Userlower=false,
                        Userdigit=false,
                        Userspecial_symbol=false;

                //for username field checking

                for(i=0; i<username.length(); i++)
                {
                 char ch=username.charAt(i);
                 if(Character.isUpperCase(ch))
                 {
                     Userupper=true;
                 }
                 else if(Character.isLowerCase(ch))
                 {
                     Userlower=true;
                 } 
                 else if (Character.isDigit(ch)) 
                 {
                     Userdigit=true;
                 }
                 else
                 {
                     Userspecial_symbol=true;
                 }
                }

                boolean Passwordupper =false,
                        Passwordlower=false,
                        Passworddigit=false,
                        Passwordspecial_symbol=false;

                //for password field checking

                for(i=0; i<password.length(); i++)
                {
                char ch=password.charAt(i);
                if(Character.isUpperCase(ch))
                {
                    Passwordupper=true;
                }
                else if (Character.isLowerCase(ch))
                {
                 Passwordlower=true;
                }
                else if (Character.isDigit(ch))
                {
                 Passworddigit=true;
                }
                else {
                    Passwordspecial_symbol=true;
                }
                }

//for checking upper, lower, digit and special symbol conditions

             if(Userupper && Userlower && Userdigit && Userspecial_symbol
                     && Passwordupper && Passwordlower && Passworddigit && Passwordspecial_symbol)
             {
                 Toast.makeText(LoginActivity.this, " Login Successfull ", Toast.LENGTH_SHORT).show();
                  editor.putBoolean("isLogin",true).commit();

                 Intent i=new Intent(LoginActivity.this, HomeActivity.class);
                 startActivity(i);
                 finish();
             }
             else if (username.isEmpty() || username.length()<8)
             {
             etLoginUser.setError("Please Enter the Username with minimum 8 characters.");
             }
             else if (password.isEmpty() || password.length()<8)
             {
               etLoginPassword.setError("Please Enter the Password with minimum of length 8.");
             }
             else
             {
                 etLoginUser.setError("Field must contain 1 uppercase,1 lowercase, 1 digit & 1 symbol.");
                 etLoginPassword.setError("Field must contain 1 uppercase,1 lowercase, 1 digit & 1 symbol.");

             }
            }
        });
        cbLoginHidePassword.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener()
                {
                    @Override
                    public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                        if(isChecked){
                            etLoginPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                        }
                        else
                        {
                            etLoginPassword.setTransformationMethod((PasswordTransformationMethod.getInstance()));

                        }
                    }
                }

        );

        btnLoginCreateNewAcc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(LoginActivity.this, RegistrationActivity.class);
                startActivity(i);
            }
        });
    }



}
                /*if(etLoginUser.getText().toString().isEmpty()){
                    etLoginUser.setError("Please Enter The Username");
                }
                else if(etLoginUser.getText().toString().length()<8)
                {
                    etLoginUser.setError("Username must be greater than 8 letters");
                }
               else if(etLoginPassword.getText().toString().isEmpty())
                {
                    etLoginPassword.setError("Please Enter The Password");
                }
                else if(etLoginPassword.getText().toString().length()<8 )
                {
                    etLoginPassword.setError("Password Must be greater than 8");
                }
                else
                {
                    Toast.makeText(LoginActivity.this, " Login Successfull \n Welcome To MediRemind", Toast.LENGTH_SHORT).show();
                    Intent i=new Intent(LoginActivity.this,DashboardActivity.class);
                    startActivity(i);
                    finish();
                }

*/
