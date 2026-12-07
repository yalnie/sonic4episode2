package com.google.android.vending.expansion.downloader.impl;

import android.text.format.Time;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class HttpDateTime {
    private static final String HTTP_DATE_RFC_REGEXP = "([0-9]{1,2})[- ]([A-Za-z]{3,9})[- ]([0-9]{2,4})[ ]([0-9]{1,2}:[0-9][0-9]:[0-9][0-9])";
    private static final Pattern HTTP_DATE_RFC_PATTERN = Pattern.compile(HTTP_DATE_RFC_REGEXP);
    private static final String HTTP_DATE_ANSIC_REGEXP = "[ ]([A-Za-z]{3,9})[ ]+([0-9]{1,2})[ ]([0-9]{1,2}:[0-9][0-9]:[0-9][0-9])[ ]([0-9]{2,4})";
    private static final Pattern HTTP_DATE_ANSIC_PATTERN = Pattern.compile(HTTP_DATE_ANSIC_REGEXP);

    private static class TimeOfDay {
        int hour;
        int minute;
        int second;

        TimeOfDay(int r1, int r2, int r3) {
            this.hour = r1;
            this.minute = r2;
            this.second = r3;
        }
    }

    public static long parse(String str) throws IllegalArgumentException {
        int month;
        int year;
        int date;
        TimeOfDay time;
        int r10;
        int r11;
        int r12;
        Matcher matcher = HTTP_DATE_RFC_PATTERN.matcher(str);
        if (matcher.find()) {
            date = getDate(matcher.group(1));
            month = getMonth(matcher.group(2));
            year = getYear(matcher.group(3));
            time = getTime(matcher.group(4));
        } else {
            Matcher matcher2 = HTTP_DATE_ANSIC_PATTERN.matcher(str);
            if (matcher2.find()) {
                month = getMonth(matcher2.group(1));
                int date2 = getDate(matcher2.group(2));
                TimeOfDay time2 = getTime(matcher2.group(3));
                year = getYear(matcher2.group(4));
                date = date2;
                time = time2;
            } else {
                throw new IllegalArgumentException();
            }
        }
        if (year >= 2038) {
            r10 = 1;
            r11 = 0;
            r12 = 2038;
        } else {
            r10 = date;
            r11 = month;
            r12 = year;
        }
        Time time3 = new Time("UTC");
        time3.set(time.second, time.minute, time.hour, r10, r11, r12);
        return time3.toMillis(false);
    }

    private static int getDate(String str) {
        if (str.length() == 2) {
            return ((str.charAt(0) - '0') * 10) + (str.charAt(1) - '0');
        }
        return str.charAt(0) - '0';
    }

    private static int getMonth(String str) {
        int lowerCase = ((Character.toLowerCase(str.charAt(0)) + Character.toLowerCase(str.charAt(1))) + Character.toLowerCase(str.charAt(2))) - 291;
        if (lowerCase == 9) {
            return 11;
        }
        if (lowerCase == 10) {
            return 1;
        }
        if (lowerCase == 22) {
            return 0;
        }
        if (lowerCase == 26) {
            return 7;
        }
        if (lowerCase == 29) {
            return 2;
        }
        if (lowerCase == 32) {
            return 3;
        }
        if (lowerCase == 40) {
            return 6;
        }
        if (lowerCase == 42) {
            return 5;
        }
        if (lowerCase == 48) {
            return 10;
        }
        switch (lowerCase) {
            case 35:
                return 9;
            case 36:
                return 4;
            case 37:
                return 8;
            default:
                throw new IllegalArgumentException();
        }
    }

    private static int getYear(String str) {
        if (str.length() == 2) {
            int r0 = ((str.charAt(0) - '0') * 10) + (str.charAt(1) - '0');
            return r0 >= 70 ? r0 + 1900 : r0 + 2000;
        }
        if (str.length() == 3) {
            return ((str.charAt(0) - '0') * 100) + ((str.charAt(1) - '0') * 10) + (str.charAt(2) - '0') + 1900;
        }
        if (str.length() == 4) {
            return ((str.charAt(0) - '0') * 1000) + ((str.charAt(1) - '0') * 100) + ((str.charAt(2) - '0') * 10) + (str.charAt(3) - '0');
        }
        return 1970;
    }

    private static TimeOfDay getTime(String str) {
        int r0 = str.charAt(0) - '0';
        int r1 = 1;
        if (str.charAt(1) != ':') {
            r0 = (r0 * 10) + (str.charAt(1) - '0');
            r1 = 2;
        }
        return new TimeOfDay(r0, ((str.charAt(r1 + 1) - '0') * 10) + (str.charAt(r1 + 2) - '0'), ((str.charAt(r1 + 4) - '0') * 10) + (str.charAt(r1 + 5) - '0'));
    }
}
