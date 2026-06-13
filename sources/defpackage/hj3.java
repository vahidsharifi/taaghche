package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class hj3 {
    public Map<String, String> b = new LinkedHashMap();
    public List<fe> c = new ArrayList();
    public boolean a = true;

    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.LinkedHashMap, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList, java.util.List<fe>] */
    public final Map<String, String> a(Map<String, String> map) {
        boolean z = this.a;
        boolean z2 = (this.b == null && this.c == null) ? false : true;
        if (!z2 && z) {
            return map;
        }
        LinkedHashMap linkedHashMap = z ? new LinkedHashMap(map) : new LinkedHashMap();
        if (z2) {
            for (Map.Entry entry : this.b.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (str2 == null) {
                    linkedHashMap.remove(str);
                } else {
                    linkedHashMap.put(str, b(str2, map));
                }
            }
            for (fe feVar : this.c) {
                for (Map.Entry<String, String> entry2 : map.entrySet()) {
                    String key = entry2.getKey();
                    entry2.getValue();
                    if (feVar.a()) {
                        String strB = feVar.b();
                        if (strB == null) {
                            linkedHashMap.remove(key);
                        } else {
                            linkedHashMap.put(key, b(strB, map));
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public final String b(String str, Map<String, String> map) {
        StringBuffer stringBuffer = new StringBuffer();
        int iIndexOf = str.indexOf("${");
        int iIndexOf2 = -1;
        while (iIndexOf >= 0 && iIndexOf < str.length()) {
            stringBuffer.append(str.substring(iIndexOf2 + 1, iIndexOf));
            iIndexOf2 = str.indexOf("}", iIndexOf);
            if (iIndexOf2 > iIndexOf) {
                String str2 = map != null ? map.get(str.substring(iIndexOf + 2, iIndexOf2).toLowerCase()) : "";
                stringBuffer.append(str2 != null ? str2.toString() : "");
            }
            iIndexOf = str.indexOf("${", Math.max(iIndexOf2 + 1, iIndexOf + 1));
        }
        stringBuffer.append(str.substring(iIndexOf2 + 1));
        return stringBuffer.toString();
    }
}
