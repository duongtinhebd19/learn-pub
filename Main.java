package com.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class Main {
    public static void main(String[] args) throws FileNotFoundException, ParseException {
        File f = new File("data.in");
        Scanner in = new Scanner(f);
        int i = 1;
        List<SinhVien> lst = new ArrayList<>();
        while(in.hasNext()) {
            String msv = in.nextLine();
            String ten = in.nextLine();
            String lop = in.nextLine();
            String email = in.nextLine();
            String sdt = '0' + in.nextLine();
            Date bd = new SimpleDateFormat("dd/MM/yyyy").parse(in.nextLine());
            String[] scores = in.nextLine().trim().split("\\s+");
            SinhVien sv = new SinhVien(String.format("%03d", i), msv, ten, lop, email, sdt,
                    bd, Float.parseFloat(scores[0]), Float.parseFloat(scores[1]), Float.parseFloat(scores[2]));
            lst.add(sv);
            i++;
        }

//        Collections.sort(lst);
//        lst.sort(Collections.reverseOrder());
//        lst.sort(Comparator.comparingDouble(SinhVien::getToan).reversed());

        SinhVien gia = Collections.max(lst, Comparator.comparing(SinhVien::getBd));
        SinhVien tre = Collections.min(lst, Comparator.comparing(SinhVien::getBd));
        System.out.println(gia);
        System.out.println(tre);

        HashMap<String, Float> map = new HashMap<>();
        for(SinhVien sv : lst) {
            map.put(sv.getMsv(), sv.getToan());
//            System.out.println(sv);
        }

        List<Map.Entry<String, Float>> list = new ArrayList<>(map.entrySet());
        list.sort(Map.Entry.comparingByValue());
        Collections.reverse(list);

        for (Map.Entry<String, Float> entry : list) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        TreeSet<String> set = new TreeSet<>();
        set.add("ffdfd");
        set.add("adfd12");
        set.add("addd12");
        set.add("1ddd12");
        set.add("z4343");
        for (String s : set) {
            System.out.println(s);
        }

        TreeMap<String, Float> map2 = new TreeMap<>(map);
        for (Map.Entry<String, Float> m : map2.entrySet()) {
            System.out.println(m.getKey() + " : " + m.getValue());
        }

        in.close();
    }
}
