package com.sian.mm;

import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Collectors;

public class StringCompressor {
    public static String compress(String st){
        String s = st.toUpperCase();

        s = s.replace("SSSSSSSSSS"," 10S");
        s = s.replace("SSSSSSSSS"," 9S");
        s = s.replace("SSSSSSSS"," 8S");
        s = s.replace("SSSSSSS"," 7S");
        s = s.replace("SSSSSS"," 6S");
        s = s.replace("SSSSS"," 5S");
        s = s.replace("SSSS"," 4S");
        s = s.replace("SSS"," 3S");
        s = s.replace("SS"," 2S");

        s = s.replace("TTTTTTTTTT"," 10T");
        s = s.replace("TTTTTTTTT"," 9T");
        s = s.replace("TTTTTTTT"," 8T");
        s = s.replace("TTTTTTT"," 7T");
        s = s.replace("TTTTTT"," 6T");
        s = s.replace("TTTTT"," 5T");
        s = s.replace("TTTT"," 4T");
        s = s.replace("TTT"," 3T");
        s = s.replace("TT"," 2T");

        s = s.replace("ST","S T").replace("TS","T S");


        return s;

    }

    public static    String sort(String st){
        String[] s = st.split(" ");
        return Arrays.stream(s).filter(t->!t.equals("")).filter(t->!t.equals("T")).filter(t->!t.equals("S")).sorted(comparator).collect(Collectors.joining(" "));
    }

    private static Comparator<String> comparator = new Comparator<String>() {
        @Override
        public int compare(String o1, String o2) {
            return Integer.parseInt(o2.replace("S","").replace("T",""))-Integer.parseInt(o1.replace("S","").replace("T",""));
        }
    };



}
