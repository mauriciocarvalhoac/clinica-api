package com.mrc.clinic.clinic_api.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtil {

    public static Date convert(String data) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            return sdf.parse(data);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }
}
