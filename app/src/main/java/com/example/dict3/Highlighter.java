package com.example.dict3;

import android.util.Log;

public class Highlighter {
    public String tohighlight;
    public String wholetext;
    public String nospaces;
    public String words[] ;
    public String wordsvsmodified [][];
    public int startandend [][];
    public int wordcount;
    public int spaces;

    public int wordindex[];
    public int multiwordindex [][];
    public int repititions;


    Highlighter(String s,String l){

        this.tohighlight=s;
        this.wholetext=l;

        this.wordindex=new int[2];
        Replacespaces();
        this.words=new String[wordcounter()];

        this.wordsvsmodified =new String[wordcounter()][2];

       // getmultiwordindex();



    }

    void total(){

        //System.out.println("spaces"+this.spaces) ;


        //int wordindex[]=new int[2];
        //getwordindex();
        //modwords();
        wordcounter();
        buildarray();
        wordsaver();
        getStartandend();
        modwords();
        getRepititions();
        getmultiwordindex();


    }

    //mod*

    int [][] getmultiwordindex(){

        this.startandend=getStartandend();
        this.wordsvsmodified= modwords();
      //  System.out.println("test array= "+wordsvsmodified[0][1]);
      //  System.out.println("test 2ndarray= "+wordsvsmodified[7][1]);
      //  System.out.println("test 2ndarray= "+wordsvsmodified[8][1]);

        System.out.println("rep :"+repititions);
        System.out.println("\n");

       int [][] imultiwordindex=new int [repititions][2];
     //  String [][] modded=new String[wordcount][2];

        int rep=0;
        StringBuffer ss=new StringBuffer();
        if (wordsvsmodified[0][1].equals(tohighlight)){
            imultiwordindex[0][0]=startandend[0][0];
        }

        for (int i=0;i<words.length-1;i++){
            ss.append(wordsvsmodified[i][1]);
            String sss=ss.toString();
            if (sss.equals(tohighlight) && rep <repititions){
                rep++;

                imultiwordindex[rep-1][0]=startandend[i][0];
                imultiwordindex[rep-1][1]=startandend[i][1];


            }
            ss.delete(0,ss.length());

        }

        this.multiwordindex=imultiwordindex;
        return imultiwordindex;
    }



    //get index of a word
    int[] getwordindex(){
        //String tohighlight=this.tohighlight;
        //wordsvsmodified= modwords();
        startandend=getStartandend();
        int x[]=new int[2];
        // if(s.equals(wordsvsmodified[0][1]))
        //     System.out.println("********************");

        for (int i=0;i<wordcount-1;i++)
        {

            if(tohighlight.equals(this.wordsvsmodified[i][1])){
                //System.out.println(startandend[i][0]+ " "+startandend[i][1]);
                // x=i;
                System.out.println(i);
                System.out.println(startandend[i][0]);
                x[0] = startandend[i][0];
                x[1] = startandend[i][1];
            }
        }


        this.wordindex[0]=x[0];
        this.wordindex[1]=x[1];
        return x;
    }


    int getRepititions(){
        int rep=0;
        StringBuffer ss=new StringBuffer();
        for (int i=0;i<words.length-1;i++){
            ss.append(wordsvsmodified[i][1]);
            String sss=ss.toString();
            if (sss.equals(tohighlight)){
                rep++;
                repititions=rep;
            }
            ss.delete(0,ss.length());

        }


        System.out.println("rep :"+repititions);
        return rep;

    }


