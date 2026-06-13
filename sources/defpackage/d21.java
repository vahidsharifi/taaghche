package defpackage;

import androidx.browser.trusted.sharing.ShareTarget;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class d21 extends dw2 {
    public static final g22 c = g22.b(ShareTarget.ENCODING_TYPE_URL_ENCODED);
    public final List<String> a;
    public final List<String> b;

    public static final class a {
        public final List<String> a = new ArrayList();
        public final List<String> b = new ArrayList();
    }

    public d21(List<String> list, List<String> list2) {
        this.a = ps3.p(list);
        this.b = ps3.p(list2);
    }

    @Override // defpackage.dw2
    public final long a() {
        return e(null, true);
    }

    @Override // defpackage.dw2
    public final g22 b() {
        return c;
    }

    @Override // defpackage.dw2
    public final void d(is isVar) {
        e(isVar, false);
    }

    public final long e(is isVar, boolean z) {
        fs fsVar = z ? new fs() : isVar.h();
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                fsVar.o0(38);
            }
            fsVar.u0(this.a.get(i));
            fsVar.o0(61);
            fsVar.u0(this.b.get(i));
        }
        if (!z) {
            return 0L;
        }
        long j = fsVar.b;
        fsVar.b();
        return j;
    }
}
