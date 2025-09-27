package com.example.dict3;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.concurrent.Callable;


public class DataBaseHelper extends SQLiteOpenHelper {

    String empty;
    StringBuffer buffer0;
    StringBuffer buffer1;

    StringBuffer checkcursors;
    Cursor res2;

    SQLiteDatabase db;
    public DataBaseHelper(Context context, String db_name) {
        super(context, db_name, null, 1);
        empty="";
        buffer0=new StringBuffer();
        buffer0.append(empty);
        buffer1=new StringBuffer();
        buffer1.append(empty);
        checkcursors=new StringBuffer();
        checkcursors.append(empty);
        db= this.getWritableDatabase();




    }

    @Override
    public void onCreate(SQLiteDatabase db) {



    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }

    public Cursor getAllData(String tableName) {

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor res = db.rawQuery("select * from " + tableName , null);

        return res;

    }



    public Cursor getsomeData(String tableName,String wordtofind){
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor res = db.rawQuery("select field2 from " + tableName+" WHERE field1='"+wordtofind+"'", null);

        return res;

    }

    public Cursor getgozorData(String tableName,String wordtofind){
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor res = db.rawQuery("select field1 from " + tableName+" WHERE field3='"+wordtofind+"'", null);

        return res;

    }

    public boolean checkifnull(Cursor c){
        Cursor C=c;
        boolean b=false;
        if (C.getCount() == 0){
            b=true;

        }

        return  b;
    }

    /*
    public boolean checkifNotnull(Cursor c){
        Cursor C=c;
        boolean b=false;
        if (C.getCount() != 0){
            b=true;

        }

        return  b;
    }*/

    public void cursorsetter(Cursor c){

        res2 = c;

    }

    public void copyDatabase(InputStream is,OutputStream os) throws IOException {


        byte[] buffer = new byte[1024];
        while (is.read(buffer) > 0) {
            os.write(buffer);
        }

        os.flush();
        os.close();
        is.close();
    }
    public boolean updatedata(String before,String after,String tablename) {
        StringBuffer whereclause=new StringBuffer();
        whereclause.append("field1 like \'");
        whereclause.append(before);
        whereclause.append("\'");
        System.out.println(whereclause);
        String field1 ="field1";

        ContentValues cvalues= new ContentValues();
        cvalues.put("field1",after);
       //db.update("gozor15n",cvalues, "field1 like 'أبو'",null);
        //db.update("gozor15n",cvalues, whereclause.toString(),null);
        db.update(tablename,cvalues, whereclause.toString(),null);


        //db.update("gozor15n",cvalues,"rowid = 1",new String[] { field1 });
        /*
        FileOutputStream fos=new FileOutputStream(directory+"/"+"mokhtar2.db");
        File f=new File(db.getPath());
        try {
            FileInputStream fis = new FileInputStream(f);
            byte[] b;
            b = new byte [(int)f.length()];
            fis.read(b);
            copyDatabase(fis,fos);


        }
        catch (Exception e){

        }



*/
        //db.endTransaction();
        System.out.println("path in update= "+db.getPath());
       // db.close();
        return true;


    }

