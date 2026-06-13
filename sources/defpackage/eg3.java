package defpackage;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class eg3 extends bg3 {
    public static final int A(CharSequence charSequence, String str, int i, boolean z) {
        kb.f(charSequence, "<this>");
        kb.f(str, "string");
        return (z || !(charSequence instanceof String)) ? B(charSequence, str, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i);
    }

    public static final int B(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        hj1 hj1VarG;
        if (z2) {
            int iZ = z(charSequence);
            if (i > iZ) {
                i = iZ;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            hj1VarG = oa0.g(i, i2);
        } else {
            if (i < 0) {
                i = 0;
            }
            int length = charSequence.length();
            if (i2 > length) {
                i2 = length;
            }
            hj1VarG = new jj1(i, i2);
        }
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int i3 = hj1VarG.a;
            int i4 = hj1VarG.b;
            int i5 = hj1VarG.c;
            if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
                return -1;
            }
            while (!bg3.v((String) charSequence2, (String) charSequence, i3, charSequence2.length(), z)) {
                if (i3 == i4) {
                    return -1;
                }
                i3 += i5;
            }
            return i3;
        }
        int i6 = hj1VarG.a;
        int i7 = hj1VarG.b;
        int i8 = hj1VarG.c;
        if ((i8 <= 0 || i6 > i7) && (i8 >= 0 || i7 > i6)) {
            return -1;
        }
        while (!G(charSequence2, charSequence, i6, charSequence2.length(), z)) {
            if (i6 == i7) {
                return -1;
            }
            i6 += i8;
        }
        return i6;
    }

    public static int C(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return ((String) charSequence).indexOf(c, i);
    }

    public static /* synthetic */ int D(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return A(charSequence, str, i, z);
    }

    public static final List<String> E(CharSequence charSequence) {
        kb.f(charSequence, "<this>");
        return g83.y(new fo3(F(charSequence, new String[]{"\r\n", "\n", "\r"}, false, 0), new dg3(charSequence)));
    }

    public static y73 F(CharSequence charSequence, String[] strArr, boolean z, int i) {
        H(i);
        List listAsList = Arrays.asList(strArr);
        kb.e(listAsList, "asList(this)");
        return new kj0(charSequence, 0, i, new cg3(listAsList, z));
    }

    public static final boolean G(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z) {
        kb.f(charSequence, "<this>");
        kb.f(charSequence2, "other");
        if (i < 0 || charSequence.length() - i2 < 0 || i > charSequence2.length() - i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (!ky0.h(charSequence.charAt(0 + i3), charSequence2.charAt(i + i3), z)) {
                return false;
            }
        }
        return true;
    }

    public static final void H(int i) {
        if (!(i >= 0)) {
            throw new IllegalArgumentException(ad0.d("Limit must be non-negative, but was ", i).toString());
        }
    }

    public static List I(CharSequence charSequence, String[] strArr) {
        kb.f(charSequence, "<this>");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (!(str.length() == 0)) {
                H(0);
                int iA = A(charSequence, str, 0, false);
                if (iA == -1) {
                    return fm1.l(charSequence.toString());
                }
                ArrayList arrayList = new ArrayList(10);
                int length = 0;
                do {
                    arrayList.add(charSequence.subSequence(length, iA).toString());
                    length = str.length() + iA;
                    iA = A(charSequence, str, length, false);
                } while (iA != -1);
                arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
                return arrayList;
            }
        }
        e83 e83Var = new e83(F(charSequence, strArr, false, 0));
        ArrayList arrayList2 = new ArrayList(g50.s(e83Var, 10));
        Iterator<Object> it = e83Var.iterator();
        while (it.hasNext()) {
            arrayList2.add(J(charSequence, (jj1) it.next()));
        }
        return arrayList2;
    }

    public static final String J(CharSequence charSequence, jj1 jj1Var) {
        kb.f(charSequence, "<this>");
        kb.f(jj1Var, "range");
        return charSequence.subSequence(jj1Var.getStart().intValue(), jj1Var.getEndInclusive().intValue() + 1).toString();
    }

    public static String K(String str, String str2) {
        kb.f(str2, TtmlNode.RUBY_DELIMITER);
        int iD = D(str, str2, 0, false, 6);
        if (iD == -1) {
            return str;
        }
        String strSubstring = str.substring(str2.length() + iD, str.length());
        kb.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static String L(String str) {
        kb.f(str, "<this>");
        kb.f(str, "missingDelimiterValue");
        int iLastIndexOf = str.lastIndexOf(46, z(str));
        if (iLastIndexOf == -1) {
            return str;
        }
        String strSubstring = str.substring(iLastIndexOf + 1, str.length());
        kb.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static final CharSequence M(CharSequence charSequence) {
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zK = ky0.k(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zK) {
                    break;
                }
                length--;
            } else if (zK) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static boolean y(CharSequence charSequence, CharSequence charSequence2) {
        kb.f(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (D(charSequence, (String) charSequence2, 0, false, 2) < 0) {
                return false;
            }
        } else if (B(charSequence, charSequence2, 0, charSequence.length(), false, false) < 0) {
            return false;
        }
        return true;
    }

    public static final int z(CharSequence charSequence) {
        kb.f(charSequence, "<this>");
        return charSequence.length() - 1;
    }
}
