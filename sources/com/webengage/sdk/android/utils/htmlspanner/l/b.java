package com.webengage.sdk.android.utils.htmlspanner.l;

import com.webengage.sdk.android.utils.htmlspanner.n.a;
import com.webengage.sdk.android.utils.htmlspanner.n.c;

/* JADX INFO: loaded from: classes2.dex */
public class b extends i {
    private final com.webengage.sdk.android.utils.htmlspanner.n.c c;
    private final com.webengage.sdk.android.utils.htmlspanner.n.c d;

    public b(float f, float f2) {
        c.a aVar = c.a.EM;
        this.c = new com.webengage.sdk.android.utils.htmlspanner.n.c(f, aVar);
        this.d = new com.webengage.sdk.android.utils.htmlspanner.n.c(f2, aVar);
    }

    @Override // com.webengage.sdk.android.utils.htmlspanner.l.i
    public com.webengage.sdk.android.utils.htmlspanner.n.a c() {
        return super.c().b(this.c).a(a.d.BOLD).a(a.b.BLOCK).d(this.d).g(this.d);
    }
}
