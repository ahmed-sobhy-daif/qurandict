package com.example.dict3;

import static android.os.Environment.DIRECTORY_DOWNLOADS;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.method.ScrollingMovementMethod;
import android.text.style.BackgroundColorSpan;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import androidx.activity.ComponentActivity;

import com.google.android.material.resources.TextAppearance;

public class MainActivity extends AppCompatActivity {
    //String DB_NAME = "dictionary.db";
    String DB_NAME = "mokhtar.db";
    //String DB_NAME = "hello.db";
    String TABLE_NAME = "moktar3";
    String TABLE_NAME2 = "gozor15n";

    //String TABLE_NAME = "android_metadata";
    String WORD_TO_FIND ;
    String WORD_TO_MODIFY ;
    String WORD_MODDED ;
    //String[] words;

    DataBaseHelper2 myDBHelper;
    Button button;

    Spinner dropdown;
    Button button2;

    Button button3;

    Button buttonmokhtarmod;
    Button buttonmofradatmod;
    TextView result;
    //TextView result2;

    EditText txtname ;

    String directory;

    SeekBar changesize;

    StringBuffer buffer;
    String selected="";

    //String[] words = { "Suresh Dasari", "Trishika Dasari", "Rohini Alavala", "Praveen Kumar", "Madhav Sai" };


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //request permission
        ActivityCompat.requestPermissions(this,new String[]{Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE}, PackageManager.PERMISSION_GRANTED);

        //get directory of sdcard

        directory= String.valueOf(this.getExternalFilesDir(DIRECTORY_DOWNLOADS));
        //directory= "/storage/emulated/0/android/data/com.example.dict3/files/Download";
        //directory= String.valueOf(this.getExternalFilesDir(DIRECTORY_DOWNLOADS));
        //String directory= String.valueOf(this.getExternalFilesDirs(null));


        //words=new String[100];

        //System.out.print(directory);

        // Copy database
        AssetDatabaseOpenHelper assetDatabaseOpenHelper = new AssetDatabaseOpenHelper(this, DB_NAME,directory);

        //added this call to constructor
        //assetDatabaseOpenHelper.saveDatabase();

        myDBHelper = new DataBaseHelper2(this, DB_NAME);
        EditText txtname = findViewById(R.id.input);
      //  EditText beforemod= findViewById(R.id.modify);
      //  EditText aftermod= findViewById(R.id.modify2);




        result = (TextView) findViewById(R.id.resultView);
      //  result2 = (TextView) findViewById(R.id.textView);

        changesize =new SeekBar(this);
        changesize = findViewById(R.id.seekBar);

        changesize.setMax(20);
        changesize.setProgress(5);
        changesize.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {

                int min=10;
                int value= progress+min;

                result.setTextSize(value);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        buffer = new StringBuffer();


        //add Textwatcher
        TextWatcher textwatcher=new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {


            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                dropdown = (Spinner) findViewById(R.id.spinner1);


                WORD_TO_FIND = txtname.getText().toString();
                //myDBHelper.getgozorData3(TABLE_NAME, TABLE_NAME2, WORD_TO_FIND);
                builddropdwon(WORD_TO_FIND);
                //WORD_TO_FIND="يتيهون";
                String space = " ";



            }

            @Override
            public void afterTextChanged(Editable s) {

            }

        };
        txtname.addTextChangedListener(textwatcher);


