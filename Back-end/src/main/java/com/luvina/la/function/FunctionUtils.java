/*
 * Copyright(C) 2023 Luvina Software Company
 *
 * Functions.java, July 3, 2023 ng2uhuy
 */
package com.luvina.la.function;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @author ng2uhuy
 */
public class FunctionUtils {
    /**
     * Kiểm tra có phải là số nguyên dương không
     *
     * @param input biến kiểu chuỗi
     * @return true/false
     */
    public static boolean isPositiveInteger(String input) {
        return input.matches("^\\d+$");
    }

    /**
     * Chuyển string sang date
     * @param dateString chuỗi date
     * @return kiểu date
     */
    public static Date StringToDate(String dateString) {
        String pattern = "yyyy/MM/dd";

        SimpleDateFormat sdf = new SimpleDateFormat(pattern);
        try {
            Date date = sdf.parse(dateString);
            return date;
        } catch (ParseException e) {
            System.out.println("Invalid date format");
        }
        return null;
    }

    /**
     * Format date to yyyy/MM/dd
     *
     * @param date ngày kiểu date
     * @return ngày định dạng yyyy/MM/dd
     */
    public static String formatDate(Date date) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
        return sdf.format(date);
    }

    /**
     * Kiểm tra chữ đầu là số , có kí tự a-z, A-Z
     * @param input chuỗi validate
     * @return true/false
     */
    public static boolean validateString(String input) {
        String regex = "^(?!\\d)\\w+$";
        // Điều kiện regular expression:
        // ^         : Bắt đầu chuỗi
        // (?!\\d)   : Không được bắt đầu bằng số
        // \\w+      : Chứa 1 hoặc nhiều ký tự a-z, A-Z, 0-9 và _
        // $         : Kết thúc chuỗi

        if (input.matches(regex)) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Kiểm tra ký tự Katakana
     * @param str chuỗi cần kiểm tra
     * @return true/false
     */
    public static boolean isKatakana(String str) {
        // Chuỗi regular expression để kiểm tra katakana
        String katakanaRegex = "[ｧ-ﾝﾞﾟ]+";
        // ^         : Bắt đầu chuỗi
        // $         : Kết thúc chuỗi

        return str.matches(katakanaRegex);
    }

    /**
     * Kiểm tra ngày hợp lệ
     * @param dateStr chuỗi ngày cần kiểm tra
     * @return true/false
     */
    public static boolean isValidDate(String dateStr) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
        sdf.setLenient(false); // Không ép ngày không hợp lệ thành hợp lệ

        try {
            sdf.parse(dateStr);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    /**
     * Kiểm tra ngày hợp lệ
     * @param dateStr chuỗi ngày cần kiểm tra
     * @return
     */
    public static boolean isValidDateFormat(String dateStr) {
        // Chuỗi regular expression để kiểm tra ngày tháng yyyy/mm/dd
        String dateRegex = "^\\d{4}/\\d{1,2}/\\d{1,2}$";
        // ^         : Bắt đầu chuỗi
        // \\d{4}    : 4 chữ số (năm)
        // /         : Dấu /
        // \\d{1,2}  : 1 hoặc 2 chữ số (tháng)
        // /         : Dấu /
        // \\d{1,2}  : 1 hoặc 2 chữ số (ngày)
        // $         : Kết thúc chuỗi

        return dateStr.matches(dateRegex);
    }

    /**
     * Kiểm tra chứa ký tự trên 1 byte
     * @param str chuỗi cần kiểm tra
     * @return true/false
     */
    public static boolean containsMultiByteCharacter(String str) {
        // Kiểm tra từng ký tự trong chuỗi
        for (char c : str.toCharArray()) {
            if (c > 127) {
                return true; // Nếu có ít nhất một ký tự trên 1 byte, trả về true.
            }
        }
        return false; // Nếu không có ký tự trên 1 byte, trả về false.
    }

    /**
     * So sánh ngày kết thúc có lớn hơn ngày bắt đầu không
     * @param startDate ngày bắt đầu
     * @param endDate ngày kết thúc
     * @return true/false
     * @throws ParseException ngoại lệ khi chuyển từ chuỗi sang date thất bại
     */
    public static boolean dateCompare(String startDate, String endDate) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
        Date startDateCompare = sdf.parse(startDate);
        Date endDateCompare = sdf.parse(endDate);

        if (startDateCompare.after(endDateCompare)) {
            return false;
        } else {
            return true;
        }
    }
}
