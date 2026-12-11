package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    EditText gotInput;

    Button Equal,CButton,plus,minus,multiply,divide;
    Button nine,six,seven,eight,five,four,three,two,one,zero;

    int first,secont,ans;
    String pressed;
    boolean isEqual,isCal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Equal=findViewById(R.id.equalButton);
        CButton=findViewById(R.id.cButton);
        plus=findViewById(R.id.addButton);
        minus=findViewById(R.id.minusButton);
        multiply=findViewById(R.id.mulButton);
        divide=findViewById(R.id.divideButton);
        isCal=false;
        isEqual=false;
        gotInput=findViewById(R.id.num1);

        nine=findViewById(R.id.nineButton);
        eight=findViewById(R.id.eightButton);
        six=findViewById(R.id.sixButton);
        seven=findViewById(R.id.sevenButton);
        five=findViewById(R.id.fiveButton);
        four=findViewById(R.id.fourButton);
        three=findViewById(R.id.threeButton);
        two=findViewById(R.id.twoButton);
        one=findViewById(R.id.oneButton);
        zero=findViewById(R.id.zeroButton);



        one.setOnClickListener(v -> {
            if(isCal==false) {
                int num = Integer.parseInt(one.getText().toString());
                first = first * 10 + num;
                gotInput.setText(String.valueOf(first));
            }else{
                int num = Integer.parseInt(one.getText().toString());
                secont = secont * 10 + num;
                gotInput.setText(String.valueOf(secont));
            }
        });
        two.setOnClickListener(v -> {
            if(isCal==false) {
                int num = Integer.parseInt(two.getText().toString());
                first = first * 10 + num;
                gotInput.setText(String.valueOf(first));
            }else{
                int num = Integer.parseInt(two.getText().toString());
                secont = secont * 10 + num;
                gotInput.setText(String.valueOf(secont));
            }
        });
        three.setOnClickListener(v -> {
            if(isCal==false) {
                int num = Integer.parseInt(three.getText().toString());
                first = first * 10 + num;
                gotInput.setText(String.valueOf(first));
            }else{
                int num = Integer.parseInt(three.getText().toString());
                secont = secont * 10 + num;
                gotInput.setText(String.valueOf(secont));
            }
        });
        four.setOnClickListener(v -> {
            if(isCal==false) {
                int num = Integer.parseInt(four.getText().toString());
                first = first * 10 + num;
                gotInput.setText(String.valueOf(first));
            }else{
                int num = Integer.parseInt(four.getText().toString());
                secont = secont * 10 + num;
                gotInput.setText(String.valueOf(secont));
            }
        });
        five.setOnClickListener(v -> {
            if(isCal==false) {
                int num = Integer.parseInt(five.getText().toString());
                first = first * 10 + num;
                gotInput.setText(String.valueOf(first));
            }else{
                int num = Integer.parseInt(five.getText().toString());
                secont = secont * 10 + num;
                gotInput.setText(String.valueOf(secont));
            }
        });
        six.setOnClickListener(v -> {
            if(isCal==false) {
                int num = Integer.parseInt(six.getText().toString());
                first = first * 10 + num;
                gotInput.setText(String.valueOf(first));
            }else{
                int num = Integer.parseInt(six.getText().toString());
                secont = secont * 10 + num;
                gotInput.setText(String.valueOf(secont));
            }
        });
        seven.setOnClickListener(v -> {
            if(isCal==false) {
                int num = Integer.parseInt(seven.getText().toString());
                first = first * 10 + num;
                gotInput.setText(String.valueOf(first));
            }else{
                int num = Integer.parseInt(seven.getText().toString());
                secont = secont * 10 + num;
                gotInput.setText(String.valueOf(secont));
            }
        });
        eight.setOnClickListener(v -> {
            if(isCal==false) {
                int num = Integer.parseInt(eight.getText().toString());
                first = first * 10 + num;
                gotInput.setText(String.valueOf(first));
            }else{
                int num = Integer.parseInt(eight.getText().toString());
                secont = secont * 10 + num;
                gotInput.setText(String.valueOf(secont));
            }
        });
        nine.setOnClickListener(v -> {
            if(isCal==false) {
                int num = Integer.parseInt(nine.getText().toString());
                first = first * 10 + num;
                gotInput.setText(String.valueOf(first));
            }else{
                int num = Integer.parseInt(nine.getText().toString());
                secont = secont * 10 + num;
                gotInput.setText(String.valueOf(secont));
            }
        });
        zero.setOnClickListener(v -> {
            if(isCal==false) {
                int num = Integer.parseInt(zero.getText().toString());
                first = first * 10 + num;
                gotInput.setText(String.valueOf(first));
            }else{
                int num = Integer.parseInt(zero.getText().toString());
                secont = secont * 10 + num;
                gotInput.setText(String.valueOf(secont));
            }
        });


        Equal.setOnClickListener(v -> {
            isEqual=true;
            switch (pressed) {
                case "plus":
                    ans = first + secont;
                    gotInput.setText(String.valueOf(ans));
                    break;
                case "minus":
                    ans = first - secont;
                    gotInput.setText(String.valueOf(ans));
                    break;
                case "multiply":
                    ans = first * secont;
                    gotInput.setText(String.valueOf(ans));
                    break;
                case "divide":
                    if (secont != 0) {
                        ans = first / secont;
                        gotInput.setText(String.valueOf(ans));
                    } else {
                        gotInput.setText("Cannot divide by zero");
                    }
                    break;
            }
            first=ans;
        });
        //Reset everything
        CButton.setOnClickListener(v -> {
            first = 0;
            secont = 0;
            ans = 0;
            pressed = "";
            gotInput.setText("");
            isCal = false;
            isEqual = false;
        });
        plus.setOnClickListener(v -> {
            isCal=true;
            secont=0;
            pressed="plus";
            gotInput.setText("+");
        });
        minus.setOnClickListener(v -> {
            isCal=true;
            secont=0;
            pressed="minus";
            gotInput.setText("-");
        });
        multiply.setOnClickListener(v -> {
            isCal=true;
            secont=0;
            pressed="multiply";
            gotInput.setText("X");
        });
        divide.setOnClickListener(v -> {
            isCal=true;
            secont=0;
            pressed="divide";
            gotInput.setText("/");
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}