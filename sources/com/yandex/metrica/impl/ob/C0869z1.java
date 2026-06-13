package com.yandex.metrica.impl.ob;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.MetricaService;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0869z1 implements InterfaceC0839y1 {
    private InterfaceExecutorC0786vn a;
    private InterfaceC0839y1 b;

    @NonNull
    private final C0590o1 c;
    private boolean d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1$a */
    public class a extends Nm {
        public final /* synthetic */ Bundle a;

        public a(Bundle bundle) {
            this.a = bundle;
        }

        @Override // com.yandex.metrica.impl.ob.Nm
        public void a() {
            C0869z1.this.b.b(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1$b */
    public class b extends Nm {
        public final /* synthetic */ Bundle a;

        public b(Bundle bundle) {
            this.a = bundle;
        }

        @Override // com.yandex.metrica.impl.ob.Nm
        public void a() {
            C0869z1.this.b.a(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1$c */
    public class c extends Nm {
        public final /* synthetic */ Configuration a;

        public c(Configuration configuration) {
            this.a = configuration;
        }

        @Override // com.yandex.metrica.impl.ob.Nm
        public void a() {
            C0869z1.this.b.onConfigurationChanged(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1$d */
    public class d extends Nm {
        public d() {
        }

        @Override // com.yandex.metrica.impl.ob.Nm
        public void a() {
            synchronized (C0869z1.this) {
                if (C0869z1.this.d) {
                    C0869z1.this.c.e();
                    C0869z1.this.b.a();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1$e */
    public class e extends Nm {
        public final /* synthetic */ Intent a;
        public final /* synthetic */ int b;

        public e(Intent intent, int i) {
            this.a = intent;
            this.b = i;
        }

        @Override // com.yandex.metrica.impl.ob.Nm
        public void a() {
            C0869z1.this.b.a(this.a, this.b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1$f */
    public class f extends Nm {
        public final /* synthetic */ Intent a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;

        public f(Intent intent, int i, int i2) {
            this.a = intent;
            this.b = i;
            this.c = i2;
        }

        @Override // com.yandex.metrica.impl.ob.Nm
        public void a() {
            C0869z1.this.b.a(this.a, this.b, this.c);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1$g */
    public class g extends Nm {
        public final /* synthetic */ Intent a;

        public g(Intent intent) {
            this.a = intent;
        }

        @Override // com.yandex.metrica.impl.ob.Nm
        public void a() {
            C0869z1.this.b.a(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1$h */
    public class h extends Nm {
        public final /* synthetic */ Intent a;

        public h(Intent intent) {
            this.a = intent;
        }

        @Override // com.yandex.metrica.impl.ob.Nm
        public void a() {
            C0869z1.this.b.c(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1$i */
    public class i extends Nm {
        public final /* synthetic */ Intent a;

        public i(Intent intent) {
            this.a = intent;
        }

        @Override // com.yandex.metrica.impl.ob.Nm
        public void a() {
            C0869z1.this.b.b(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1$j */
    public class j extends Nm {
        public final /* synthetic */ String a;
        public final /* synthetic */ int b;
        public final /* synthetic */ String c;
        public final /* synthetic */ Bundle d;

        public j(String str, int i, String str2, Bundle bundle) {
            this.a = str;
            this.b = i;
            this.c = str2;
            this.d = bundle;
        }

        @Override // com.yandex.metrica.impl.ob.Nm
        public void a() {
            C0869z1.this.b.a(this.a, this.b, this.c, this.d);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1$k */
    public class k extends Nm {
        public final /* synthetic */ Bundle a;

        public k(Bundle bundle) {
            this.a = bundle;
        }

        @Override // com.yandex.metrica.impl.ob.Nm
        public void a() {
            C0869z1.this.b.reportData(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1$l */
    public class l extends Nm {
        public final /* synthetic */ int a;
        public final /* synthetic */ Bundle b;

        public l(int i, Bundle bundle) {
            this.a = i;
            this.b = bundle;
        }

        @Override // com.yandex.metrica.impl.ob.Nm
        public void a() {
            C0869z1.this.b.a(this.a, this.b);
        }
    }

    public C0869z1(@NonNull InterfaceC0839y1 interfaceC0839y1) {
        this(P0.i().s().d(), interfaceC0839y1, P0.i().j());
    }

    @Override // com.yandex.metrica.impl.ob.O1
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        ((C0761un) this.a).execute(new c(configuration));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0839y1
    public void reportData(Bundle bundle) {
        ((C0761un) this.a).execute(new k(bundle));
    }

    @Override // com.yandex.metrica.impl.ob.O1
    public synchronized void a() {
        this.d = true;
        ((C0761un) this.a).execute(new d());
    }

    @Override // com.yandex.metrica.impl.ob.O1
    public void b(Intent intent) {
        ((C0761un) this.a).execute(new i(intent));
    }

    @Override // com.yandex.metrica.impl.ob.O1
    public void c(Intent intent) {
        ((C0761un) this.a).execute(new h(intent));
    }

    @Override // com.yandex.metrica.impl.ob.O1
    public void b() {
        ((C0761un) this.a).d();
        synchronized (this) {
            this.c.f();
            this.d = false;
        }
        this.b.b();
    }

    @VisibleForTesting
    public C0869z1(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull InterfaceC0839y1 interfaceC0839y1, @NonNull C0590o1 c0590o1) {
        this.d = false;
        this.a = interfaceExecutorC0786vn;
        this.b = interfaceC0839y1;
        this.c = c0590o1;
    }

    @Override // com.yandex.metrica.impl.ob.O1
    public void a(Intent intent, int i2) {
        ((C0761un) this.a).execute(new e(intent, i2));
    }

    @Override // com.yandex.metrica.impl.ob.O1
    public void a(Intent intent, int i2, int i3) {
        ((C0761un) this.a).execute(new f(intent, i2, i3));
    }

    @Override // com.yandex.metrica.impl.ob.O1
    public void a(Intent intent) {
        ((C0761un) this.a).execute(new g(intent));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0839y1
    public void a(String str, int i2, String str2, Bundle bundle) {
        ((C0761un) this.a).execute(new j(str, i2, str2, bundle));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0839y1
    public void a(int i2, Bundle bundle) {
        ((C0761un) this.a).execute(new l(i2, bundle));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0839y1
    public void a(@NonNull Bundle bundle) {
        ((C0761un) this.a).execute(new b(bundle));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0839y1
    public void a(@NonNull MetricaService.e eVar) {
        this.b.a(eVar);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0839y1
    public void b(@NonNull Bundle bundle) {
        ((C0761un) this.a).execute(new a(bundle));
    }
}
