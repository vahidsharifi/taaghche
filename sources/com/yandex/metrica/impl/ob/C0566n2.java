package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.CounterConfiguration;
import com.yandex.metrica.IMetricaService;
import com.yandex.metrica.impl.ob.C0591o2;
import defpackage.dz3;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0566n2 implements Z0 {
    private final Context a;
    private C0814x1 b;
    private C0689s1 c;

    @NonNull
    private final C0263b0 d;
    private Ni e;
    private final C0820x7 f;

    @NonNull
    private final C0322d7 g;
    private final C0591o2 h = new C0591o2(this);

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n2$a */
    public class a implements C0591o2.e {
        public final /* synthetic */ Map a;
        public final /* synthetic */ C0491k2 b;

        public a(Map map, C0491k2 c0491k2) {
            this.a = map;
            this.b = c0491k2;
        }

        @Override // com.yandex.metrica.impl.ob.C0591o2.e
        public C0489k0 a(C0489k0 c0489k0) {
            C0566n2 c0566n2 = C0566n2.this;
            C0489k0 c0489k0F = c0489k0.f(Bm.g(this.a));
            C0491k2 c0491k2 = this.b;
            c0566n2.getClass();
            if (J0.f(c0489k0F.e)) {
                c0489k0F.c(c0491k2.c.a());
            }
            return c0489k0F;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n2$b */
    public class b implements C0591o2.e {
        public final /* synthetic */ C0331dg a;

        public b(C0566n2 c0566n2, C0331dg c0331dg) {
            this.a = c0331dg;
        }

        @Override // com.yandex.metrica.impl.ob.C0591o2.e
        public C0489k0 a(C0489k0 c0489k0) {
            return c0489k0.f(new String(Base64.encode(AbstractC0339e.a(this.a), 0)));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n2$c */
    public class c implements C0591o2.e {
        public final /* synthetic */ String a;

        public c(C0566n2 c0566n2, String str) {
            this.a = str;
        }

        @Override // com.yandex.metrica.impl.ob.C0591o2.e
        public C0489k0 a(C0489k0 c0489k0) {
            return c0489k0.f(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n2$d */
    public class d implements C0591o2.e {
        public final /* synthetic */ C0641q2 a;

        public d(C0566n2 c0566n2, C0641q2 c0641q2) {
            this.a = c0641q2;
        }

        @Override // com.yandex.metrica.impl.ob.C0591o2.e
        public C0489k0 a(C0489k0 c0489k0) {
            Pair<byte[], Integer> pairA = this.a.a();
            C0489k0 c0489k0F = c0489k0.f(new String(Base64.encode((byte[]) pairA.first, 0)));
            c0489k0F.h = ((Integer) pairA.second).intValue();
            return c0489k0F;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n2$e */
    public class e implements C0591o2.e {
        public final /* synthetic */ C0799wb a;

        public e(C0566n2 c0566n2, C0799wb c0799wb) {
            this.a = c0799wb;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yandex.metrica.impl.ob.C0591o2.e
        public C0489k0 a(C0489k0 c0489k0) {
            C0489k0 c0489k0F = c0489k0.f(V0.a(AbstractC0339e.a((AbstractC0339e) this.a.a)));
            c0489k0F.h = this.a.b.a();
            return c0489k0F;
        }
    }

    @VisibleForTesting
    public C0566n2(U3 u3, Context context, @NonNull C0814x1 c0814x1, @NonNull C0820x7 c0820x7, @NonNull C0322d7 c0322d7) {
        this.b = c0814x1;
        this.a = context;
        this.d = new C0263b0(u3);
        this.f = c0820x7;
        this.g = c0322d7;
    }

    public void a(@Nullable C0689s1 c0689s1) {
        this.c = c0689s1;
    }

    public void b(C0491k2 c0491k2) {
        Se se = c0491k2.d;
        String strE = c0491k2.e();
        Lm lmA = a(c0491k2);
        List<Integer> list = J0.i;
        JSONObject jSONObject = new JSONObject();
        if (se != null) {
            se.a(jSONObject);
        }
        a(new S(jSONObject.toString(), "", EnumC0490k1.EVENT_TYPE_ACTIVATION.b(), 0, lmA).d(strE), c0491k2);
    }

    public void c(C0491k2 c0491k2) {
        C0489k0 c0489k0 = new C0489k0();
        c0489k0.e = EnumC0490k1.EVENT_TYPE_APP_ENVIRONMENT_CLEARED.b();
        a(new C0591o2.f(c0489k0, c0491k2));
    }

    public void d() {
        this.b.g();
    }

    public void e() {
        this.b.f();
    }

    public void f() {
        this.b.a();
    }

    public void g() {
        this.b.c();
    }

    public void a(Ni ni) {
        this.e = ni;
        this.d.a(ni);
    }

    public void a(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3) {
        if (U2.a(bool)) {
            this.d.b().g(bool.booleanValue());
        }
        if (U2.a(bool2)) {
            this.d.b().i(bool2.booleanValue());
        }
        if (U2.a(bool3)) {
            CounterConfiguration counterConfigurationB = this.d.b();
            boolean zBooleanValue = bool3.booleanValue();
            synchronized (counterConfigurationB) {
                counterConfigurationB.a.put("CFG_LOCATION_ALLOWED_BY_BRIDGE", Boolean.valueOf(zBooleanValue));
            }
        }
        C0489k0 c0489k0 = new C0489k0();
        c0489k0.e = EnumC0490k1.EVENT_TYPE_UPDATE_PRE_ACTIVATION_CONFIG.b();
        a(c0489k0, this.d);
    }

    public C0814x1 c() {
        return this.b;
    }

    public Future<Void> b(@NonNull U3 u3) {
        return this.h.queueResumeUserSession(u3);
    }

    public void b(String str) {
        this.d.a().b(str);
    }

    public void b(@NonNull C0621p7 c0621p7, C0491k2 c0491k2) {
        this.b.f();
        a(this.g.a(c0621p7, c0491k2));
    }

    public void a(@Nullable String str, C0491k2 c0491k2) {
        try {
            a(J0.c(V0.a(AbstractC0339e.a(this.f.b(new L7(str == null ? new byte[0] : str.getBytes("UTF-8"), new K7(O7.USER, null))))), a(c0491k2)), c0491k2);
        } catch (UnsupportedEncodingException unused) {
        }
    }

    public void b(@Nullable String str, @NonNull C0491k2 c0491k2) {
        a(new C0591o2.f(S.a(str, a(c0491k2)), c0491k2).a(new c(this, str)));
    }

    public Future<Void> a(C0489k0 c0489k0, C0491k2 c0491k2, Map<String, Object> map) {
        EnumC0490k1 enumC0490k1 = EnumC0490k1.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF;
        this.b.f();
        C0591o2.f fVar = new C0591o2.f(c0489k0, c0491k2);
        if (!U2.b(map)) {
            fVar.a(new a(map, c0491k2));
        }
        return a(fVar);
    }

    @NonNull
    public dz3 b() {
        return this.h;
    }

    public Future<Void> a(@NonNull U3 u3) {
        return this.h.queuePauseUserSession(u3);
    }

    public void a(@NonNull List<String> list, @NonNull ResultReceiver resultReceiver, @Nullable Map<String, String> map) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.yandex.metrica.impl.IdentifiersData", new C0366f1(list, map, resultReceiver));
        EnumC0490k1 enumC0490k1 = EnumC0490k1.EVENT_TYPE_STARTUP;
        int i = Cm.e;
        Lm lmG = Lm.g();
        List<Integer> list2 = J0.i;
        a(new S("", "", enumC0490k1.b(), 0, lmG).c(bundle), this.d);
    }

    public void a(C0489k0 c0489k0, C0491k2 c0491k2) {
        if (J0.f(c0489k0.e)) {
            c0489k0.c(c0491k2.c.a());
        }
        a(c0489k0, c0491k2, (Map<String, Object>) null);
    }

    public void a(@NonNull Jg jg) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.yandex.metrica.impl.referrer.common.ReferrerResultReceiver", jg);
        int i = Cm.e;
        Lm lmG = Lm.g();
        List<Integer> list = J0.i;
        a(new S("", "", EnumC0490k1.EVENT_TYPE_REQUEST_REFERRER.b(), 0, lmG).c(bundle), this.d);
    }

    public void a(List<String> list) {
        this.d.a().a(list);
    }

    public void a(Map<String, String> map) {
        this.d.a().a(map);
    }

    public void a(String str) {
        this.d.a().a(str);
    }

    public void a(@NonNull C0621p7 c0621p7, @NonNull C0491k2 c0491k2) {
        this.b.f();
        C0591o2.f fVarA = this.g.a(c0621p7, c0491k2);
        fVarA.a().a(this.e);
        this.h.sendCrash(fVarA);
    }

    public void a(String str, String str2, C0491k2 c0491k2) {
        C0489k0 c0489k0 = new C0489k0();
        c0489k0.e = EnumC0490k1.EVENT_TYPE_APP_ENVIRONMENT_UPDATED.b();
        a(new C0591o2.f(c0489k0.a(str, str2), c0491k2));
    }

    public void a(@NonNull C0331dg c0331dg, @NonNull C0491k2 c0491k2) {
        C0489k0 c0489k0 = new C0489k0();
        c0489k0.e = EnumC0490k1.EVENT_TYPE_SEND_USER_PROFILE.b();
        a(new C0591o2.f(c0489k0, c0491k2).a(new b(this, c0331dg)));
    }

    public void a(@NonNull C0641q2 c0641q2, @NonNull C0491k2 c0491k2) {
        S s = new S(a(c0491k2));
        s.e = EnumC0490k1.EVENT_TYPE_SEND_REVENUE_EVENT.b();
        a(new C0591o2.f(s, c0491k2).a(new d(this, c0641q2)));
    }

    public void a(@NonNull Ib ib, @NonNull C0491k2 c0491k2) {
        for (C0799wb<Uf, In> c0799wb : ib.toProto()) {
            S s = new S(a(c0491k2));
            s.e = EnumC0490k1.EVENT_TYPE_SEND_ECOMMERCE_EVENT.b();
            a(new C0591o2.f(s, c0491k2).a(new e(this, c0799wb)));
        }
    }

    public void a(IMetricaService iMetricaService, C0489k0 c0489k0, C0491k2 c0491k2) {
        iMetricaService.reportData(c0489k0.b(c0491k2.c()));
        C0689s1 c0689s1 = this.c;
        if (c0689s1 == null || c0689s1.b.f()) {
            this.b.g();
        }
    }

    private Future<Void> a(C0591o2.f fVar) {
        fVar.a().a(this.e);
        return this.h.queueReport(fVar);
    }

    public Context a() {
        return this.a;
    }

    @NonNull
    private Lm a(@NonNull C0491k2 c0491k2) {
        return Cm.b(c0491k2.b().a());
    }
}
