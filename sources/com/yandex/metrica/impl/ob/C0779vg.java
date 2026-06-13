package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.IIdentifierCallback;
import com.yandex.metrica.impl.interact.CellularNetworkInfo;
import com.yandex.metrica.p;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0779vg {

    @NonNull
    private final C0804wg a;

    @NonNull
    private final InterfaceExecutorC0786vn b;

    @NonNull
    private final C0630pg c;

    @NonNull
    private final xo<Context> d;

    @NonNull
    private final xo<String> e;

    @NonNull
    private final Sm f;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$a */
    public class a extends Nm {
        public final /* synthetic */ Context a;
        public final /* synthetic */ IIdentifierCallback b;
        public final /* synthetic */ List c;

        public a(Context context, IIdentifierCallback iIdentifierCallback, List list) {
            this.a = context;
            this.b = iIdentifierCallback;
            this.c = list;
        }

        @Override // com.yandex.metrica.impl.ob.Nm
        public void a() {
            C0804wg c0804wg = C0779vg.this.a;
            Context context = this.a;
            c0804wg.getClass();
            C0517l3.a(context).a(this.b, this.c);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$b */
    public class b extends Mm<String> {
        public b() {
        }

        @Override // com.yandex.metrica.impl.ob.Mm
        public String a() {
            C0779vg.this.a.getClass();
            C0517l3 c0517l3K = C0517l3.k();
            if (c0517l3K == null) {
                return null;
            }
            return c0517l3K.e().a();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$c */
    public class c extends Mm<Boolean> {
        public c() {
        }

        @Override // com.yandex.metrica.impl.ob.Mm
        public Boolean a() {
            C0779vg.this.a.getClass();
            C0517l3 c0517l3K = C0517l3.k();
            if (c0517l3K == null) {
                return null;
            }
            return c0517l3K.e().b();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$d */
    public class d extends Nm {
        public final /* synthetic */ int a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ Map d;

        public d(int i, String str, String str2, Map map) {
            this.a = i;
            this.b = str;
            this.c = str2;
            this.d = map;
        }

        @Override // com.yandex.metrica.impl.ob.Nm
        public void a() {
            C0779vg.b(C0779vg.this).a(this.a, this.b, this.c, this.d);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$e */
    public class e extends Nm {
        public e() {
        }

        @Override // com.yandex.metrica.impl.ob.Nm
        public void a() {
            C0779vg.b(C0779vg.this).sendEventsBuffer();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$f */
    public class f extends Nm {
        public final /* synthetic */ boolean a;

        public f(boolean z) {
            this.a = z;
        }

        @Override // com.yandex.metrica.impl.ob.Nm
        public void a() {
            C0804wg c0804wg = C0779vg.this.a;
            boolean z = this.a;
            c0804wg.getClass();
            C0517l3.b(z);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$g */
    public class g extends Nm {
        public final /* synthetic */ p.Ucc a;
        public final /* synthetic */ boolean b;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$g$a */
        public class a implements Rl {
            public a() {
            }

            @Override // com.yandex.metrica.impl.ob.Rl
            public void onError(@NonNull String str) {
                g.this.a.onError(str);
            }

            @Override // com.yandex.metrica.impl.ob.Rl
            public void onResult(@NonNull JSONObject jSONObject) {
                g.this.a.onResult(jSONObject);
            }
        }

        public g(p.Ucc ucc, boolean z) {
            this.a = ucc;
            this.b = z;
        }

        @Override // com.yandex.metrica.impl.ob.Nm
        public void a() {
            C0779vg.b(C0779vg.this).a(new a(), this.b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vg$h */
    public class h extends Nm {
        public final /* synthetic */ Context a;
        public final /* synthetic */ Map b;

        public h(Context context, Map map) {
            this.a = context;
            this.b = map;
        }

        @Override // com.yandex.metrica.impl.ob.Nm
        public void a() {
            C0804wg c0804wg = C0779vg.this.a;
            Context context = this.a;
            c0804wg.getClass();
            C0517l3.a(context).a(this.b);
        }
    }

    public C0779vg(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull C0804wg c0804wg) {
        this(interfaceExecutorC0786vn, c0804wg, new C0630pg(c0804wg), new uo(new to("Context")), new uo(new to("Event name")), new Sm());
    }

    @Nullable
    public Future<String> b() {
        return ((C0761un) this.b).a(new b());
    }

    @Nullable
    public Future<Boolean> c() {
        return ((C0761un) this.b).a(new c());
    }

    @Nullable
    public String d(@NonNull Context context) {
        this.d.a(context);
        this.a.getClass();
        return C0517l3.a(context).a();
    }

    public C0779vg(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull C0804wg c0804wg, @NonNull C0630pg c0630pg, @NonNull xo<Context> xoVar, @NonNull xo<String> xoVar2, @NonNull Sm sm) {
        this.a = c0804wg;
        this.b = interfaceExecutorC0786vn;
        this.c = c0630pg;
        this.d = xoVar;
        this.e = xoVar2;
        this.f = sm;
    }

    public void a(@NonNull Context context, @NonNull IIdentifierCallback iIdentifierCallback, @NonNull List<String> list) {
        this.d.a(context);
        ((C0761un) this.b).execute(new a(context, iIdentifierCallback, list));
    }

    @Nullable
    public String b(@NonNull Context context) {
        this.d.a(context);
        this.a.getClass();
        return C0517l3.a(context).c();
    }

    @NonNull
    public String c(@NonNull Context context) {
        this.d.a(context);
        return context.getPackageName();
    }

    public boolean a() {
        this.a.getClass();
        return C0517l3.h();
    }

    public void d() {
        this.c.a(null);
        ((C0761un) this.b).execute(new e());
    }

    public static U0 b(C0779vg c0779vg) {
        c0779vg.a.getClass();
        return C0517l3.k().d().b();
    }

    @NonNull
    public String a(Context context) {
        this.d.a(context);
        return this.f.a(context) ? new CellularNetworkInfo(context).getCelluralInfo() : "";
    }

    public void a(int i, @NonNull String str, @Nullable String str2, @Nullable Map<String, String> map) {
        this.c.a(null);
        this.e.a(str);
        ((C0761un) this.b).execute(new d(i, str, str2, map));
    }

    public void a(@NonNull Context context, boolean z) {
        this.d.a(context);
        ((C0761un) this.b).execute(new f(z));
    }

    public void a(@NonNull p.Ucc ucc, boolean z) {
        this.a.getClass();
        if (!C0517l3.i()) {
            ucc.onError("Main API key is not activated");
            return;
        }
        ((C0761un) this.b).execute(new g(ucc, z));
    }

    public void a(@NonNull Context context, @Nullable Map<String, Object> map) {
        this.d.a(context);
        ((C0761un) this.b).execute(new h(context, map));
    }
}
