package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class qm2 {
    public static List<a> a = new ArrayList();
    public static qm2 b;

    public interface a {
        void a(String str);
    }

    public static qm2 a() {
        if (b == null) {
            b = new qm2();
        }
        return b;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<qm2$a>] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<qm2$a>] */
    public final void b(a aVar) {
        if (a.contains(aVar)) {
            return;
        }
        a.add(aVar);
    }
}
