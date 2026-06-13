package defpackage;

import defpackage.c00;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class xd3 {
    public final c00 a;
    public final b b;
    public final int c;

    public static abstract class a extends z<String> {
        public final CharSequence c;
        public final c00 d;
        public int g;
        public int f = 0;
        public final boolean e = false;

        public a(xd3 xd3Var, CharSequence charSequence) {
            this.d = xd3Var.a;
            this.g = xd3Var.c;
            this.c = charSequence;
        }
    }

    public interface b {
    }

    public xd3(b bVar) {
        c00.d dVar = c00.d.b;
        this.b = bVar;
        this.a = dVar;
        this.c = Integer.MAX_VALUE;
    }

    public final List<String> a(CharSequence charSequence) {
        charSequence.getClass();
        wd3 wd3Var = (wd3) this.b;
        wd3Var.getClass();
        vd3 vd3Var = new vd3(wd3Var, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (vd3Var.hasNext()) {
            arrayList.add(vd3Var.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
