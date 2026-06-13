package com.yandex.metrica.impl.ob;

import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.plugins.PluginErrorDetails;
import defpackage.cz3;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0829xg {
    private final InterfaceExecutorC0786vn a;
    private final C0804wg b;
    private final C0630pg c;
    private final Bg d;
    private final cz3 e;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xg$a */
    public static final class a implements Runnable {
        public final /* synthetic */ PluginErrorDetails b;
        public final /* synthetic */ String c;

        public a(PluginErrorDetails pluginErrorDetails, String str) {
            this.b = pluginErrorDetails;
            this.c = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C0829xg.a(C0829xg.this).getPluginExtension().reportError(this.b, this.c);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xg$b */
    public static final class b implements Runnable {
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ PluginErrorDetails d;

        public b(String str, String str2, PluginErrorDetails pluginErrorDetails) {
            this.b = str;
            this.c = str2;
            this.d = pluginErrorDetails;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C0829xg.a(C0829xg.this).getPluginExtension().reportError(this.b, this.c, this.d);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xg$c */
    public static final class c implements Runnable {
        public final /* synthetic */ PluginErrorDetails b;

        public c(PluginErrorDetails pluginErrorDetails) {
            this.b = pluginErrorDetails;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C0829xg.a(C0829xg.this).getPluginExtension().reportUnhandledException(this.b);
        }
    }

    @VisibleForTesting
    public C0829xg(InterfaceExecutorC0786vn interfaceExecutorC0786vn, C0804wg c0804wg, C0630pg c0630pg, Bg bg, cz3 cz3Var) {
        this.a = interfaceExecutorC0786vn;
        this.b = c0804wg;
        this.c = c0630pg;
        this.d = bg;
        this.e = cz3Var;
    }

    public final void a(PluginErrorDetails pluginErrorDetails) {
        this.c.a(null);
        this.d.a().reportUnhandledException(pluginErrorDetails);
        cz3 cz3Var = this.e;
        defpackage.kb.c(pluginErrorDetails);
        cz3Var.getClass();
        ((C0761un) this.a).execute(new c(pluginErrorDetails));
    }

    public C0829xg(InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        this(interfaceExecutorC0786vn, new C0804wg());
    }

    private C0829xg(InterfaceExecutorC0786vn interfaceExecutorC0786vn, C0804wg c0804wg) {
        this(interfaceExecutorC0786vn, c0804wg, new C0630pg(c0804wg), new Bg(), new cz3(c0804wg, new X2()));
    }

    public final void a(PluginErrorDetails pluginErrorDetails, String str) {
        this.c.a(null);
        if (this.d.a().a(pluginErrorDetails, str)) {
            cz3 cz3Var = this.e;
            defpackage.kb.c(pluginErrorDetails);
            cz3Var.getClass();
            ((C0761un) this.a).execute(new a(pluginErrorDetails, str));
        }
    }

    public final void a(String str, String str2, PluginErrorDetails pluginErrorDetails) {
        this.c.a(null);
        this.d.a().reportError(str, str2, pluginErrorDetails);
        cz3 cz3Var = this.e;
        defpackage.kb.c(str);
        cz3Var.getClass();
        ((C0761un) this.a).execute(new b(str, str2, pluginErrorDetails));
    }

    public static final U0 a(C0829xg c0829xg) {
        c0829xg.b.getClass();
        C0517l3 c0517l3K = C0517l3.k();
        defpackage.kb.c(c0517l3K);
        C0714t1 c0714t1D = c0517l3K.d();
        defpackage.kb.c(c0714t1D);
        U0 u0B = c0714t1D.b();
        defpackage.kb.e(u0B, "provider.peekInitialized…erProvider!!.mainReporter");
        return u0B;
    }
}
