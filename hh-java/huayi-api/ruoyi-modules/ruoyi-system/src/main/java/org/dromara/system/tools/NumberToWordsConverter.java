package org.dromara.system.tools;

/**
 * 数字转换成英文大写
 */
public class NumberToWordsConverter {
    private static final String[] tensNames = {
        "",
        " TEN",
        " TWENTY",
        " THIRTY",
        " FORTY",
        " FIFTY",
        " SIXTY",
        " SEVENTY",
        " EIGHTY",
        " NINETY"
    };

    private static final String[] numNames = {
        "",
        " ONE",
        " TWO",
        " THREE",
        " FOUR",
        " FIVE",
        " SIX",
        " SEVEN",
        " EIGHT",
        " NINE",
        " TEN",
        " ELEVEN",
        " TWELVE",
        " THIRTEEN",
        " FOURTEEN",
        " FIFTEEN",
        " SIXTEEN",
        " SEVENTEEN",
        " EIGHTEEN",
        " NINETEEN"
    };

    private static String convertLessThanOneThousand(int number) {
        String soFar;

        if (number % 100 < 20) {
            soFar = numNames[number % 100];
            number /= 100;
        } else {
            soFar = numNames[number % 10];
            number /= 10;

            soFar = tensNames[number % 10] + soFar;
            number /= 10;
        }
        if (number == 0) return soFar;
        if (!soFar.isEmpty()) {
            return numNames[number] + " HUNDRED AND " + soFar;
        } else {
            return numNames[number] + " HUNDRED";
        }
    }

    public static String convert(double number) {
        if (number == 0) {
            return "ZERO";
        }

        String prefix = "";

        String soFar = "";

        boolean dollars = false;
        if (number < 0) {
            number = -number;
            prefix = "Negative";
        }

        long num = (long) number;
        if (num >= 1000000000) {
            dollars = true;
            soFar += convertLessThanOneThousand((int) (num / 1000000000)) + " BILLION ";
            num %= 1000000000;
        }
        if (num >= 1000000) {
            dollars = true;
            soFar += convertLessThanOneThousand((int) (num / 1000000)) + " MILLION ";
            num %= 1000000;
        }
        if (num >= 1000) {
            dollars = true;
            soFar += convertLessThanOneThousand((int) (num / 1000)) + " THOUSAND ";
            num %= 1000;
        }
        if (num >= 1) {
            dollars = true;
            soFar += convertLessThanOneThousand((int) num);
        }
        if (!soFar.isEmpty()) {
            soFar = soFar.substring(1);
        }

        // 处理小数部分
        double decimalPart = number - (int) number;
        if (decimalPart > 0) {
            soFar += " AND ";
            int decimalValue = (int) Math.round(decimalPart * 100); // 假设保留两位小数
            soFar += convertLessThanOneThousand(decimalValue) + " CENT(S)";
        }

        return (prefix + soFar).trim();
    }

    public static void main(String[] args) {
        System.out.println(convert(123456789)); // One Hundred Twenty Three Million Four Hundred Fifty Six Thousand Seven Hundred Eighty Nine
        System.out.println(convert(0)); // Zero
        System.out.println(convert(-123456789)); // Negative One Hundred Twenty Three Million Four Hundred Fifty Six Thousand Seven Hundred Eighty Nine
        // 测试小数部分
        System.out.println(convert(123456789.12)); // One Hundred Twenty Three Million Four Hundred Fifty Six Thousand Seven Hundred Eighty Nine and Twelve Cents
        System.out.println(convert(0.99)); // Ninety Nine Cents
        System.out.println(convert(-0.99)); // Negative Ninety Nine Cents
    }
}
