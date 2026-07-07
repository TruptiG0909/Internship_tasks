package com.androidstudio.mediremind;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegistrationActivity extends AppCompatActivity {

    String user_id, phone,password,confirmpassword;
    int i;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        EditText etRegistrationName,etRegistrationPhone,etRegistrationEmail,etRegistrationUsername,etRegistrationPassword,etRegistrationConfirmPassword;
        Button btnRegistration;
        TextView tvRegistrationLogin;

        etRegistrationName=findViewById(R.id.etRegistrationName);
        etRegistrationPhone=findViewById(R.id.etRegistrationPhone);
        etRegistrationEmail=findViewById(R.id.etRegistrationEmail);
        etRegistrationUsername=findViewById(R.id.etRegistrationUsername);
        etRegistrationPassword=findViewById(R.id.etRegistrationPassword);
        etRegistrationConfirmPassword=findViewById(R.id.etRegistrationConfirmPassword);
        btnRegistration=findViewById(R.id.btnRegistration);
        tvRegistrationLogin=findViewById(R.id.tvRegistrationLogin);

        btnRegistration.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                user_id=etRegistrationUsername.getText().toString();
                boolean upper=false,lower=false,digit=false,special_symbol=false;
                
                phone=etRegistrationPhone.getText().toString();
                password=etRegistrationPassword.getText().toString();
                confirmpassword= etRegistrationConfirmPassword.getText().toString();
                
                for(i=0;i<user_id.length();i++)
                {
                    char ch=user_id.charAt(i);
                    if(Character.isUpperCase(ch))
                    {
                        upper=true;
                    } else if (Character.isLowerCase(ch))
                    {
                     lower=true;
                    } else if (Character.isDigit(ch))
                    {
                     digit=true;
                    }else
                    {
                        special_symbol=true;
                    }
                }

                if(!password .equals(confirmpassword))
                {
                    etRegistrationConfirmPassword.setError("incorrect password");
                }
                else if (phone.length()<10)
                {
                 etRegistrationPhone.setError("Please Enter a valid no.");
                } else if (!upper || !lower || !digit || !special_symbol)
                {
                    etRegistrationUsername.setError("userID must contain 1 uppercase, 1lowercase, 1digit & 1special symbol");
                } else
                {
                    Toast.makeText(RegistrationActivity.this,"Registration successfull",Toast.LENGTH_SHORT).show();
                }
            }
        });

     tvRegistrationLogin.setOnClickListener(new View.OnClickListener() {
         @Override
         public void onClick(View v) {
             Intent i=new Intent(RegistrationActivity.this,LoginActivity.class);
             startActivity(i);
             finish();

         }
     });
    }
}