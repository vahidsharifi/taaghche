package com.yandex.metrica.impl.ob;

import android.app.NotificationManager;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.Revenue;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import com.yandex.metrica.plugins.IPluginReporter;
import com.yandex.metrica.plugins.PluginErrorDetails;
import com.yandex.metrica.profile.UserProfile;
import com.yandex.metrica.profile.UserProfileUpdate;
import defpackage.ny3;
import defpackage.p12;
import defpackage.ui1;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class J implements S0 {
    private static final Collection<Integer> n = new HashSet(Arrays.asList(14, 15));
    private static final xo<C0331dg> o = new a();
    public final Context a;
    public final C0491k2 b;

    @NonNull
    public final Lm c;

    @NonNull
    public final Am d;

    @NonNull
    public final F7 e;

    @NonNull
    public final A7 f;

    @NonNull
    public final C0745u7 g;

    @NonNull
    private final C0695s7 h;
    public final C0566n2 i;
    private C0515l1 j;
    private final Km k;

    @NonNull
    private final K0 l;

    @NonNull
    private final C0244a7 m;

    public class a implements xo<C0331dg> {
        @Override // com.yandex.metrica.impl.ob.xo
        public vo a(@NonNull C0331dg c0331dg) {
            return U2.a((Object[]) c0331dg.b) ? vo.a(this, "attributes list is empty") : vo.a(this);
        }
    }

    public static final class b {
        private static final xo<Revenue> a = new Bo();

        public static xo<Revenue> a() {
            return a;
        }
    }

    public J(Context context, C0566n2 c0566n2, @NonNull C0491k2 c0491k2, @NonNull K0 k0, @NonNull Km km, @NonNull ny3 ny3Var, @NonNull C0885zh c0885zh, @NonNull F7 f7, @NonNull A7 a7, @NonNull C0745u7 c0745u7, @NonNull C0695s7 c0695s7, @NonNull C0244a7 c0244a7) {
        this.a = context.getApplicationContext();
        this.i = c0566n2;
        this.b = c0491k2;
        this.l = k0;
        this.e = f7;
        this.f = a7;
        this.g = c0745u7;
        this.h = c0695s7;
        this.m = c0244a7;
        Lm lmB = Cm.b(c0491k2.b().a());
        this.c = lmB;
        c0491k2.a(new On(lmB, "Crash Environment"));
        Am amA = Cm.a(c0491k2.b().a());
        this.d = amA;
        if (C0439i.a(c0491k2.b().a.getAsBoolean("CFG_IS_LOG_ENABLED"))) {
            lmB.e();
            amA.e();
        }
        this.k = km;
    }

    public void a(C0515l1 c0515l1) {
        this.j = c0515l1;
    }

    @Override // com.yandex.metrica.impl.ob.S0, com.yandex.metrica.impl.ob.W0, defpackage.xy3
    public void b(@Nullable String str, @Nullable String str2) {
        Lm lm = this.c;
        List<Integer> list = J0.i;
        this.i.a(new S(str2, str, EnumC0490k1.EVENT_TYPE_STATBOX.b(), 0, lm), this.b);
        if (this.c.c()) {
            StringBuilder sbB = ui1.b("Statbox event received ", " with name: ");
            sbB.append(f(str));
            sbB.append(" with value: ");
            String strF = f(str2);
            if (strF.length() > 100) {
                sbB.append(strF.substring(0, 100));
                sbB.append("...");
            } else {
                sbB.append(strF);
            }
            this.c.b(sbB.toString());
        }
    }

    public void c(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            this.b.c.a(str, str2);
        } else if (this.c.c()) {
            this.c.c("Invalid Error Environment (key,value) pair: (%s,%s).", str, str2);
        }
    }

    @Override // com.yandex.metrica.impl.ob.S0, com.yandex.metrica.impl.ob.W0, defpackage.xy3
    public void d(@NonNull String str, @Nullable String str2) {
        List<Integer> list = J0.i;
        this.i.a(new C0489k0(str2, str, EnumC0490k1.EVENT_TYPE_DIAGNOSTIC.b(), new Qm()), this.b);
    }

    public void e(String str) {
        this.i.e();
        this.j.b();
        C0566n2 c0566n2 = this.i;
        Lm lm = this.c;
        List<Integer> list = J0.i;
        c0566n2.a(new S("", str, EnumC0490k1.EVENT_TYPE_START.b(), lm), this.b);
        this.b.h();
    }

    public void f() {
        this.i.b(this.b);
    }

    @Override // com.yandex.metrica.IReporter
    @NonNull
    public IPluginReporter getPluginExtension() {
        return this;
    }

    @Override // com.yandex.metrica.IReporter
    public void pauseSession() {
        if (this.c.c()) {
            this.c.b("Pause session");
        }
        d(null);
    }

    @Override // com.yandex.metrica.IReporter
    public void reportECommerce(@NonNull ECommerceEvent eCommerceEvent) {
        if (this.c.c()) {
            Lm lm = this.c;
            StringBuilder sbA = p12.a("E-commerce event received: ");
            sbA.append(eCommerceEvent.getPublicDescription());
            lm.b(sbA.toString());
        }
        this.i.a(eCommerceEvent, this.b);
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable Throwable th) {
        C0471j7 c0471j7 = new C0471j7(str, a(th));
        C0566n2 c0566n2 = this.i;
        byte[] bArrA = AbstractC0339e.a(this.f.b(c0471j7));
        Lm lm = this.c;
        List<Integer> list = J0.i;
        c0566n2.a(new S(bArrA, str, EnumC0490k1.EVENT_TYPE_EXCEPTION_USER_PROTOBUF.b(), lm), this.b);
        if (this.c.c()) {
            this.c.a("Error received: %s", f(str));
        }
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str) {
        if (this.c.c() && this.c.c()) {
            this.c.b("Event received: " + f(str));
        }
        Lm lm = this.c;
        List<Integer> list = J0.i;
        this.i.a(new S("", str, EnumC0490k1.EVENT_TYPE_REGULAR.b(), 0, lm), this.b);
    }

    @Override // com.yandex.metrica.IReporter
    public void reportRevenue(@NonNull Revenue revenue) {
        vo voVarA = b.a().a(revenue);
        if (!voVarA.b()) {
            if (this.c.c()) {
                Lm lm = this.c;
                StringBuilder sbA = p12.a("Passed revenue is not valid. Reason: ");
                sbA.append(voVarA.a());
                lm.c(sbA.toString());
                return;
            }
            return;
        }
        this.i.a(new C0641q2(revenue, this.c), this.b);
        if (this.c.c()) {
            StringBuilder sbB = ui1.b("Revenue received ", "for productID: ");
            sbB.append(f(revenue.productID));
            sbB.append(" of quantity: ");
            Integer num = revenue.quantity;
            if (num != null) {
                sbB.append(num);
            } else {
                sbB.append("<null>");
            }
            sbB.append(" with price");
            if (revenue.priceMicros != null) {
                sbB.append(" (in micros): ");
                sbB.append(revenue.priceMicros);
            } else {
                sbB.append(": ");
                sbB.append(revenue.price);
            }
            sbB.append(" ");
            sbB.append(revenue.currency);
            this.c.b(sbB.toString());
        }
    }

    @Override // com.yandex.metrica.IReporter
    public void reportUnhandledException(@NonNull Throwable th) {
        C0621p7 c0621p7A = C0646q7.a(th, new C0347e7(null, null, ((Gm) this.k).b()), null, this.l.a(), this.l.b());
        this.i.b(c0621p7A, this.b);
        b(c0621p7A);
    }

    @Override // com.yandex.metrica.IReporter
    public void reportUserProfile(@NonNull UserProfile userProfile) {
        Jf jf = new Jf();
        Iterator<UserProfileUpdate<? extends Kf>> it = userProfile.getUserProfileUpdates().iterator();
        while (it.hasNext()) {
            Bf bf = (Bf) it.next().getUserProfileUpdatePatcher();
            bf.a(this.c);
            bf.a(jf);
        }
        C0331dg c0331dgC = jf.c();
        vo voVarA = o.a(c0331dgC);
        if (voVarA.b()) {
            this.i.a(c0331dgC, this.b);
            if (this.c.c()) {
                this.c.b("User profile received");
                return;
            }
            return;
        }
        if (this.c.c()) {
            Lm lm = this.c;
            StringBuilder sbA = p12.a("UserInfo wasn't sent because ");
            sbA.append(voVarA.a());
            lm.c(sbA.toString());
        }
    }

    @Override // com.yandex.metrica.IReporter
    public void resumeSession() {
        e(null);
        if (this.c.c()) {
            this.c.b("Resume session");
        }
    }

    @Override // com.yandex.metrica.IReporter
    public void sendEventsBuffer() {
        C0566n2 c0566n2 = this.i;
        EnumC0490k1 enumC0490k1 = EnumC0490k1.EVENT_TYPE_PURGE_BUFFER;
        Lm lm = this.c;
        List<Integer> list = J0.i;
        c0566n2.a(new S("", "", enumC0490k1.b(), 0, lm), this.b);
    }

    @Override // com.yandex.metrica.IReporter
    public void setStatisticsSending(boolean z) {
        this.b.b().i(z);
    }

    @Override // com.yandex.metrica.IReporter
    public void setUserProfileID(@Nullable String str) {
        this.i.b(str, this.b);
        if (this.c.c()) {
            this.c.b("Set user profile ID: " + f(str));
        }
    }

    public void a(Map<String, String> map) {
        if (U2.b(map)) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            c(entry.getKey(), entry.getValue());
        }
    }

    @NonNull
    public String f(@Nullable String str) {
        return str == null ? "<null>" : str.isEmpty() ? "<empty>" : str;
    }

    @Override // com.yandex.metrica.impl.ob.S0
    public void a(int i, String str, String str2, Map<String, String> map) {
        if (!n.contains(Integer.valueOf(i)) && i >= 1 && i <= 99) {
            return;
        }
        HashMap map2 = map == null ? null : new HashMap(map);
        Lm lm = this.c;
        List<Integer> list = J0.i;
        this.i.a(new S(str2, str, EnumC0490k1.EVENT_TYPE_CUSTOM_EVENT.b(), i, lm).c(Bm.g(map2)), this.b);
    }

    public void d(String str) {
        if (this.b.f()) {
            return;
        }
        this.i.d();
        this.j.a();
        this.b.g();
        C0566n2 c0566n2 = this.i;
        Lm lm = this.c;
        List<Integer> list = J0.i;
        c0566n2.a(new S("", str, EnumC0490k1.EVENT_TYPE_UPDATE_FOREGROUND_TIME.b(), 0, lm), this.b);
    }

    @Override // com.yandex.metrica.impl.ob.S0
    public void c(@Nullable String str) {
        this.i.a(str, this.b);
        if (this.c.c()) {
            this.c.b("Error received: native");
        }
    }

    private void e(String str, String str2) {
        if (this.c.c()) {
            this.c.b("Event received: " + f(str) + ". With value: " + f(str2));
        }
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable String str2) {
        reportError(str, str2, (Throwable) null);
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportUnhandledException(@NonNull PluginErrorDetails pluginErrorDetails) {
        String strB;
        C0621p7 c0621p7A = this.m.a(pluginErrorDetails);
        C0566n2 c0566n2 = this.i;
        C0571n7 c0571n7 = c0621p7A.a;
        String str = "";
        if (c0571n7 != null && (strB = c0571n7.b()) != null) {
            str = strB;
        }
        byte[] bArrA = AbstractC0339e.a(this.e.b(c0621p7A));
        Lm lm = this.c;
        List<Integer> list = J0.i;
        c0566n2.a(new S(bArrA, str, EnumC0490k1.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF.b(), lm), this.b);
        if (this.c.c()) {
            this.c.a("Crash from plugin received: %s", f(pluginErrorDetails.getMessage()));
        }
    }

    @NonNull
    private C0621p7 a(@Nullable Throwable th) {
        Throwable th2;
        StackTraceElement[] stackTrace;
        if (th == null) {
            stackTrace = null;
            th2 = null;
        } else if (th instanceof S6) {
            stackTrace = th.getStackTrace();
            th2 = null;
        } else {
            th2 = th;
            stackTrace = null;
        }
        return C0646q7.a(th2, new C0347e7(null, null, ((Gm) this.k).b()), stackTrace != null ? Arrays.asList(stackTrace) : null, this.l.a(), this.l.b());
    }

    @Override // com.yandex.metrica.IReporter
    public void reportError(@NonNull String str, @Nullable String str2, @Nullable Throwable th) {
        this.i.a(J0.a(str2, AbstractC0339e.a(this.g.b(new C0422h7(new C0471j7(str2, a(th)), str))), this.c), this.b);
        if (this.c.c()) {
            this.c.a("Error received: id: %s, message: %s", f(str), f(str2));
        }
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str, String str2) {
        if (this.c.c()) {
            e(str, str2);
        }
        Lm lm = this.c;
        List<Integer> list = J0.i;
        this.i.a(new S(str2, str, EnumC0490k1.EVENT_TYPE_REGULAR.b(), 0, lm), this.b);
    }

    public boolean e() {
        boolean z = !this.b.f();
        if (z) {
            Lm lm = this.c;
            List<Integer> list = J0.i;
            this.i.a(new S("", "", EnumC0490k1.EVENT_TYPE_UPDATE_FOREGROUND_TIME.b(), 0, lm), this.b);
        }
        return z;
    }

    @Override // com.yandex.metrica.IReporter
    public void reportEvent(@NonNull String str, @Nullable Map<String, Object> map) {
        HashMap map2 = U2.b(map) ? null : new HashMap(map);
        C0566n2 c0566n2 = this.i;
        Lm lm = this.c;
        List<Integer> list = J0.i;
        c0566n2.a(new S("", str, EnumC0490k1.EVENT_TYPE_REGULAR.b(), 0, lm), this.b, map2);
        if (this.c.c()) {
            e(str, map2 != null ? map2.toString() : null);
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0264b1
    public void a(@NonNull C0621p7 c0621p7) {
        this.i.a(c0621p7, this.b);
        b(c0621p7);
    }

    public void b(@NonNull C0621p7 c0621p7) {
        if (this.c.c()) {
            this.c.b("Unhandled exception received: " + c0621p7.toString());
        }
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportError(@NonNull PluginErrorDetails pluginErrorDetails, @Nullable String str) {
        C0244a7 c0244a7 = this.m;
        c0244a7.getClass();
        this.i.a(J0.a(str, AbstractC0339e.a(this.f.b(new C0471j7(str, pluginErrorDetails != null ? c0244a7.a(pluginErrorDetails) : null))), this.c), this.b);
        if (this.c.c()) {
            this.c.a("Error from plugin received: %s", f(str));
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0264b1
    public void a(@NonNull C0347e7 c0347e7) {
        C0372f7 c0372f7 = new C0372f7(c0347e7, this.l.a(), this.l.b());
        C0566n2 c0566n2 = this.i;
        byte[] bArrA = AbstractC0339e.a(this.h.b(c0372f7));
        Lm lm = this.c;
        List<Integer> list = J0.i;
        c0566n2.a(new S(bArrA, "", EnumC0490k1.EVENT_TYPE_ANR.b(), lm), this.b);
    }

    @Override // com.yandex.metrica.impl.ob.W0
    public void b() throws JSONException {
        Integer numValueOf;
        C0566n2 c0566n2 = this.i;
        Context context = this.a;
        C0489k0 c0489k0 = new C0489k0();
        c0489k0.a = "";
        P0 p0I = P0.i();
        defpackage.kb.e(p0I, "GlobalServiceLocator.getInstance()");
        M mD = p0I.d();
        defpackage.kb.e(mD, "GlobalServiceLocator.get…nce().batteryInfoProvider");
        Integer numA = mD.a();
        long jElapsedRealtime = SystemClock.elapsedRealtime() / 1000;
        if (U2.a(23)) {
            try {
                Object systemService = context.getSystemService("notification");
                if (systemService != null) {
                    numValueOf = Integer.valueOf(((NotificationManager) systemService).getCurrentInterruptionFilter());
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.app.NotificationManager");
                }
            } catch (Throwable unused) {
                numValueOf = null;
            }
        } else {
            numValueOf = null;
        }
        JSONObject jSONObjectPut = new JSONObject().put("dfid", new JSONObject().putOpt("battery", numA).put("boot_time_seconds", jElapsedRealtime).putOpt("notification_filter", numValueOf));
        defpackage.kb.e(jSONObjectPut, "JSONObject()\n           …tionFilter)\n            )");
        c0489k0.e = EnumC0490k1.EVENT_TYPE_IDENTITY_LIGHT.b();
        c0489k0.b = jSONObjectPut.toString();
        c0566n2.a(c0489k0, this.b);
    }

    @Override // com.yandex.metrica.plugins.IPluginReporter
    public void reportError(@NonNull String str, @Nullable String str2, @Nullable PluginErrorDetails pluginErrorDetails) {
        C0244a7 c0244a7 = this.m;
        c0244a7.getClass();
        this.i.a(J0.a(str2, AbstractC0339e.a(this.g.b(new C0422h7(new C0471j7(str2, pluginErrorDetails != null ? c0244a7.a(pluginErrorDetails) : null), str))), this.c), this.b);
        if (this.c.c()) {
            this.c.a("Error with identifier: %s from plugin received: %s", str, f(str2));
        }
    }

    @Override // com.yandex.metrica.impl.ob.W0
    public void a(@NonNull String str, @NonNull JSONObject jSONObject) {
        C0566n2 c0566n2 = this.i;
        C0489k0 c0489k0 = new C0489k0();
        c0489k0.a = str;
        c0489k0.e = EnumC0490k1.EVENT_TYPE_APPMETRICA_DIAGNOSTICS.b();
        c0489k0.b = jSONObject.toString();
        c0566n2.a(c0489k0, this.b);
    }

    @Override // com.yandex.metrica.impl.ob.S0
    public void a(@NonNull String str, @Nullable String str2) {
        e(str, str2);
        Lm lm = this.c;
        List<Integer> list = J0.i;
        this.i.a(new S(str2, str, EnumC0490k1.EVENT_TYPE_REGULAR.b(), 0, lm).a(I0.JS), this.b);
    }

    @Override // com.yandex.metrica.impl.ob.S0
    public void b(@NonNull String str) {
        this.i.a(C0489k0.a(str), this.b);
    }
}
