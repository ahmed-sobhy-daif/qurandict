package com.example.dict3;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class FileWriter {

    public String s;
    public byte[] b;
    public FileInputStream fis;

    public void filewriter(){
        // System.out.println(Character.SIZE);
        // String s="a";
        // System.out.println(s.getBytes().length);

        //File f=new File("a.txt");
        File f=new File("i.png");

        try{
            fis= new FileInputStream(f);
            b = new byte [(int)f.length()];
            fis.read(b);

            //s=new String(b);
            //System.out.println(s);


        /*
        int  i;
        while((i=fis.read())!= -1){
         System.out.println((char)i);
        }
        /*
        System.out.println((char)fis.read());
        System.out.println((char)fis.read());
        System.out.println((char)fis.read());
        System.out.println(fis.read());
                System.out.println(fis.read());

*/


        }
        catch(Exception e){
            System.out.println("error with file reading");
        }

        ///writing to file
        try{
            //FileOutputStream fos=new FileOutputStream("b.txt");



            //this only create an instance of file but dont create the file "it can be null"?
            File f2=new File("y.png");
            //check if file exsist before writing
            System.out.println("state of file exsist: "+f2.exists());

            //create output stream
            FileOutputStream fos=new FileOutputStream("y.png");

            //fos.write(s.getBytes("UTF-8"));
            // fos.write(s.getBytes());
            fos.write(b);

            fos.flush();
            fos.close();
            fis.close();
            //check state again to make sure it was copied
            System.out.println("state of file exsist: "+f2.exists());

        }
        catch(Exception e){
            System.out.println("error writing to file");
        }

    }



}