    public boolean updatedata2(String id,String after) {
        StringBuffer idbuffer=new StringBuffer();
        idbuffer.append("rowid=");
        idbuffer.append(id);

        System.out.println(idbuffer);
        String field1 ="field1";

        ContentValues cvalues= new ContentValues();
        cvalues.put("field1",after);
        //db.update("gozor15n",cvalues, "field1 like 'أبو'",null);
        db.update("gozor15n",cvalues, idbuffer.toString(),null);


        //db.update("gozor15n",cvalues,"rowid = 1",new String[] { field1 });
        /*
        FileOutputStream fos=new FileOutputStream(directory+"/"+"mokhtar2.db");
        File f=new File(db.getPath());
        try {
            FileInputStream fis = new FileInputStream(f);
            byte[] b;
            b = new byte [(int)f.length()];
            fis.read(b);
            copyDatabase(fis,fos);


        }
        catch (Exception e){

        }



*/
        //db.endTransaction();
        System.out.println("path in update= "+db.getPath());
        // db.close();
        return true;


    }
    public StringBuffer getgozorData2(String tableName,String tableName2,String wordtofind){
        //clear text
        buffer0.delete(0,buffer0.length());
        buffer1.delete(0,buffer1.length());


        //SQLiteDatabase db = this.getWritableDatabase();

        //search for gozor
        Cursor gozor = db.rawQuery("select field1 from " + tableName2+" WHERE field3='"+wordtofind+"'", null);
        //search for meaning





        // checkcursors.append(res.getType(0));
/*
        if (checkifnull(res)) {
            System.out.println("res=null");

        }
        if (res.getCount() != 0) {
            while (res.moveToNext()) {
                buffer1.append(res.getString(0));
            }
        }
*/
        //Cursor res3 = db.rawQuery("select field2 from " + tableName+" WHERE field1='"+wordtofind+"'", null);
        Cursor directdicts = db.rawQuery("SELECT * FROM    mofradat6 t1 INNER JOIN moktar3 t2 on t1.field1 = t2.field1 WHERE t1.field1 ='"+wordtofind+"'", null);
        //Cursor res3 = db.rawQuery("SELECT field2 FROM mofradat6 WHERE field1 = 'يوم' UNION SELECT field2 FROM moktar3 WHERE field1 = 'يوم'", null);
        //Cursor res3 = db.rawQuery("SELECT field2 FROM mofradat6 WHERE field1 = 'يوم' UNION SELECT field2 FROM moktar3 WHERE field1 = 'يوم'", null);
        Cursor mokhtaronly = db.rawQuery("select field2 from " + tableName+" WHERE field1='"+wordtofind+"'", null);
        Cursor mofradatonly = db.rawQuery("select field2 from mofradat6  WHERE field1='"+wordtofind+"'", null);


        //if (directdicts.moveToFirst() == true  && gozor.moveToFirst() == false){
        if (directdicts.moveToFirst() == true ){


                buffer0.append("مختار الصحاح");
            buffer0.append("\n");
            buffer0.append("\n");

            buffer0.append("***********");

            buffer0.append("\n");
            buffer0.append(" ");

            buffer0.append(directdicts.getString(3));
            buffer0.append("\n");
            buffer0.append("\n");
            buffer0.append("مفردات القرآن");
            buffer0.append("\n");
            buffer0.append("\n");

            buffer0.append("***********");

            buffer0.append("\n");
            buffer0.append(" ");



            buffer0.append(directdicts.getString(1));


            buffer0.append("\n");
            buffer0.append("\n");
            buffer1.append(wordtofind);
            Cursor gozorid = db.rawQuery("select rowid, field3 from " + tableName2+" WHERE field1='"+buffer1+"'",null);

            buffer1.delete(0, buffer1.length());
            if (gozorid.moveToFirst() == true){
                buffer0.append("***********");
                buffer0.append("\n");
                buffer0.append("كلمات أخرى لها نفس الجذر");
                buffer0.append("\n");
                String[][] data;
                data = new String[gozorid.getCount()][]; // You have to instantiate your bi-dimensional array
                int i = 0;
                do {
                    data[i] = new String[gozorid.getColumnCount()];
                    for (int f = 0; f < gozorid.getColumnCount(); f++) {
                        data[i][f] = gozorid.getString(f);
                        buffer0.append(gozorid.getString(f));

                    }
                    i++;
                    buffer0.append("\n");

                } while (gozorid.moveToNext());
            }






        }
        //else if (mokhtaronly.moveToFirst() == true && mofradatonly.moveToFirst() == false && gozor.moveToFirst() == false){
        else if (mokhtaronly.moveToFirst() == true && mofradatonly.moveToFirst() == false ){
            //buffer0.append("mokhtar ");
            buffer0.append("مختار الصحاح ");
            buffer0.append("\n");
            buffer0.append("\n");
            buffer0.append("***********");
            buffer0.append("\n");
            buffer0.append(" ");
            buffer0.append(mokhtaronly.getString(0));

        }
        //else if (mofradatonly.moveToFirst() == true && mokhtaronly.moveToFirst() == false && gozor.moveToFirst() == false){
        else if (mofradatonly.moveToFirst() == true && mokhtaronly.moveToFirst() == false){

            //buffer0.append("mofradat ");
            buffer0.append("مفردات القرأن ");
            buffer0.append("\n");
            buffer0.append("\n");
            buffer0.append("***********");
            buffer0.append("\n");
            buffer0.append(" ");
            buffer0.append(mofradatonly.getString(0));
        }
        else if (directdicts.moveToFirst() == false && gozor.moveToFirst() == true){
            buffer0.append("جذر الكلمة: ");
            buffer0.append(gozor.getString(0));
            buffer0.append("\n");
            buffer0.append(" ");

            //add gizr to search for
            buffer1.append(gozor.getString(0));
            System.out.println(buffer1);
            Cursor gozorid = db.rawQuery("select rowid, field3 from " + tableName2+" WHERE field1='"+buffer1+"'",null);



            buffer0.append("\n");
            buffer0.append("***********");
            buffer0.append("\n");

            Cursor mokhtaronly2nd = db.rawQuery("select field2 from " + tableName+" WHERE field1='"+buffer1+"'", null);
            Cursor mofradatonly2nd = db.rawQuery("select field2 from mofradat6  WHERE field1='"+buffer1+"'", null);


            if (mokhtaronly2nd.moveToFirst() == true){
                buffer0.append("مختار الصحاح ");
                buffer0.append("\n");
                buffer0.append("\n");
                buffer0.append("***********");
                buffer0.append("\n");
                buffer0.append(" ");
               // mokhtaronly2nd = db.rawQuery("select field2 from " + tableName + " WHERE field1='" + buffer1 + "'", null);

                buffer0.append(mokhtaronly2nd.getString(0));
                buffer0.append("\n");
                buffer0.append("\n");

            }
            if (mofradatonly2nd.moveToFirst() == true) {
                buffer0.append("مفردات القرأن ");
                buffer0.append("\n");
                buffer0.append("\n");
                buffer0.append("***********");
                buffer0.append("\n");
                buffer0.append(" ");
                // mofradatonly = db.rawQuery("select field2 from mofradat6  WHERE field1='"+wordtofind+"'", null);

               // mofradatonly2nd = db.rawQuery("select field2 from mofradat6  WHERE field1='" + buffer1 + "'", null);

                buffer0.append(mofradatonly2nd.getString(0));
                buffer0.append("\n");
                buffer0.append("\n");


            }

            if (gozorid.moveToFirst() == true){
                buffer0.append("***********");
                buffer0.append("\n");
                buffer0.append("كلمات أخرى لها نفس الجذر");
                buffer0.append("\n");
                String[][] data;
                data = new String[gozorid.getCount()][]; // You have to instantiate your bi-dimensional array
                int i = 0;
                do {
                    data[i] = new String[gozorid.getColumnCount()];
                    for (int f = 0; f < gozorid.getColumnCount(); f++) {
                        data[i][f] = gozorid.getString(f);
                        buffer0.append(gozorid.getString(f));

                    }
                    i++;
                    buffer0.append("\n");

                } while (gozorid.moveToNext());
            }

        }

        else if (directdicts.moveToFirst() == false && gozor.moveToFirst() == false){
            buffer0.append("لا نتائج فى الجذور");
            buffer0.append("\n");
            buffer0.append("\n");
            buffer0.append("لا نتائج فى القواميس");
            buffer0.append("\n");
            buffer0.append("\n");

        }

        /*
        if (directdicts.moveToFirst() != false){

            buffer0.append("مختار الصحاح");
            buffer0.append("\n");
            buffer0.append("\n");

            buffer0.append("***********");

            buffer0.append("\n");
            buffer0.append("\n");

            buffer0.append(directdicts.getString(3));
            buffer0.append("\n");
            buffer0.append("\n");
            buffer0.append("مفردات القرآن");
            buffer0.append("\n");
            buffer0.append("\n");

            buffer0.append("***********");

            buffer0.append("\n");
            buffer0.append("\n");



            buffer0.append(directdicts.getString(1));


            buffer0.append("\n");
            buffer0.append("\n");






        }
        else if (directdicts.moveToFirst() == false){
            if (mokhtaronly.moveToFirst() != false){
                buffer0.append("مختار الصحاح ");
                buffer0.append("\n");
                buffer0.append("\n");
                buffer0.append("***********");
                buffer0.append("\n");
                buffer0.append("\n");
                buffer0.append(mokhtaronly.getString(0));
                buffer0.append("\n");
                buffer0.append("\n");


            } else if (mofradatonly.moveToFirst() != false) {
                buffer0.append("مفردات القرأن ");
                buffer0.append("\n");
                buffer0.append("\n");
                buffer0.append("***********");
                buffer0.append("\n");
                buffer0.append("\n");
                buffer0.append(mofradatonly.getString(0));
                buffer0.append("\n");
                buffer0.append("\n");


            }


            if (gozor.moveToFirst() != false) {


                buffer0.append("جذر الكلمة: ");
                buffer0.append(gozor.getString(0));
                buffer0.append("\n");
                buffer0.append("\n");

                //add gizr to search for
                buffer1.append(gozor.getString(0));
                res2 = db.rawQuery("select field2 from " + tableName + " WHERE field1='" + buffer1 + "'", null);
                if (mokhtaronly.moveToFirst() != false){
                    buffer0.append("مختار الصحاح ");
                    buffer0.append("\n");
                    buffer0.append("\n");
                    buffer0.append("***********");
                    buffer0.append("\n");
                    buffer0.append("\n");
                    mokhtaronly = db.rawQuery("select field2 from " + tableName + " WHERE field1='" + buffer1 + "'", null);

                    buffer0.append(mokhtaronly.getString(0));
                    buffer0.append("\n");
                    buffer0.append("\n");

                }
                if (mofradatonly.moveToFirst() != false) {
                    buffer0.append("مفردات القرأن ");
                    buffer0.append("\n");
                    buffer0.append("\n");
                    buffer0.append("***********");
                    buffer0.append("\n");
                    buffer0.append("\n");
                   // mofradatonly = db.rawQuery("select field2 from mofradat6  WHERE field1='"+wordtofind+"'", null);

                    mofradatonly = db.rawQuery("select field2 from mofradat6  WHERE field1='" + buffer1 + "'", null);

                    buffer0.append(mofradatonly.getString(0));
                    buffer0.append("\n");
                    buffer0.append("\n");


                }
                //res2 = db.rawQuery("SELECT * FROM    mofradat6 t1 INNER JOIN moktar3 t2 on t1.field1 = t2.field1 WHERE t1.field1 ='"+buffer1+"'", null);

                cursorsetter(res2);

            }
            else{

                buffer0.append("لا نتائج فى الجذور");
                buffer0.append("\n");
                buffer0.append("\n");
                res2 = gozor;
                //add this space to gizr to be not null
                //buffer1.append(" ");


            }
            if (res2.moveToFirst() != false){




                buffer0.append("مختار الصحاح");
                buffer0.append("\n");
                buffer0.append("\n");

                buffer0.append("***********");

                buffer0.append("\n");
                buffer0.append("\n");

                buffer0.append(res2.getString(3));
                buffer0.append("\n");
                buffer0.append("\n");
                buffer0.append("مفردات القرآن");
                buffer0.append("\n");
                buffer0.append("\n");

                buffer0.append("***********");

                buffer0.append("\n");
                buffer0.append("\n");



                buffer0.append(res2.getString(1));


                buffer0.append("\n");
                buffer0.append("\n");

            }
            else{


            }




                }




*/






        //check if null
        /*
        if(res2.isNull(0)){

            buffer0.append("لا نتائج ");
            buffer0.append("\n");
            buffer0.append("\n");


        }
        else{




        }*/






/*



        if (checkifNotnull(res) && checkifNotnull(res2) && checkifNotnull(res3) ){

            buffer0.append(res3.getString(0));



        }

        else if (res.getCount() == 0 && res2.getCount() == 0 && res3.getCount() == 0){
                buffer0.append("لا توجد نتائج");
            }


        else if (checkifNotnull(res2)) {
            while (res2.moveToNext()) {
                buffer0.append(res2.getString(0));
            }

        }
            else if (checkifnull(res3)) {
                System.out.println("res3=null");
                buffer0.append("\n");

                buffer0.append(buffer1);
                buffer0.append("\n");

                buffer0.append("حاول البحث بالجذر");
            buffer0.append("\n");
            buffer0.append("حاول تغيير الهمزات أو الياء");


        }

        else if (checkifNotnull(res3)) {
            while (res3.moveToNext()) {
                buffer0.append(res3.getString(0));
            }

        }
        else if (checkifnull(res2)) {
            System.out.println("res2=null");
            buffer0.append("\n");
            buffer0.append(buffer1);

            buffer0.append("\n");

            buffer0.append("حاول تغيير الهمزات أو الياء");

        }








            if (res.getCount() == 0) {
                //clear
                //buffer0.append("عذرا ! لا توجد نتائج فى الجذور");

                //get gezr





                //result.setText("No Data found, sorry!");



            } else {
                while (res.moveToNext()) {

                buffer1.append(res.getString(0));

                buffer0.append(buffer1);
                //buffer.append("word: " + res.getString(1) + "\n");
                //buffer.append("meaning: " + res.getString(2) + "\n");
                    Cursor res2 = db.rawQuery("select field2 from " + tableName+" WHERE field1='"+buffer1+"'", null);
                    Cursor res3 = db.rawQuery("select field2 from " + tableName+" WHERE field1='"+wordtofind+"'", null);

                    if (res3.getCount() == 0) {
                        //buffer0.append("عذرا ! لا توجد نتائج فى الجذور");
                        while (res2.moveToNext()) {
                            buffer0.append(res2.getString(0));
                        }

                    }
                    else{
                        while (res3.moveToNext()) {
                            buffer0.append(res3.getString(0));
                        }

                    }



                }

        }



            return buffer0;



         */
        return buffer0;


    }
}
