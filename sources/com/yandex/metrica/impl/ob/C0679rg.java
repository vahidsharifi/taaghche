package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.plugins.IPluginReporter;
import com.yandex.metrica.plugins.PluginErrorDetails;
import defpackage.cz3;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0679rg implements IPluginReporter {

    @NonNull
    private final Cg a;

    @NonNull
    private final cz3 b;

    @NonNull
    private final InterfaceExecutorC0786vn c;

    @NonNull
    private final InterfaceC0286bn<W0> d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rg$a */
    public class a implements Runnable {
        public final /* synthetic */ PluginErrorDetails a;

        public a(PluginErrorDetails pluginErrorDetails) {
            this.a = pluginErrorDetails;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0679rg.a(C0679rg.this).reportUnhandledException(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rg$b */
    public class b implements Runnable {
        public final /* synthetic */ PluginErrorDetails a;
        public final /* synthetic */ String b;

        public b(PluginErrorDetails pluginErrorDetails, String str) {
            this.a = pluginErrorDetails;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0679rg.a(C0679rg.this).reportError(this.a, this.b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rg$c */
    public class c implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ PluginErrorDetails c;

        public c(String str, String str2, PluginErrorDetails pluginErrorDetails) {
            this.a = str;
            this.b = str2;
            this.c = pluginErrorDetails;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0679rg.a(C0679rg.this).reportError(this.a, this.b, this.c);
        }
    }

    public C0679rg(@NonNull Cg cg, @NonNull cz3 cz3Var, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull InterfaceC0286bn<W0> interfaceC0286bn) {
        this.a = cg;
        this.b = cz3Var;
        this.c = interfaceExecutorC0786vn;
        this.d = interfaceC0286bn;
    }

    public static IPluginReporter a(C0679rg c0679rg) {
        return c0679rg.d.a().getPluginExtension();
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportError(@NonNull PluginErrorDetails pluginErrorDetails, @Nullable String str) {
        if (this.a.a(pluginErrorDetails, str)) {
            this.b.getClass();
            ((C0761un) this.c).execute(new b(pluginErrorDetails, str));
        }
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportUnhandledException(@NonNull PluginErrorDetails pluginErrorDetails) {
        this.a.reportUnhandledException(pluginErrorDetails);
        this.b.getClass();
        ((C0761un) this.c).execute(new a(pluginErrorDetails));
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportError(@NonNull String str, @Nullable String str2, @Nullable PluginErrorDetails pluginErrorDetails) {
        this.a.reportError(str, str2, pluginErrorDetails);
        this.b.getClass();
        ((C0761un) this.c).execute(new c(str, str2, pluginErrorDetails));
    }
}
