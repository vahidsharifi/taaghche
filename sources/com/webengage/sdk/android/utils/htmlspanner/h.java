package com.webengage.sdk.android.utils.htmlspanner;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    private static Pattern a = Pattern.compile("(&[a-z]*;|&#x?([a-f]|[A-F]|[0-9])*;|[\\s\n]+)");
    private static Pattern b = Pattern.compile("(&[a-z]*;|&#x?([a-f]|[A-F]|[0-9])*;)");
    private static Map<String, String> c;

    static {
        HashMap map = new HashMap();
        c = map;
        map.put("&nbsp;", " ");
        c.put("&amp;", "&");
        c.put("&quot;", "\"");
        c.put("&cent;", "¢");
        c.put("&lt;", "<");
        c.put("&gt;", ">");
        c.put("&sect;", "§");
        c.put("&ldquo;", "“");
        c.put("&rdquo;", "”");
        c.put("&lsquo;", "‘");
        c.put("&rsquo;", "’");
        c.put("&ndash;", "–");
        c.put("&mdash;", "—");
        c.put("&horbar;", "―");
    }

    public static String a(String str, boolean z) {
        Matcher matcher;
        StringBuffer stringBuffer = new StringBuffer();
        HashMap map = new HashMap(c);
        if (z) {
            matcher = b.matcher(str);
        } else {
            matcher = a.matcher(str);
            map.put("", " ");
            map.put("\n", " ");
        }
        while (matcher.find()) {
            try {
                matcher.appendReplacement(stringBuffer, a(matcher, map));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    private static String a(Matcher matcher, Map<String, String> map) {
        Integer numValueOf;
        String strTrim = matcher.group(0).trim();
        String str = map.get(strTrim);
        if (str != null) {
            return str;
        }
        if (strTrim.startsWith("&#")) {
            try {
                if (strTrim.startsWith("&#x")) {
                    numValueOf = Integer.decode("0x" + strTrim.substring(3, strTrim.length() - 1));
                } else {
                    numValueOf = Integer.valueOf(Integer.parseInt(strTrim.substring(2, strTrim.length() - 1)));
                }
                return "" + ((char) numValueOf.intValue());
            } catch (NumberFormatException unused) {
            }
        }
        return "";
    }
}
