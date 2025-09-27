package com.example.dict3;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.graphics.Color;
import android.text.style.BackgroundColorSpan;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.concurrent.Callable;


public class DataBaseHelper2 extends SQLiteOpenHelper {

    String empty;
    StringBuffer buffer0;
    StringBuffer buffer1;
    StringBuffer buffer2;



    StringBuffer checkcursors;
    Cursor res2;

    SQLiteDatabase db;
    int gozorc=0;

    public DataBaseHelper2(Context context, String db_name) {
        super(context, db_name, null, 1);
        empty="";
        buffer0=new StringBuffer();
        buffer0.append(empty);
        buffer1=new StringBuffer();
        buffer1.append(empty);
        buffer2=new StringBuffer();
        buffer2.append(empty);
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

    public String[] getgozorsuggestions(String tableName,String tableName2,String wordtofind){
        buffer2.delete(0,buffer2.length());
        //gozorc=0;

        Cursor gozor = db.rawQuery("select field3 from gozor15n WHERE field3 like '"+wordtofind+"%'", null);
        String[] data1 = new String[gozor.getCount()];
        if (gozor.moveToFirst() == true){
            //add first entry
            gozorc=0;
            data1[gozorc] = gozor.getString(0);
            //int f=0;

            try{
                while (gozor.moveToNext()) {
                    ++gozorc;
                    data1[gozorc] = gozor.getString(0);


                  //  buffer2.append(gozor.getString(0));
                  //  buffer2.append("\n");




                    // System.out.println("array "+gozor.getString(0));
                    //}
                    //buffer2.append("\n");
                    // buffer0.append(gozorc+" عدد الجذور ");
                    if(gozorc >= 2){
                        //buffer2.append("\n");
                        // buffer2.append("لاحظ أن هذه الكلمة لها أكثر من جذر");
                    }
                    //buffer2.append("\n");
                    //buffer0.append("thread inside database helper"+ Thread.currentThread().getId());



                }

                //System.out.println(buffer2);

            } catch (Exception e) {
                throw new RuntimeException(e);
            }


        }

        System.out.println("get c"+gozor.getColumnCount()+"get c count"+gozor.getCount());


        //data1 = new String[gozor.getCount()][]; // You have to instantiate your bi-dimensional array





    //int sande[][]=hi.getwordindex();
       for(int i=0;i< data1.length;i++) {
            //System.out.println("content array" +data1[i] );
            //fill the array
        }
        return data1;

        //return buffer2;


    }



    public StringBuffer getgozorData3(String tableName,String tableName2,String wordtofind){

        //clear text
        //clear text
        buffer0.delete(0,buffer0.length());
        buffer1.delete(0,buffer1.length());
        //buffer0.append(" ");
        //search for gozor
        Cursor gozor = db.rawQuery("select field1 from " + tableName2+" WHERE field3='"+wordtofind+"'", null);
        Cursor mokhtaronly = db.rawQuery("select field2 from " + tableName + " WHERE field1='" + wordtofind + "'", null);
        Cursor mofradatonly = db.rawQuery("select field2 from mofradat6  WHERE field1='" + wordtofind + "'", null);


        if (gozor.getCount()>1){
            buffer0.append("\n");
            buffer0.append("لاحظ أن هذه الكلمة لها أكثر من جذر");
            buffer0.append("\n");
            buffer0.append("***********");
            buffer0.append("\n");
        }

        try {
            String[] data1;
            int gozorc = 0;
            data1 = new String[gozor.getCount()]; // You have to instantiate your bi-dimensional array
            while (gozor.moveToNext()) {
                int num = gozorc + 1;

                //data1[gozorc] = String.valueOf(gozorc);
                data1[gozorc] = gozor.getString(0);



/*
                for (int f = 0; f < gozor.getColumnCount(); f++) {
                    data1[gozorc][f] = gozor.getString(f);

                    System.out.println(data1[gozorc][f]);
                    //do your stuff here


                }

 */
                System.out.println("رقم الجذر " + num + "الجذر " + data1[gozorc]);
                buffer0.append("رقم الجذر :" + num);
                buffer0.append("\n");
                buffer0.append("الجذر :" + data1[gozorc]);
                buffer0.append("\n");
                buffer0.append("***********");
                buffer0.append("\n");


                Cursor mokhtaronly2nd = db.rawQuery("select field2 from " + tableName + " WHERE field1='" + data1[gozorc] + "'", null);
                Cursor mofradatonly2nd = db.rawQuery("select field2 from mofradat6  WHERE field1='" + data1[gozorc] + "'", null);
                if (mokhtaronly2nd.moveToFirst() == true) {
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


                        buffer0.append("\n");
                        //buffer0.append("thread inside database helper"+ Thread.currentThread().getId());

                gozorc++;

                    }


            if(gozor.getCount()==0) {
                if (mokhtaronly.moveToFirst() == true) {
                    buffer0.append("لا نتائج فى الجذور");
                    buffer0.append("\n");
                    buffer0.append("\n");
                    buffer0.append("مختار الصحاح ");
                    buffer0.append("\n");
                    buffer0.append("\n");
                    buffer0.append("***********");
                    buffer0.append("\n");
                    buffer0.append(" ");
                    buffer0.append(mokhtaronly.getString(0));


                }
                if (mofradatonly.moveToFirst() == true) {
                    buffer0.append("لا نتائج فى الجذور");
                    buffer0.append("\n");
                    buffer0.append("\n");
                    buffer0.append("مفردات القرأن ");
                    buffer0.append("\n");
                    buffer0.append("\n");
                    buffer0.append("***********");
                    buffer0.append("\n");
                    buffer0.append(" ");
                    buffer0.append(mofradatonly.getString(0));

                }



                if (mokhtaronly.moveToFirst() == false && mofradatonly.moveToFirst() == false && gozor.moveToFirst() == false) {

                    buffer0.append("لا نتائج فى القواميس");
                    buffer0.append("\n");
                    buffer0.append("\n");

                }

            }

                    //  System.out.println("******gozorc**********"+gozorc);
                    // buffer0.append("******gozorc**********"+gozorc);
                    // data1[0][gozorc] = "gozorc";
                    // data1[1][gozorc] = gozor.getString(gozorc);
                    // System.out.println("gozor stored"+ data1[0][gozorc]+" "+ data1[1][gozorc]);

                    //buffer0.append("\n");
                    // buffer0.append(gozorc+" عدد الجذور ");










/*
        for(String k[] : data1){
                //System.out.println("word index"+k[0]+":"+k[1]) ;
                //fill the array
            System.out.println("gozor stored"+k[0]+" "+k[1]);

            }

             */


        }
              catch (Exception e){}


        //return text
        return buffer0;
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


        //2-7-2024
        //try to see if gozor has result


        //9-10 count gozor

        try{
            String[][] data1;
            int gozorc=0;

            data1 = new String[gozor.getCount()][]; // You have to instantiate your bi-dimensional array
            while (gozor.moveToNext()) {
                data1[gozorc] = new String[gozor.getColumnCount()];
                for (int f = 0; f < gozor.getColumnCount(); f++) {
                    data1[gozorc][f] = gozor.getString(f);
                    buffer0.append(gozor.getString(f));
                    //System.out.println(data1[gozorc][f]);
                    //do your stuff here

                }
                gozorc++;
                buffer0.append("\n");
               // buffer0.append(gozorc+" عدد الجذور ");
                if(gozorc >= 2){
                    buffer0.append("\n");
                    buffer0.append("لاحظ أن هذه الكلمة لها أكثر من جذر");
                }
                buffer0.append("\n");
                //buffer0.append("thread inside database helper"+ Thread.currentThread().getId());


            }

            if (gozor.moveToFirst() == true){
                //gozorc++;


                buffer0.append("جذر الكلمة: ");
                buffer0.append(gozor.getString(0));
                buffer0.append("\n");
                buffer0.append("\n");
                //add gizr to search for
                buffer1.append(gozor.getString(0));
                //System.out.println(buffer1);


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
                buffer0.append("***********");
                buffer0.append("\n");
                buffer0.append("كلمات أخرى لها نفس الجذر");
                buffer0.append("\n");

                System.out.println("before query"+buffer1);


                Cursor gozorid = db.rawQuery("select rowid, field3 from " + tableName2+" WHERE field1='"+buffer1+"'",null);
                buffer1.delete(0, buffer1.length());

                System.out.println("count  "+gozorid.getCount());

                String[][] data;
                data = new String[gozorid.getCount()][]; // You have to instantiate your bi-dimensional array
                int i = 0;

                while (gozorid.moveToNext()) {
                    data[i] = new String[gozorid.getColumnCount()];
                    for (int f = 0; f < gozorid.getColumnCount(); f++) {
                        data[i][f] = gozorid.getString(f);
                        buffer0.append(gozorid.getString(f));
                        System.out.println(data[i][f]);

                    }
                    i++;
                    buffer0.append("\n");

                }





            }



            else {
                buffer0.append("لا نتائج فى الجذور");
                buffer0.append("\n");
                buffer0.append("\n");

                if (mokhtaronly.moveToFirst() == true){
                    buffer0.append("مختار الصحاح ");
                    buffer0.append("\n");
                    buffer0.append("\n");
                    buffer0.append("***********");
                    buffer0.append("\n");
                    buffer0.append(" ");
                    buffer0.append(mokhtaronly.getString(0));


                }
                if (mofradatonly.moveToFirst() == true){
                    buffer0.append("مفردات القرأن ");
                    buffer0.append("\n");
                    buffer0.append("\n");
                    buffer0.append("***********");
                    buffer0.append("\n");
                    buffer0.append(" ");
                    buffer0.append(mofradatonly.getString(0));

                }
                if (mokhtaronly.moveToFirst() == false && mofradatonly.moveToFirst() == false && gozor.moveToFirst() == false){

                    buffer0.append("لا نتائج فى القواميس");
                    buffer0.append("\n");
                    buffer0.append("\n");

                }
            }


        }
        catch (Exception e){}


        return buffer0;


    }
}
