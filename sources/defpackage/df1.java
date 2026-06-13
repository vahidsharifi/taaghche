package defpackage;

import defpackage.cf1;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class df1 implements Runnable, o83, p83 {
    public final cf1 a;
    public final String b;
    public final String c;
    public final Map<String, String> d;
    public final cf1.a e;
    public final p83 f;

    public df1(cf1 cf1Var, String str, String str2, Map<String, String> map, cf1.a aVar, p83 p83Var) {
        this.a = cf1Var;
        this.b = str;
        this.c = str2;
        this.d = map;
        this.e = aVar;
        this.f = p83Var;
    }

    @Override // defpackage.p83
    public final void a(qf1 qf1Var) {
        this.f.a(qf1Var);
    }

    @Override // defpackage.p83
    public void b(Exception exc) {
        this.f.b(exc);
    }

    @Override // java.lang.Runnable
    public final synchronized void run() {
        this.a.B(this.b, this.c, this.d, this.e, this);
    }
}
