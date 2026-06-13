package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class ez3 {
    public String a;
    public String b;
    public Map<String, String> c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ez3.class != obj.getClass()) {
            return false;
        }
        ez3 ez3Var = (ez3) obj;
        String str = this.a;
        if (str == null ? ez3Var.a != null : !str.equals(ez3Var.a)) {
            return false;
        }
        String str2 = this.b;
        if (str2 == null ? ez3Var.b != null : !str2.equals(ez3Var.b)) {
            return false;
        }
        Map<String, String> map = this.c;
        Map<String, String> map2 = ez3Var.c;
        return map != null ? map.equals(map2) : map2 == null;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Map<String, String> map = this.c;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }
}
