package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class c23 {
    public static final v13 a = j03.a(new h());
    public static final v13 b = j03.a(new b());
    public static final v13 c = j03.a(new c());

    public static final class a {
        public static final s70 a = new s70();
    }

    public static final class b implements Callable<v13> {
        @Override // java.util.concurrent.Callable
        public final v13 call() {
            return a.a;
        }
    }

    public static final class c implements Callable<v13> {
        @Override // java.util.concurrent.Callable
        public final v13 call() {
            return d.a;
        }
    }

    public static final class d {
        public static final rl1 a = new rl1();
    }

    public static final class e {
        public static final i92 a = new i92();
    }

    public static final class f implements Callable<v13> {
        @Override // java.util.concurrent.Callable
        public final v13 call() {
            return e.a;
        }
    }

    public static final class g {
        public static final zb3 a = new zb3();
    }

    public static final class h implements Callable<v13> {
        @Override // java.util.concurrent.Callable
        public final v13 call() {
            return g.a;
        }
    }

    static {
        bn3 bn3Var = bn3.a;
        j03.a(new f());
    }
}
