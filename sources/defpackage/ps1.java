package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class ps1 {
    public boolean a = false;
    public boolean b = false;
    public boolean c = false;
    public ArrayList<a> d = new ArrayList<>();
    public oi3 e;
    public om f;
    public g60 g;
    public pk2 h;

    public interface a {
        void L0(boolean z);

        void Z0();

        void q0(boolean z);
    }

    public ps1(oi3 oi3Var, om omVar, pk2 pk2Var) {
        this.e = oi3Var;
        this.f = omVar;
        this.g = oi3Var.g;
        this.h = pk2Var;
    }

    public static void a(ps1 ps1Var, boolean z) {
        Iterator<a> it = ps1Var.d.iterator();
        while (it.hasNext()) {
            it.next().L0(z);
        }
    }

    public final void b(boolean z) {
        if (z) {
            this.c = false;
            this.a = false;
        }
        if (this.c || this.b) {
            return;
        }
        Iterator<a> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().Z0();
        }
        this.b = true;
        this.e.b.A(new os1(this));
    }
}
