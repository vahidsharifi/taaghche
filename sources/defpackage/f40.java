package defpackage;

import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class f40 {
    public HashMap a = new HashMap();
    public hj3 b = new hj3();

    public final hj3 a(String str) {
        if (str != null) {
            return (hj3) this.a.get(str.toLowerCase());
        }
        return null;
    }
}