        //end of textwatcher
/*
        button = (Button) findViewById(R.id.btn_view);
        StringBuffer reup=new StringBuffer();

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                reup.delete(0,reup.length());
               // result2.setText("");

               WORD_TO_FIND=txtname.getText().toString();
            //WORD_TO_FIND="يتيهون";
                String space = " ";
                StringBuffer buffer = new StringBuffer();
                buffer.append(space);
                buffer = myDBHelper.getgozorData2(TABLE_NAME,TABLE_NAME2,WORD_TO_FIND);
                //StringBuffer buffer = myDBHelper.getgozorData2(TABLE_NAME,TABLE_NAME2,WORD_TO_FIND2);
                buffer.append(directory);


                result.setMovementMethod(new ScrollingMovementMethod());

                //result.setText(buffer);

                SpannableString str = new SpannableString(buffer);

                //highlight 2 dimentional array
                //int[][] firstandlast=new int[1][1];
                //System.out.println("buffer = "+buffer.toString()) ;
                Highlighter hi=new Highlighter(WORD_TO_FIND,buffer.toString());
                //Highlighter hi=new Highlighter(WORD_TO_FIND2,buffer.toString());
                hi.total();

                String [][] modwords= hi.wordsvsmodified;



                    //String  withnodiacritics= modwords[i][1];

                    int len=hi.repititions;
                    int [][] sande=new int[len][2];
                    sande=hi.multiwordindex;
                for(int[] k : sande){
                    //System.out.println("word index"+k[0]+":"+k[1]) ;
                    //fill the array
                    str.setSpan(new BackgroundColorSpan(Color.YELLOW), k[0],k[1], 0);

                }
                result.setText(str);

            }
        });

        */
    }

    public void copyDatabase() throws IOException {
        File in=new File("/data/data/com.example.dict3/databases/mokhtar.db");
        InputStream is =new FileInputStream(in);
        OutputStream os = new FileOutputStream(this.directory+"/"+this.DB_NAME);

        byte[] buffer = new byte[1024];
        while (is.read(buffer) > 0) {
            os.write(buffer);
        }

        os.flush();
        os.close();
        is.close();
    }

    public void builddropdwon(String str){
        String wordtofind=str;

        if (wordtofind.length() > 2) {
            Toast.makeText(MainActivity.this, wordtofind, Toast.LENGTH_SHORT).show();
        }


        if (wordtofind.length()==0 || wordtofind.length()==1){

            System.out.println("word length<1") ;
            String [] words ={" "};
            ArrayAdapter arrayAdapter= new ArrayAdapter<String>(MainActivity.this, android.R.layout.simple_spinner_item,words);
            arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_item);
            dropdown.setAdapter(arrayAdapter);
        }
        else if(wordtofind.length()>1){

            System.out.println("word length  >1 ") ;
            String [] words ={" "};
            words = myDBHelper.getgozorsuggestions(TABLE_NAME, TABLE_NAME2, WORD_TO_FIND);
            int len=words.length;
            String[] words2=new String[len+1];

            //build new array to avoid auto selection of first entry
            words2[0]=" اختر اقتراحا";
            int h=0;
            for (String ki : words) {

                words2[h+1]=words[h];

                // System.out.println("array 1 "+words2[h+1]);

                // System.out.println("array 2 "+words[h]);
                h++;




            }

            ArrayAdapter<String> adapter = new ArrayAdapter<String>(MainActivity.this, android.R.layout.simple_spinner_item, words2);
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            dropdown.setAdapter(adapter);
            //expand dropdown


            dropdown.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {


                    // write code on what you want to do with the item selection
                    selected = String.valueOf(parent.getItemAtPosition(position));

                    // System.out.print("selected= "+selected);
                    //set hint of edittext to the slected word from dropdown

                    // txtname.setText("");
                    // txtname.setHint(selected);
                    String space = " ";

                    if (parent.getSelectedItemPosition()==0){

                        //24-4-2025
                        //buffer = myDBHelper.getgozorData2(TABLE_NAME,TABLE_NAME2,WORD_TO_FIND);
                        buffer = myDBHelper.getgozorData3(TABLE_NAME,TABLE_NAME2,WORD_TO_FIND);


                        buffer.append(space);
                        //result.setText(buffer);

                        try {
                            highlighttext(WORD_TO_FIND,buffer);

                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }

                    }
                    else {
                        // buffer.delete(0,buffer.length());
                      //  buffer = myDBHelper.getgozorData3(TABLE_NAME, TABLE_NAME2, selected);

                        //24-4-2025
                        //buffer = myDBHelper.getgozorData2(TABLE_NAME, TABLE_NAME2, selected);
                        buffer = myDBHelper.getgozorData3(TABLE_NAME, TABLE_NAME2, selected);



                        buffer.append(space);

                        // withouthighlight
                        //result.setText(buffer);

                        //add highlight

                        highlighttext(selected,buffer);

 /*
                        SpannableString str = new SpannableString(buffer);

                        //highlight 2 dimentional array
                        //int[][] firstandlast=new int[1][1];
                        //System.out.println("buffer = "+buffer.toString()) ;
                        Highlighter hi=new Highlighter(selected,buffer.toString());
                        //Highlighter hi=new Highlighter(WORD_TO_FIND2,buffer.toString());
                        hi.total();

                        String [][] modwords= hi.wordsvsmodified;



                        //String  withnodiacritics= modwords[i][1];

                        int len=hi.repititions;
                        int [][] sande=new int[len][2];
                        sande=hi.multiwordindex;
                        for(int[] k : sande){
                            //System.out.println("word index"+k[0]+":"+k[1]) ;
                            //fill the array
                            str.setSpan(new BackgroundColorSpan(Color.YELLOW), k[0],k[1], 0);

                        }
                        result.setText(str);
*/

                    }





                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {
                    // buffer = myDBHelper.getgozorData2(TABLE_NAME,TABLE_NAME2,WORD_TO_FIND);
                    //result.setText(buffer);
                }
            });

        }


    }

    public void highlighttext(String str,StringBuffer buffer){

        //add highlight
        SpannableString strspan = new SpannableString(buffer);

        //highlight 2 dimentional array
        //int[][] firstandlast=new int[1][1];
        //System.out.println("buffer = "+buffer.toString()) ;
        Highlighter hi=new Highlighter(str,buffer.toString());
        //Highlighter hi=new Highlighter(WORD_TO_FIND2,buffer.toString());
        hi.total();

        String [][] modwords= hi.wordsvsmodified;



        //String  withnodiacritics= modwords[i][1];

        int len=hi.repititions;
        int [][] sande=new int[len][2];
        sande=hi.multiwordindex;
        for(int[] k : sande){
            //System.out.println("word index"+k[0]+":"+k[1]) ;
            //fill the array
            strspan.setSpan(new BackgroundColorSpan(Color.YELLOW), k[0],k[1], 0);

        }
        result.setText(strspan);
    }





}
