package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class yt1 implements ol {
    public final String a;
    public final List<se2> b;
    public final boolean c;

    public yt1(String str, List<se2> list, boolean z) {
        this.a = str;
        this.b = Collections.unmodifiableList(new ArrayList(list));
        this.c = z;
    }

    @Override // defpackage.ol
    public final String getDescription() {
        return h0.a(p12.a("method '"), this.a, "'");
    }
}
