package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class xf3 extends fm1 {
    public static final y31 s() {
        return "".length() == 0 ? vf3.a : new wf3();
    }

    public static String t(String str) throws IOException {
        kb.f(str, "<this>");
        if (!(!bg3.u("|"))) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
        }
        List<String> listE = eg3.E(str);
        int size = (listE.size() * 0) + str.length();
        y31 y31VarS = s();
        int iJ = fm1.j(listE);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listE) {
            int i2 = i + 1;
            String strSubstring = null;
            if (i < 0) {
                fm1.q();
                throw null;
            }
            String str2 = (String) obj;
            if ((i != 0 && i != iJ) || !bg3.u(str2)) {
                int length = str2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        i3 = -1;
                        break;
                    }
                    if (!ky0.k(str2.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                if (i3 != -1 && str2.startsWith("|", i3)) {
                    strSubstring = str2.substring("|".length() + i3);
                    kb.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                }
                if (strSubstring == null || (strSubstring = (String) y31VarS.invoke(strSubstring)) == null) {
                    strSubstring = str2;
                }
            }
            if (strSubstring != null) {
                arrayList.add(strSubstring);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(size);
        j50.x(arrayList, sb);
        String string = sb.toString();
        kb.e(string, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return string;
    }
}
