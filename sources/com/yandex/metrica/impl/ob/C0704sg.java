package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.yandex.metrica.Revenue;
import com.yandex.metrica.a;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import com.yandex.metrica.plugins.IPluginReporter;
import com.yandex.metrica.profile.UserProfile;
import defpackage.cz3;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0704sg implements W0 {

    @NonNull
    private final C0804wg a;

    @NonNull
    private final Eg b;

    @NonNull
    private final InterfaceExecutorC0786vn c;

    @NonNull
    private final Context d;

    @NonNull
    private final Ag e;

    @NonNull
    private final com.yandex.metrica.a f;

    @NonNull
    private final cz3 g;

    @NonNull
    private final C0679rg h;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$a */
    public class a implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0704sg.this.a().b(this.a, this.b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$b */
    public class b implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public b(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0704sg.this.a().d(this.a, this.b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$c */
    public class c implements InterfaceC0286bn<W0> {
        public final /* synthetic */ C0804wg a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ com.yandex.metrica.a c;

        public c(C0804wg c0804wg, Context context, com.yandex.metrica.a aVar) {
            this.a = c0804wg;
            this.b = context;
            this.c = aVar;
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0286bn
        public W0 a() {
            C0804wg c0804wg = this.a;
            Context context = this.b;
            com.yandex.metrica.a aVar = this.c;
            c0804wg.getClass();
            return C0517l3.a(context).a(aVar);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$d */
    public class d implements Runnable {
        public final /* synthetic */ String a;

        public d(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0704sg.this.a().reportEvent(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$e */
    public class e implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public e(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0704sg.this.a().reportEvent(this.a, this.b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$f */
    public class f implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ List b;

        public f(String str, List list) {
            this.a = str;
            this.b = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0704sg.this.a().reportEvent(this.a, U2.a(this.b));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$g */
    public class g implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ Throwable b;

        public g(String str, Throwable th) {
            this.a = str;
            this.b = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0704sg.this.a().reportError(this.a, this.b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$h */
    public class h implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ Throwable c;

        public h(String str, String str2, Throwable th) {
            this.a = str;
            this.b = str2;
            this.c = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0704sg.this.a().reportError(this.a, this.b, this.c);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$i */
    public class i implements Runnable {
        public final /* synthetic */ Throwable a;

        public i(Throwable th) {
            this.a = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0704sg.this.a().reportUnhandledException(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$j */
    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0704sg.this.a().resumeSession();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$k */
    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0704sg.this.a().pauseSession();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$l */
    public class l implements Runnable {
        public final /* synthetic */ String a;

        public l(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0704sg.this.a().setUserProfileID(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$m */
    public class m implements Runnable {
        public final /* synthetic */ C0621p7 a;

        public m(C0621p7 c0621p7) {
            this.a = c0621p7;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0704sg.this.a().a(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$n */
    public class n implements Runnable {
        public final /* synthetic */ UserProfile a;

        public n(UserProfile userProfile) {
            this.a = userProfile;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0704sg.this.a().reportUserProfile(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$o */
    public class o implements Runnable {
        public final /* synthetic */ Revenue a;

        public o(Revenue revenue) {
            this.a = revenue;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0704sg.this.a().reportRevenue(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$p */
    public class p implements Runnable {
        public final /* synthetic */ ECommerceEvent a;

        public p(ECommerceEvent eCommerceEvent) {
            this.a = eCommerceEvent;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0704sg.this.a().reportECommerce(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$q */
    public class q implements Runnable {
        public final /* synthetic */ boolean a;

        public q(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0704sg.this.a().setStatisticsSending(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$r */
    public class r implements Runnable {
        public final /* synthetic */ com.yandex.metrica.a a;

        public r(com.yandex.metrica.a aVar) {
            this.a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0704sg.a(C0704sg.this, this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$s */
    public class s implements Runnable {
        public final /* synthetic */ com.yandex.metrica.a a;

        public s(com.yandex.metrica.a aVar) {
            this.a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0704sg.a(C0704sg.this, this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$t */
    public class t implements Runnable {
        public final /* synthetic */ C0347e7 a;

        public t(C0347e7 c0347e7) {
            this.a = c0347e7;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0704sg.this.a().a(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$u */
    public class u implements Runnable {
        public u() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0704sg.this.a().b();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$v */
    public class v implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ JSONObject b;

        public v(String str, JSONObject jSONObject) {
            this.a = str;
            this.b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0704sg.this.a().a(this.a, this.b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sg$w */
    public class w implements Runnable {
        public w() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0704sg.this.a().sendEventsBuffer();
        }
    }

    public C0704sg(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull Context context, @NonNull String str) {
        this(interfaceExecutorC0786vn, context.getApplicationContext(), str, new C0804wg());
    }

    @NonNull
    @WorkerThread
    public final W0 a() {
        C0804wg c0804wg = this.a;
        Context context = this.d;
        com.yandex.metrica.a aVar = this.f;
        c0804wg.getClass();
        return C0517l3.a(context).a(aVar);
    }

    @Override // com.yandex.metrica.impl.ob.W0
    public void b() {
        this.g.getClass();
        ((C0761un) this.c).execute(new u());
    }

    public void d(@NonNull String str) {
        com.yandex.metrica.a aVar = new com.yandex.metrica.a(new a.C0115a(str));
        this.g.getClass();
        ((C0761un) this.c).execute(new r(aVar));
    }

    @Override // com.yandex.metrica.IReporter
    @NonNull
    public IPluginReporter getPluginExtension() {
        return this.h;
    }

    @Override // com.yandex.metrica.IReporter
    public void pauseSession() {
        this.b.getClass();
        this.g.getClass();
        ((C0761un) this.c).execute(new k());
    }

    @Override // com.yandex.metrica.IReporter
    public void reportECommerce(@NonNull ECommerceEvent eCommerceEvent) {
        this.b.reportECommerce(eCommerceEvent);
        this.g.getClass();
        ((C0761un) this.c).execute(new p(eCommerceEvent));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable Throwable th) {
        this.b.reportError(str, th);
        this.g.getClass();
        if (th == null) {
            th = new S6();
            th.fillInStackTrace();
        }
        ((C0761un) this.c).execute(new g(str, th));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str) {
        this.b.reportEvent(str);
        this.g.getClass();
        ((C0761un) this.c).execute(new d(str));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportRevenue(@NonNull Revenue revenue) {
        this.b.reportRevenue(revenue);
        this.g.getClass();
        ((C0761un) this.c).execute(new o(revenue));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportUnhandledException(@NonNull Throwable th) {
        this.b.reportUnhandledException(th);
        this.g.getClass();
        ((C0761un) this.c).execute(new i(th));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportUserProfile(@NonNull UserProfile userProfile) {
        this.b.reportUserProfile(userProfile);
        this.g.getClass();
        ((C0761un) this.c).execute(new n(userProfile));
    }

    @Override // com.yandex.metrica.IReporter
    public void resumeSession() {
        this.b.getClass();
        this.g.getClass();
        ((C0761un) this.c).execute(new j());
    }

    @Override // com.yandex.metrica.IReporter
    public void sendEventsBuffer() {
        this.b.getClass();
        this.g.getClass();
        ((C0761un) this.c).execute(new w());
    }

    @Override // com.yandex.metrica.IReporter
    public void setStatisticsSending(boolean z) {
        this.b.getClass();
        this.g.getClass();
        ((C0761un) this.c).execute(new q(z));
    }

    @Override // com.yandex.metrica.IReporter
    public void setUserProfileID(@Nullable String str) {
        this.b.getClass();
        this.g.getClass();
        ((C0761un) this.c).execute(new l(str));
    }

    private C0704sg(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull Context context, @NonNull String str, @NonNull C0804wg c0804wg) {
        this(interfaceExecutorC0786vn, context, new Eg(), c0804wg, new Ag(), new cz3(c0804wg, new X2()), new com.yandex.metrica.a(new a.C0115a(str)));
    }

    @Override // com.yandex.metrica.impl.ob.W0, defpackage.xy3
    public void b(@Nullable String str, @Nullable String str2) {
        this.b.getClass();
        this.g.getClass();
        ((C0761un) this.c).execute(new a(str, str2));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0264b1
    public void a(@NonNull C0621p7 c0621p7) {
        this.g.getClass();
        ((C0761un) this.c).execute(new m(c0621p7));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str, @Nullable String str2) {
        this.b.reportEvent(str, str2);
        this.g.getClass();
        ((C0761un) this.c).execute(new e(str, str2));
    }

    @Override // com.yandex.metrica.impl.ob.W0, defpackage.xy3
    public void d(@NonNull String str, @Nullable String str2) {
        this.b.d(str, str2);
        this.g.getClass();
        ((C0761un) this.c).execute(new b(str, str2));
    }

    private C0704sg(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull Context context, @NonNull Eg eg, @NonNull C0804wg c0804wg, @NonNull Ag ag, @NonNull cz3 cz3Var, @NonNull com.yandex.metrica.a aVar) {
        this(interfaceExecutorC0786vn, context, eg, c0804wg, ag, cz3Var, aVar, new C0679rg(eg.a(), cz3Var, interfaceExecutorC0786vn, new c(c0804wg, context, aVar)));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable String str2) {
        reportError(str, str2, null);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0264b1
    public void a(@NonNull C0347e7 c0347e7) {
        this.g.getClass();
        ((C0761un) this.c).execute(new t(c0347e7));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable String str2, @Nullable Throwable th) {
        this.b.reportError(str, str2, th);
        ((C0761un) this.c).execute(new h(str, str2, th));
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str, @Nullable Map<String, Object> map) {
        this.b.reportEvent(str, map);
        this.g.getClass();
        List listA = U2.a((Map) map);
        ((C0761un) this.c).execute(new f(str, listA));
    }

    @VisibleForTesting
    public C0704sg(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull Context context, @NonNull Eg eg, @NonNull C0804wg c0804wg, @NonNull Ag ag, @NonNull cz3 cz3Var, @NonNull com.yandex.metrica.a aVar, @NonNull C0679rg c0679rg) {
        this.c = interfaceExecutorC0786vn;
        this.d = context;
        this.b = eg;
        this.a = c0804wg;
        this.e = ag;
        this.g = cz3Var;
        this.f = aVar;
        this.h = c0679rg;
    }

    @Override // com.yandex.metrica.impl.ob.W0
    public void a(@NonNull String str, @NonNull JSONObject jSONObject) {
        this.g.getClass();
        ((C0761un) this.c).execute(new v(str, jSONObject));
    }

    public void a(@NonNull com.yandex.metrica.a aVar) {
        com.yandex.metrica.a aVarA = this.e.a(aVar);
        this.g.getClass();
        ((C0761un) this.c).execute(new s(aVarA));
    }

    public static void a(C0704sg c0704sg, com.yandex.metrica.a aVar) {
        C0804wg c0804wg = c0704sg.a;
        Context context = c0704sg.d;
        c0804wg.getClass();
        C0517l3.a(context).c(aVar);
    }
}
