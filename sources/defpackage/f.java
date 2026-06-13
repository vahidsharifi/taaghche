package defpackage;

import defpackage.cf1;
import java.net.URL;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f implements cf1.a {
    @Override // cf1.a
    public final void a(URL url, Map<String, String> map) {
        if (by2.a <= 2) {
            url.toString();
            HashMap map2 = new HashMap(map);
            String str = (String) map2.get("App-Secret");
            if (str != null) {
                Class[] clsArr = vf1.a;
                int length = str.length() - (str.length() < 8 ? 0 : 8);
                char[] cArr = new char[length];
                Arrays.fill(cArr, '*');
                map2.put("App-Secret", new String(cArr) + str.substring(length));
            }
            map2.toString();
        }
    }
}
