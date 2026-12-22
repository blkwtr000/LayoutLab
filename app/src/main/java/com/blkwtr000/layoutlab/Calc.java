package com.blkwtr000.layoutlab;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * 计算器的表达式求值，纯 Java 实现，便于单独测试。
 * 输入形如 "1+2*3"（界面上的 ×、÷、− 会先归一化为 *、/、-）。
 * 先算乘除、再算加减；不合法输入返回 "Error"。
 */
public final class Calc {

    private Calc() {
    }

    public static String evaluate(String raw) {
        if (raw == null) {
            return "Error";
        }
        String s = raw.replace('×', '*').replace('÷', '/').replace('−', '-').trim();
        if (s.isEmpty()) {
            return "0.0";
        }

        List<Double> nums = new ArrayList<>();
        List<Character> ops = new ArrayList<>();

        int i = 0;
        int n = s.length();
        while (i < n) {
            int start = i;
            while (i < n && (Character.isDigit(s.charAt(i)) || s.charAt(i) == '.')) {
                i++;
            }
            if (i == start) {
                return "Error";
            }
            double value;
            try {
                value = Double.parseDouble(s.substring(start, i));
            } catch (NumberFormatException e) {
                return "Error";
            }
            nums.add(value);

            if (i == n) {
                break;
            }
            char op = s.charAt(i);
            if (op != '+' && op != '-' && op != '*' && op != '/') {
                return "Error";
            }
            ops.add(op);
            i++;
            if (i == n) {
                return "Error";
            }
        }

        // 第一遍：乘除
        for (int k = 0; k < ops.size(); ) {
            char op = ops.get(k);
            if (op == '*' || op == '/') {
                double a = nums.get(k);
                double b = nums.get(k + 1);
                if (op == '/' && b == 0) {
                    return "Error";
                }
                nums.set(k, op == '*' ? a * b : a / b);
                nums.remove(k + 1);
                ops.remove(k);
            } else {
                k++;
            }
        }

        // 第二遍：加减
        double result = nums.get(0);
        for (int k = 0; k < ops.size(); k++) {
            result = ops.get(k) == '+' ? result + nums.get(k + 1) : result - nums.get(k + 1);
        }
        return format(result);
    }

    static String format(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            return "Error";
        }
        return String.format(Locale.US, "%.1f", value);
    }
}