    //build 2 dimentional array of words before and after modification
    String [][] modwords(){
        String modded[][] =new String [this.wordcount][2];
        this.words=new String[wordcounter()];
        this.words=wordsaver();
        String savestring="";
        String otherstring="";
        int length=0;
        //String [] words=this.words;
        for (int i=0; i<this.words.length-2;i++){
            //  modded [i][0]= "shit";
            //  modded [i][1]= "modified shit";

            //check if null
            if (this.words[i] == null){
                this.words[i] = "";
            }
            else{
                savestring =this.words[i];
                length=savestring.length();
                //System.out.println("save string ="+savestring);
                modded [i][0]= this.words[i];
                otherstring=removediacritics(savestring,length);


            }

            //otherstring="shhhhhhhhhhhhhh";
            //int length=this.words[i].length();

            modded [i][1]= otherstring;
            //System.out.println("other string ="+otherstring);

            //////////System.out.println(" "+modded[i][1]+ "888888888 "+modded[i][1]);
        }

        this.wordsvsmodified =modded;





        return modded;
    }
    String removediacritics(String s,int l){

        String S=s;
//        int l=s.length();
        //String toremove="";
        //characters to remove
        char d1 = 'ْ'; //sokon
        char d2 = 'ُ'; //damma
        char d3 = 'َ';//fatha
        char d4 = 'ِ';//kasra
        char d5 = 'ّ';//shadda
        char d6= '.';//noktah
        char d7='('; //kaws open
        char d8=')'; //kaws close
        char d9=':'; //noktatan
        char d10='ٌ'; //tanween dam
        char d11='،'; //faslah
        char d12='ٍ'; //tanween kasr
        char d13='ً';  //tanween fatha
        char d14='ـ';  //tatweel
        char d15='\n'; //new line
        char d16='}'; //curly open
        char d17='{'; //curly close
        char d18='<'; //arrow open
        char d19='>'; //arrow close

        StringBuilder modded=new StringBuilder();

        for (int i=0;i<l;i++){
            char c=S.charAt(i);

            if (c != d1 && c != d2 && c != d3 && c != d4 && c != d5 && c != d6 && c != d7 //
                    && c != d8 && c != d9  && c != d10  && c != d11  && c != d12  && c != d13//
                    && c != d14 && c !=d15  && c !=d16  && c !=d17  && c !=d18  && c !=d19){

                // System.out.println("c="+c);
                // System.out.println("d1="+d1);
                modded.append(c);
            }
            else {
                //System.out.println(c);
                //modded.append(c);
                //modded.append("*");
            }



        }

        return modded.toString();


    }

    //build array of words
    String [] wordsaver(){
        String S=tohighlight;
        String L=nospaces;
        //number of words
        int w=this.wordcount;
        //number of char per word
        int z=0;

        //current word number
        int currentw=0;

        //array of Strings
        this.words=new String[w];
        //StringBuilder
        StringBuilder word1= new StringBuilder();

        for (int i = 0; i < L.length(); i++){
            char c = L.charAt(i);
            boolean b1=isSpacer(c);

//       if (c==' '){

            if (b1==true){
                w++;
                currentw++;

                //print previously saved chars
                words[currentw]=word1.toString();

                //System.out.println("Value:" +w+" "+ word1);

                //convert to string and save in array
                //words[w]= word1.toString();


                //clear array
                word1.delete(0,word1.length());

            }
            else{
                //increment z
                z++;
                //add to array
                word1.append(c);

                //if last line
                if (i==L.length()-1){
                    w++;
                    //System.out.println("Value:" +w+" "+ word1);

                }
                words[currentw]=word1.toString();
            }
        }
        //if ()

        //this.wordcount=w;
        for(String s : words){
           // System.out.println("word"+s) ;
            //fill the array


        }


        return words;
    }

    int wordcounter(){
        String S=tohighlight;
        String L=nospaces;
        //number of words
        int w=0;
        //number of char per word
        int z=0;
        //array of char
        char word[]=new char[10];
        //array of Strings
        String words[];
        //StringBuilder
        StringBuilder word1= new StringBuilder();

        for (int i = 0; i < L.length(); i++){
            char c = L.charAt(i);
            boolean b1=isSpacer(c);

//if (c==' '){

            if (b1==true){
                w++;
                //print previously saved chars

                //System.out.println("Value:" +w+" "+ word1);

                //convert to string and save in array
                //words[w]= word1.toString();


                //clear array
                word1.delete(0,word1.length());

            }
            else{

                //increment z
                z++;
                //add to array
                word1.append(c);

                //if last line
                if (i==L.length()-1){
                    w++;
                    //System.out.println("Value:" +w+" "+ word1);
                }

            }
        }
        //if ()

        this.wordcount=w;
        //create the array
        this.words=new String[w];

        return w;
    }




    //build an empty array by providing length
    //store words
    void buildarray(){


        this.words=new String[this.wordcount];
       // System.out.println("array "+this.wordcount) ;


    }


