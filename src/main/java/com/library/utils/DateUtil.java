package com.library.utils;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtil {

    private static final SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");


    public static String format(Date date){
        if (date==null){
            return "";
        }
        return sdf.format(date);
    }

    public static boolean isOverdue(Date dueTime) {
        if (dueTime == null) {
            return false;
        }
        return new Date().after(dueTime);
    }
}
