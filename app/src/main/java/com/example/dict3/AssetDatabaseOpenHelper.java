package com.example.dict3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class AssetDatabaseOpenHelper {

    private Context context;
    private String DB_NAME;
    private File dbFile;
    private String databasedir;

    private File dbcopied;

    private String backupdir;

    public AssetDatabaseOpenHelper(Context context, String database_name,String databasedir1) {
        this.context = context;
        this.DB_NAME = database_name;
        this.dbFile = context.getDatabasePath(DB_NAME);
        this.databasedir=databasedir1;
       // this.dbcopied = new File("/data/data/com.example.dict3/databases/mokhtar.db");
        this.dbcopied = new File(databasedir1+"/"+database_name);
        this.backupdir="/storage/emulated/0/database";

        saveDatabase();
    }


    @SuppressLint("LongLogTag")
    public SQLiteDatabase saveDatabase() {
        //File dbFile = context.getDatabasePath(DB_NAME);
        String path;
        path = String.valueOf(context.getDatabasePath(DB_NAME).getAbsolutePath());


        //Log.i("path",dbfile);

            //if (!dbFile.exists()) {

            if (!dbcopied.exists()) {
            try {
                //System.out.println("state of file exist= "+dbFile.exists());
                System.out.println("state of file exist= "+dbcopied.exists());


                //make directory for database
                //dbFile.delete();
                dbFile.getParentFile().mkdirs();
                copyDatabase(dbFile);
                dbcopied.getParentFile().mkdirs();
                copyDatabase(dbcopied);

               // Log.i("no database was present, so i copied it successfully",path);
                System.out.println("no database was present, so i copied it successfully"+databasedir);


            } catch (IOException e) {
                Log.i("fail",path);

                throw new RuntimeException("Error creating source database", e);

            }
        }
        //

        else {
            //if there is a file
            //dont delete old file

            //get size of old file
            int file_size = Integer.parseInt(String.valueOf(dbFile.length()/1024));

            int file_size2 = Integer.parseInt(String.valueOf(dbcopied.length()/1024));
            //Log.i("warning","file already present with size of: "+file_size2);
            System.out.println("file already present with size of: "+file_size2);
            System.out.println("absolute path dbfile: "+dbFile.getAbsolutePath());
            System.out.println("can read: "+dbFile.canRead());
            System.out.println("can write: "+dbFile.canWrite());
            System.out.println("absolute path dbfile2: "+dbcopied.getAbsolutePath());
            System.out.println("can read: "+dbcopied.canRead());
            System.out.println("can write: "+dbcopied.canWrite());


            try {
                /*
                dbFile.delete();
                System.out.println("state of file exist after delete attempt= "+dbFile.exists());
                if (!dbFile.exists()) {


                    Log.i("success deleting old",path);

                }
                copyDatabase(dbFile);
                copyDatabase(dbcopied);

                file_size2 = Integer.parseInt(String.valueOf(dbcopied.length()/1024));

                System.out.println("new size= "+file_size2);
               // System.out.println("state of file exist after copy attempt= "+dbFile.exists());
                System.out.println("state of file exist after copy attempt= "+dbcopied.exists());

                System.out.println("absolute path dbfile: "+dbcopied.getAbsolutePath());
                System.out.println("can read: "+dbcopied.canRead());
                System.out.println("can write: "+dbcopied.canWrite());
                System.out.println("absolute path dbfile2: "+dbcopied.getAbsolutePath());
                System.out.println("can read: "+dbcopied.canRead());
                System.out.println("can write: "+dbcopied.canWrite());
*/
                //get size of database in assets
                //cant because its compressed
/*
                AssetFileDescriptor fd = context.getAssets().openFd(DB_NAME);
                Long size = fd.getLength();
                Log.i("size of asset= ", String.valueOf(size));


                Log.i("success copying ",path);
*/
                System.out.println("state of file exist after copy attempt= "+dbcopied.exists());

                System.out.println("absolute path dbfile: "+dbcopied.getAbsolutePath());
                System.out.println("can read: "+dbcopied.canRead());
                System.out.println("can write: "+dbcopied.canWrite());
                System.out.println("absolute path dbfile2: "+dbcopied.getAbsolutePath());
                System.out.println("can read: "+dbcopied.canRead());
                System.out.println("can write: "+dbcopied.canWrite());

            } catch (Exception e) {
                System.out.println("error with file reading");

            }



        }

        //return SQLiteDatabase.openDatabase(dbFile.getPath(), null, SQLiteDatabase.OPEN_READONLY);
        //OPEN_READWRITE
        //return SQLiteDatabase.openDatabase(dbFile.getPath(), null, SQLiteDatabase.OPEN_READWRITE);
        //return SQLiteDatabase.openDatabase(dbFile.getPath(), null, SQLiteDatabase.NO_LOCALIZED_COLLATORS | SQLiteDatabase.OPEN_READWRITE);

       // System.out.println("state of file exist= "+dbFile.exists());
        // return SQLiteDatabase.openDatabase(dbFile.getPath(), null, SQLiteDatabase.NO_LOCALIZED_COLLATORS | SQLiteDatabase.OPEN_READONLY);
        //return SQLiteDatabase.openDatabase(dbcopied.getPath(), null, SQLiteDatabase.NO_LOCALIZED_COLLATORS | SQLiteDatabase.OPEN_READONLY);

        return SQLiteDatabase.openDatabase(dbcopied.getPath(), null, SQLiteDatabase.NO_LOCALIZED_COLLATORS | SQLiteDatabase.OPEN_READONLY);


    }

    public void copyDatabase(File dbFile) throws IOException {
        InputStream is = context.getAssets().open(DB_NAME);
        OutputStream os = new FileOutputStream(dbFile);

        byte[] buffer = new byte[1024];
        while (is.read(buffer) > 0) {
            os.write(buffer);
        }

        os.flush();
        os.close();
        is.close();
    }

}