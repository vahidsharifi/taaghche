package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class ws3 {
    public static final Pattern a;
    public static Pattern b;
    public static Pattern c;
    public static Pattern d;

    static {
        try {
            Pattern.compile("^[:A-Z_a-z\\u00C0\\u00D6\\u00D8-\\u00F6\\u00F8-\\u02ff\\u0370-\\u037d\\u037f-\\u1fff\\u200c\\u200d\\u2070-\\u218f\\u2c00-\\u2fef\\u3001-\\ud7ff\\uf900-\\ufdcf\\ufdf0-\\ufffd\\x{10000}-\\x{EFFFF}]", 256);
        } catch (IllegalArgumentException unused) {
            Pattern.compile("^[:A-Z_a-z\\u00C0\\u00D6\\u00D8-\\u00F6\\u00F8-\\u02ff\\u0370-\\u037d\\u037f-\\u1fff\\u200c\\u200d\\u2070-\\u218f\\u2c00-\\u2fef\\u3001-\\ud7ff\\uf900-\\ufdcf\\ufdf0-\\ufffd\\x{10000}-\\x{EFFFF}]");
        }
        try {
            Pattern.compile("^[:A-Z_a-z\\u00C0-\\u00D6\\u00D8-\\u00F6\\u00F8-\\u02ff\\u0370-\\u037d\\u037f-\\u1fff\\u200c\\u200d\\u2070-\\u218f\\u2c00-\\u2fef\\u3001-\\ud7ff\\uf900-\\ufdcf\\ufdf0-\\ufffd\\x{10000}-\\x{EFFFF}][:A-Z_a-z\\u00C0-\\u00D6\\u00D8-\\u00F6\\u00F8-\\u02ff\\u0370-\\u037d\\u037f-\\u1fff\\u200c\\u200d\\u2070-\\u218f\\u2c00-\\u2fef\\u3001-\\udfff\\uf900-\\ufdcf\\ufdf0-\\ufffd\\-\\.0-9\\u00b7\\u0300-\\u036f\\u203f-\\u2040]*\\Z", 256);
        } catch (IllegalArgumentException unused2) {
            Pattern.compile("^[:A-Z_a-z\\u00C0-\\u00D6\\u00D8-\\u00F6\\u00F8-\\u02ff\\u0370-\\u037d\\u037f-\\u1fff\\u200c\\u200d\\u2070-\\u218f\\u2c00-\\u2fef\\u3001-\\ud7ff\\uf900-\\ufdcf\\ufdf0-\\ufffd\\x{10000}-\\x{EFFFF}][:A-Z_a-z\\u00C0-\\u00D6\\u00D8-\\u00F6\\u00F8-\\u02ff\\u0370-\\u037d\\u037f-\\u1fff\\u200c\\u200d\\u2070-\\u218f\\u2c00-\\u2fef\\u3001-\\udfff\\uf900-\\ufdcf\\ufdf0-\\ufffd\\-\\.0-9\\u00b7\\u0300-\\u036f\\u203f-\\u2040]*\\Z");
        }
        a = Pattern.compile("\\p{Print}");
        b = Pattern.compile("^([x|X][\\p{XDigit}]+)(;?)");
        c = Pattern.compile("^0*([x|X][\\p{XDigit}]+)(;?)");
        d = Pattern.compile("^([\\p{Digit}]+)(;?)");
    }

    public static int a(String str, int i, StringBuilder sb) {
        CharSequence charSequenceSubSequence = str.subSequence(i, Math.min(str.length(), i + 15));
        Matcher matcher = c.matcher(charSequenceSubSequence);
        if (!matcher.find()) {
            matcher = d.matcher(charSequenceSubSequence);
            if (!matcher.find()) {
                return i;
            }
        }
        int iEnd = i + (matcher.end() - 1);
        sb.append(matcher.group(1));
        return iEnd;
    }

    public static boolean b(Object obj) {
        String string;
        if (obj == null) {
            return true;
        }
        String string2 = obj.toString();
        if (string2 != null) {
            int length = string2.length();
            StringBuilder sb = new StringBuilder(length);
            int length2 = 0;
            while (length2 < length) {
                char cCharAt = string2.charAt(length2);
                if (cCharAt != '&') {
                    ld3 ld3VarC = kd3.f.c(cCharAt);
                    if (ld3VarC != null) {
                        sb.append(ld3VarC.e);
                    } else {
                        sb.append(cCharAt);
                    }
                } else if (length2 >= length - 1 || string2.charAt(length2 + 1) != '#') {
                    ld3 ld3VarB = kd3.f.b(string2.substring(length2, Math.min(10, length - length2) + length2));
                    if (ld3VarB != null) {
                        sb.append(ld3VarB.e);
                        length2 += ld3VarB.a.length() + 1;
                    } else {
                        sb.append("&amp;");
                    }
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    length2 = a(string2, length2 + 2, sb2);
                    if (sb2.length() > 0) {
                        try {
                            int i = sb2.substring(0, 1).equals("x") ? Integer.parseInt(sb2.substring(1), 16) : Integer.parseInt(sb2.toString());
                            char[] chars = Character.toChars(i);
                            ld3 ld3VarC2 = kd3.f.c(i);
                            if (chars.length == 1 && chars[0] == 0) {
                                sb.append("&amp;");
                            } else if (ld3VarC2 != null) {
                                sb.append(ld3VarC2.e);
                            } else if (a.matcher(new String(chars)).find()) {
                                sb.append(String.valueOf(chars));
                            } else {
                                sb.append("&#");
                                sb.append((CharSequence) sb2);
                                sb.append(";");
                            }
                        } catch (NumberFormatException unused) {
                            sb.append("&amp;#");
                            sb.append((CharSequence) sb2);
                            sb.append(";");
                        } catch (IllegalArgumentException unused2) {
                            sb.append("&amp;#");
                            sb.append((CharSequence) sb2);
                            sb.append(";");
                        }
                    } else {
                        sb.append("&amp;");
                    }
                }
                length2++;
            }
            string = sb.toString();
        } else {
            string = null;
        }
        return string.replace((char) 160, ' ').trim().length() == 0;
    }
}