    //to replace multiple spaces with one space //to do :OR with a newline (if many spaces)
    String  Replacespaces(){
        String L=wholetext;
        //buildarray();
        //string array
        //String out [] =this.words;
        //string
        String filler =new String();

        StringBuilder word2=new StringBuilder();



        //System.out.println("Value:" + L.length());

        //we substract 2 from length because array starts from zero >to read the char before the last

        //we can store spaces in an array to count them


        for (int i = 0 ;i<=L.length()-2 ;i++){
            char c =L.charAt(i);
            char d =L.charAt(i+1);

            boolean b1=isSpacer(c);
            boolean b2=isSpacer(d);
            int z=i+1;

            //print first char
            if (i==0){
//               if (c !=' ' && d != ' '){

                if (b1 == false && b2 ==false){
                   // System.out.println("first letter= "+0);


                    word2.append(c);
                    word2.append(d);
                }

                // System.out.println("Value:" + c +"index: "+i);
                //System.out.println("Value:" + d +"index: "+z) ;


            }


            //            else if (i>0 && c!=' ' && d!=' '){

            else if (i>0 && b1 ==false && b2==false){

                //  System.out.println("Value:" + d +"index: "+z);
                word2.append(d);
                //print the last character of word
                // System.out.println("last letter= "+word2.length());

            }//           else if (i>0 && c!=' ' && d==' '){

            else if (i>0 && b1 ==false && b2==true){

                //System.out.println("last letter= "+i);


            }
            //            else if (i>0 && c==' ' && d!=' '){


            else if (i>0 && c==' ' && b2==false){
                word2.append(' ');
                this.spaces++;
                word2.append(d);
                //print the first character of word
                //System.out.println("last letter= "+i);
                int n=i+1;
               // System.out.println("first letter= "+n);



            }
            else if (i>0 && c=='\n' && b2==false){
                word2.append('\n');
                this.spaces++;
                word2.append(d);
                System.out.println(d);
                //print the first character of word
                //System.out.println("last letter= "+i);
                int n=i+1;
                //System.out.println("first letter= "+n);



            }

        }
        //print last character number
        //System.out.println("last "+L.length());


        this.nospaces=word2.toString();

        return word2.toString();
    }

    //save start and end of words
    int[][]  getStartandend(){

        int w=this.wordcount;
        int sande[][]=new int[w][2];
        int indexrow=0;
        int indexno=0;
        String L=wholetext;
        //buildarray();
        //string array
        //String out [] =this.words;
        //string
        String filler =new String();

        StringBuilder word2=new StringBuilder();



        //System.out.println("Value:" + L.length());

        //we substract 2 from length because array starts from zero >to read the char before the last

        //we can store spaces in an array to count them


        for (int i = 0 ;i<=L.length()-2 ;i++){
            char c =L.charAt(i);
            char d =L.charAt(i+1);
            boolean b1=isSpacer(c);
            boolean b2=isSpacer(d);
            int n=i+1;

            //print first char
            if (i==0){

                // if (c !=' ' && d !=' ' ){

                if (b1==false && b2==false ){
                    //print the first character of word
                    // System.out.println("first letter= "+0);

                    sande[0][0]=0;



                    word2.append(c);
                    word2.append(d);
                }


                //  else if (c !=' ' && d ==' ' ){

                else if (b1==false && b2==true ){
                    //print the first character of word
                    // System.out.println("first letter= "+0);


                    sande[0][0]=0;

                    //this is an end of a word >save in [1]
                    sande[indexrow][1]=n;
                    indexrow++;



                    word2.append(c);
                    word2.append(d);
                }

                // System.out.println("Value:" + c +"index: "+i);
                //System.out.println("Value:" + d +"index: "+z) ;


            }



            //compare with character before
            //            else if (i>0 && c!=' ' && d!=' '){

            else if (i>0 && b1==false && b2==false){


                //  System.out.println("Value:" + d +"index: "+z);
                word2.append(d);

                //print the last character of word
                // System.out.println("last letter= "+word2.length());

            }
            //           else if (i>0 && c!=' ' && d==' '){

            else if (i>0 && b1==false && b2==true){


                //this is an end of a word >save in [1]
                sande[indexrow][1]=n;
                indexrow++;


                //print the last character of word
                // System.out.println("last letter= "+word2.length());

            }
//           else if (i>0 && c==' ' && d!=' '){

            else if (i>0 && b1==true && b2==false){
                word2.append(' ');
                this.spaces++;
                word2.append(d);
                //d is the beginning >save in [0]
                sande[indexrow][0]=n;




            }


        }
        //print last character number
        //System.out.println("last "+L.length());
        int count=wordcounter();
        Log.i("fail ", String.valueOf(count));
        sande[w-1][1]=L.length();
        //this.wordcount=w;
        /*
        for(int y[] : sande){
            System.out.println("limits "+y[0]+"  "+y[1]) ;
            //fill the array


        }*/


        //this.nospaces=word2.toString();
        //mod*
        //get repitions of a word

        this.words=wordsaver();
        for (int i=0;i<w-1;i++){
            //System.out.println("word= "+words[i]);
            //System.out.println("tohighlight= "+tohighlight);


        }

        return sande;
    }

    boolean isSpacer(char c){
        boolean character=false;
        if (c==' ' || c=='\n'){
            character =true;
        }
        return character;
    }



}
