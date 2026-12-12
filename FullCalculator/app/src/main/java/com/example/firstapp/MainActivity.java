package com.example.firstapp;

import android.os.Bundle;
//import android.view.View;
import android.widget.Button;
import android.widget.EditText;
//import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText gotInput;

    Button Equal,CButton,plus,minus,multiply,divide;
    Button nine,six,seven,eight,five,four,three,two,one,zero;

    double first,secont,ans;
    int count=0;
    String presign="",pressed;
    boolean isCal;

    void CalledByZtN(int num){
        if(!isCal) {
            first = first * 10 + num;
            gotInput.setText(String.valueOf((int)first));
        }else{
            secont = secont * 10 + num;
            gotInput.setText(String.valueOf((int)secont));
        }
    }
    public void CallForCont(String pre){
        switch (pre) {
            case "plus":
                ans = first + secont;
                gotInput.setText(String.valueOf((int)ans));
                break;
            case "minus":
                ans = first - secont;
                gotInput.setText(String.valueOf((int)ans));
                break;
            case "multiply":
                ans = first * secont;
                gotInput.setText(String.valueOf((int)ans));
                break;
            case "divide":
                if (secont != 0) {
                    ans= first/secont;
                    gotInput.setText(String.valueOf(ans));
                } else {
                    gotInput.setText(String.valueOf("Cannot divide by zero"));
                }
                break;
        }
        first=ans;
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        Equal=findViewById(R.id.equalButton);
        CButton=findViewById(R.id.cButton);
        plus=findViewById(R.id.addButton);
        minus=findViewById(R.id.minusButton);
        multiply=findViewById(R.id.mulButton);
        divide=findViewById(R.id.divideButton);
        isCal=false;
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

        one.setOnClickListener(v -> CalledByZtN(1));
        two.setOnClickListener(v -> CalledByZtN(2));
        three.setOnClickListener(v -> CalledByZtN(3));
        four.setOnClickListener(v -> CalledByZtN(4));
        five.setOnClickListener(v -> CalledByZtN(5));
        six.setOnClickListener(v -> CalledByZtN(6));
        seven.setOnClickListener(v -> CalledByZtN(7));
        eight.setOnClickListener(v -> CalledByZtN(8));
        nine.setOnClickListener(v -> CalledByZtN(9));
        zero.setOnClickListener(v -> CalledByZtN(0));


        Equal.setOnClickListener(v -> {
            switch (pressed) {
                case "plus":
                    ans = first + secont;
                    gotInput.setText(String.valueOf((int)ans));
                    break;
                case "minus":
                    ans = first - secont;
                    gotInput.setText(String.valueOf((int)ans));
                    break;
                case "multiply":
                    ans = first * secont;
                    gotInput.setText(String.valueOf((int)ans));
                    break;
                case "divide":
                    if (secont != 0) {
                        ans= first/secont;
                        gotInput.setText(String.valueOf(ans));
                    } else {
                        gotInput.setText(String.valueOf("Cannot divide by zero"));
                    }
                    break;
            }
            count=0;
            first=ans;
        });
        //Reset everything
        CButton.setOnClickListener(v -> {
            first = 0;
            secont = 0;
            count=0;
            ans = 0;
            pressed = "";
            presign = "";
            gotInput.setText("");
            isCal = false;
        });
        plus.setOnClickListener(v -> {
            count++;
            isCal=true;
            if(count>1){
                presign=pressed;
                CallForCont(presign);
            }
            secont=0;
            pressed="plus";
            gotInput.setText("+");
        });
        minus.setOnClickListener(v -> {
            count++;
            isCal=true;
            if(count>1){
                presign=pressed;
                CallForCont(presign);
            }
            secont=0;
            pressed="minus";
            gotInput.setText("-");
        });
        multiply.setOnClickListener(v -> {
            count++;
            isCal=true;
            if(count>1){
                presign=pressed;
                CallForCont(presign);
            }
            secont=0;
            pressed="multiply";
            gotInput.setText("X");
        });
        divide.setOnClickListener(v -> {
            count++;
            isCal=true;
            if(count>1){
                presign=pressed;
                CallForCont(presign);
            }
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