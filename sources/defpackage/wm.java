package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class wm {
    public int a;
    public String b;
    public fo c;
    public boolean d = false;
    public ArrayList<a> e = new ArrayList<>();
    public oi3 f;

    public interface a {
        void o();

        void p(fo foVar);
    }

    public wm(oi3 oi3Var, int i, String str) {
        this.f = oi3Var;
        this.a = i;
        this.b = str;
    }

    public final void a(a aVar) {
        fo foVar = this.c;
        if (foVar != null) {
            aVar.p(foVar);
            return;
        }
        if (!this.e.contains(aVar)) {
            this.e.add(aVar);
        }
        if (this.d) {
            return;
        }
        this.d = true;
        this.f.b.f(this.b, this.a, new vm(this));
    }
}
