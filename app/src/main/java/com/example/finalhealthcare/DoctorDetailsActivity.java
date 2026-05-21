package com.example.finalhealthcare;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.HashMap;

public class DoctorDetailsActivity extends AppCompatActivity {
    private String [][] doctor_details1 =
            {
                    {"Doctor Name : Ajit Saste","Hospital Address : indore","Exp : 5yrs" , "Mobile No:9898989898","600"},
                    {"Doctor Name : Prasad pawar ","Hospital Address : indore","Exp : 15yrs" , "Mobile No:7878787878","900"},
                    {"Doctor Name : Swapnil kale","Hospital Address : pune","Exp : 8yrs" , "Mobile No:6767676767","300"},
                    {"Doctor Name : Deepak Deshmukh","Hospital Address : Bombay","Exp : 6yrs" , "Mobile No:3434343434","500"},
                    {"Doctor Name : Ashok panda","Hospital Address : Bhopal","Exp : 7yrs" , "Mobile No:9090908765","800"}
            };
    private String [][] doctor_details2 =
            {
                    {"Doctor Name : Neelam patil","Hospital Address : Indore","Exp : 5yrs" , "Mobile No:9898989898","600"},
                    {"Doctor Name : Swati pawar ","Hospital Address : Bhopal","Exp : 15yrs" , "Mobile No:7878787878","900"},
                    {"Doctor Name : Neeraja Kale","Hospital Address : pune","Exp : 8yrs" , "Mobile No:6767676767","300"},
                    {"Doctor Name : Mayuri Deshmukh","Hospital Address : Delhi","Exp : 6yrs" , "Mobile No:3434343434","500"},
                    {"Doctor Name : Minakshi panda","Hospital Address : Indore","Exp : 7yrs" , "Mobile No:9090908765","800"}
            };
    private String [][] doctor_details3 =
            {
                    {"Doctor Name : Seema patil","Hospital Address : Indore","Exp : 5yrs" , "Mobile No:9898989898","600"},
                    {"Doctor Name : pankaj parab ","Hospital Address : Bhopal","Exp : 15yrs" , "Mobile No:7878787878","900"},
                    {"Doctor Name : Monish jain" ,"Hospital Address : pune","Exp : 8yrs" , "Mobile No:6767676767","300"},
                    {"Doctor Name : Vishal Deshmukh","Hospital Address : Sagar","Exp : 6yrs" , "Mobile No:3434343434","500"},
                    {"Doctor Name : Shrikant panda","Hospital Address : Nagpur","Exp : 7yrs" , "Mobile No:9090908765","800"}
            };
    private String [][] doctor_details4 =
            {
                    {"Doctor Name : Amol Gawade","Hospital Address : Indore","Exp : 5yrs" , "Mobile No:9898989898","600"},
                    {"Doctor Name : prasad pawar ","Hospital Address : Indore","Exp : 15yrs" , "Mobile No:7878787878","900"},
                    {"Doctor Name : Nilesh kale","Hospital Address : pune","Exp : 8yrs" , "Mobile No:6767676767","300"},
                    {"Doctor Name : Deepak Deshpande","Hospital Address : Jaipur","Exp : 6yrs" , "Mobile No:3434343434","500"},
                    {"Doctor Name : Ashok Singh","Hospital Address : Sagar","Exp : 7yrs" , "Mobile No:9090908765","800"}
            };
    private String [][] doctor_details5 =
            {
                    {"Doctor Name : Nilesh Borate","Hospital Address : Indore","Exp : 5yrs" , "Mobile No:9898989898","1200"},
                    {"Doctor Name : Pamkaj Pawar ","Hospital Address : Bhopal","Exp : 15yrs" , "Mobile No:7878787878","1900"},
                    {"Doctor Name : Swapnil lele","Hospital Address : pune","Exp : 8yrs" , "Mobile No:6767676767","1600"},
                    {"Doctor Name : Deepak kumar","Hospital Address : Indore","Exp : 6yrs" , "Mobile No:3434343434","1500"},
                    {"Doctor Name : Ankul panda","Hospital Address : Mumbai","Exp : 7yrs" , "Mobile No:9090908765","1800"}
            };
     TextView tv;
     Button btn;
     String[][] doctor_details = {};
     HashMap<String,String> item;
     ArrayList list;
     SimpleAdapter sa;

    @SuppressLint({"MissingInflatedId", "SuspiciousIndentation"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_details);

        tv = findViewById(R.id.textViewDDTitle);
        btn = findViewById(R.id.buttonDDBack);
        Intent it = getIntent();
        String  title = it.getStringExtra("title");
        tv.setText(title);
        if(title.compareTo("Family Physicians")==0)
            doctor_details = doctor_details1;
        else
        if(title.compareTo("Dietician")==0)
            doctor_details = doctor_details2;
        else
        if(title.compareTo("Dentist")==0)
            doctor_details = doctor_details3;
        else
        if(title.compareTo("Surgeon")==0)
            doctor_details = doctor_details4;
        else
            doctor_details = doctor_details5;

            btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DoctorDetailsActivity.this, FindDoctorActivity.class));
            }
        });

            list = new ArrayList();
            for(int i=0;i<doctor_details.length;i++){
                item = new HashMap<String,String>();
                item.put("line1",doctor_details[i][0]);
                item.put("line2",doctor_details[i][1]);
                item.put("line3",doctor_details[i][2]);
                item.put("line4",doctor_details[i][3]);
                item.put("line5","Cons Fees:"+doctor_details[i][4]+"/-");
                list.add(item);
            }
            sa = new SimpleAdapter(this,list,
                    R.layout.multi_lines,
                    new String[]{"line1","line2","line3","line4","line5"},
                    new int[]{R.id.line_a,R.id.line_b,R.id.line_c,R.id.line_d,R.id.line_e}
            );
        ListView lst = findViewById(R.id.listViewDD);
        lst.setAdapter(sa);
       lst.setOnItemClickListener(new AdapterView.OnItemClickListener() {
           @Override
           public void onItemClick(AdapterView<?> parent, View view, int i, long id) {
               Intent it = new Intent(DoctorDetailsActivity.this, BookAppointmentActivity.class);
               it.putExtra("text1",title);
               it.putExtra("text2",doctor_details[i][0]);
               it.putExtra("text3",doctor_details[i][1]);
               it.putExtra("text4",doctor_details[i][3]);
               it.putExtra("text5",doctor_details[i][4]);
               startActivity(it);

           }
       });


    }
}