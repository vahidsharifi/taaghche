package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.H;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0489k0 implements Parcelable {
    public static final Parcelable.Creator<C0489k0> CREATOR = new a();
    public String a;
    public String b;
    private String c;
    private String d;
    public int e;
    public int f;

    @Nullable
    private Pair<String, String> g;
    public int h;
    private String i;
    private long j;
    private long k;

    @NonNull
    private N0 l;

    @Nullable
    private I0 m;

    @Nullable
    private Bundle n;

    @Nullable
    private Boolean o;

    @Nullable
    private Integer p;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.k0$a */
    public class a implements Parcelable.Creator<C0489k0> {
        @Override // android.os.Parcelable.Creator
        public C0489k0 createFromParcel(Parcel parcel) {
            Bundle bundle = parcel.readBundle(ResultReceiverC0564n0.class.getClassLoader());
            I0 i0A = bundle.containsKey("CounterReport.Source") ? I0.a(bundle.getInt("CounterReport.Source")) : null;
            C0489k0 c0489k0 = new C0489k0();
            c0489k0.e = bundle.getInt("CounterReport.Type", EnumC0490k1.EVENT_TYPE_UNDEFINED.b());
            c0489k0.f = bundle.getInt("CounterReport.CustomType");
            String string = bundle.getString("CounterReport.Value");
            int i = O2.a;
            if (string == null) {
                string = "";
            }
            c0489k0.b = string;
            C0489k0 c0489k0A = C0489k0.a(c0489k0.e(bundle.getString("CounterReport.UserInfo")).c(bundle.getString("CounterReport.Environment")).b(bundle.getString("CounterReport.Event")), (bundle.containsKey("CounterReport.AppEnvironmentDiffKey") && bundle.containsKey("CounterReport.AppEnvironmentDiffValue")) ? new Pair(bundle.getString("CounterReport.AppEnvironmentDiffKey"), bundle.getString("CounterReport.AppEnvironmentDiffValue")) : null);
            c0489k0A.h = bundle.getInt("CounterReport.TRUNCATED");
            return c0489k0A.d(bundle.getString("CounterReport.ProfileID")).a(bundle.getLong("CounterReport.CreationElapsedRealtime")).b(bundle.getLong("CounterReport.CreationTimestamp")).a(N0.a(Integer.valueOf(bundle.getInt("CounterReport.UniquenessStatus")))).a(i0A).c(bundle.getBundle("CounterReport.Payload")).a(bundle.containsKey("CounterReport.AttributionIdChanged") ? Boolean.valueOf(bundle.getBoolean("CounterReport.AttributionIdChanged")) : null).a(bundle.containsKey("CounterReport.OpenId") ? Integer.valueOf(bundle.getInt("CounterReport.OpenId")) : null);
        }

        @Override // android.os.Parcelable.Creator
        public C0489k0[] newArray(int i) {
            return new C0489k0[i];
        }
    }

    public C0489k0() {
        this("", 0);
    }

    public C0489k0 a(@Nullable byte[] bArr) {
        this.b = new String(Base64.encode(bArr, 0));
        return this;
    }

    public C0489k0 b(String str) {
        this.a = str;
        return this;
    }

    public C0489k0 c(String str) {
        this.d = str;
        return this;
    }

    public int d() {
        return this.h;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public C0489k0 e(String str) {
        this.c = str;
        return this;
    }

    public C0489k0 f(String str) {
        this.b = str;
        return this;
    }

    public String g() {
        return this.a;
    }

    @Nullable
    public String h() {
        return this.d;
    }

    @NonNull
    public N0 i() {
        return this.l;
    }

    @Nullable
    public Integer j() {
        return this.p;
    }

    @Nullable
    public Bundle k() {
        return this.n;
    }

    @Nullable
    public String l() {
        return this.i;
    }

    @Nullable
    public I0 m() {
        return this.m;
    }

    public int n() {
        return this.e;
    }

    public String o() {
        return this.c;
    }

    public String p() {
        return this.b;
    }

    public byte[] q() {
        return Base64.decode(this.b, 0);
    }

    public String toString() {
        return String.format(Locale.US, "[event: %s, type: %s, value: %s]", this.a, EnumC0490k1.a(this.e).a(), U2.a(this.b, 500));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("CounterReport.Event", this.a);
        bundle.putString("CounterReport.Value", this.b);
        bundle.putInt("CounterReport.Type", this.e);
        bundle.putInt("CounterReport.CustomType", this.f);
        bundle.putInt("CounterReport.TRUNCATED", this.h);
        bundle.putString("CounterReport.ProfileID", this.i);
        bundle.putInt("CounterReport.UniquenessStatus", this.l.a);
        Bundle bundle2 = this.n;
        if (bundle2 != null) {
            bundle.putParcelable("CounterReport.Payload", bundle2);
        }
        String str = this.d;
        if (str != null) {
            bundle.putString("CounterReport.Environment", str);
        }
        String str2 = this.c;
        if (str2 != null) {
            bundle.putString("CounterReport.UserInfo", str2);
        }
        Pair<String, String> pair = this.g;
        if (pair != null) {
            bundle.putString("CounterReport.AppEnvironmentDiffKey", (String) pair.first);
            bundle.putString("CounterReport.AppEnvironmentDiffValue", (String) pair.second);
        }
        bundle.putLong("CounterReport.CreationElapsedRealtime", this.j);
        bundle.putLong("CounterReport.CreationTimestamp", this.k);
        I0 i0 = this.m;
        if (i0 != null) {
            bundle.putInt("CounterReport.Source", i0.a);
        }
        Boolean bool = this.o;
        if (bool != null) {
            bundle.putBoolean("CounterReport.AttributionIdChanged", bool.booleanValue());
        }
        Integer num = this.p;
        if (num != null) {
            bundle.putInt("CounterReport.OpenId", num.intValue());
        }
        parcel.writeBundle(bundle);
    }

    public C0489k0(String str, int i) {
        this("", str, i);
    }

    public C0489k0 a(int i) {
        this.e = i;
        return this;
    }

    public Pair<String, String> b() {
        return this.g;
    }

    public C0489k0 c(@Nullable Bundle bundle) {
        this.n = bundle;
        return this;
    }

    public C0489k0 d(@Nullable String str) {
        this.i = str;
        return this;
    }

    public long e() {
        return this.j;
    }

    public long f() {
        return this.k;
    }

    public C0489k0(String str, String str2, int i) {
        this(str, str2, i, new Qm());
    }

    private static C0489k0 d(@NonNull C0489k0 c0489k0) {
        C0489k0 c0489k02 = new C0489k0();
        c0489k02.k = c0489k0.k;
        c0489k02.j = c0489k0.j;
        c0489k02.c = c0489k0.c;
        c0489k02.g = c0489k0.g;
        c0489k02.d = c0489k0.d;
        c0489k02.n = c0489k0.n;
        c0489k02.i = c0489k0.i;
        return c0489k02;
    }

    public static C0489k0 e(C0489k0 c0489k0) {
        return a(c0489k0, EnumC0490k1.EVENT_TYPE_APP_UPDATE);
    }

    public C0489k0 a(String str, String str2) {
        if (this.g == null) {
            this.g = new Pair<>(str, str2);
        }
        return this;
    }

    public C0489k0 b(long j) {
        this.k = j;
        return this;
    }

    @Nullable
    public Boolean c() {
        return this.o;
    }

    @VisibleForTesting
    public C0489k0(String str, String str2, int i, Qm qm) {
        this.l = N0.UNKNOWN;
        this.a = str2;
        this.e = i;
        this.b = str;
        this.j = qm.c();
        this.k = qm.a();
    }

    public static C0489k0 c(C0489k0 c0489k0) {
        return a(c0489k0, EnumC0490k1.EVENT_TYPE_INIT);
    }

    @NonNull
    public Bundle b(Bundle bundle) {
        bundle.putParcelable("CounterReport.Object", this);
        return bundle;
    }

    public static C0489k0 a(C0489k0 c0489k0, Pair pair) {
        c0489k0.g = pair;
        return c0489k0;
    }

    public static C0489k0 b(C0489k0 c0489k0) {
        return a(c0489k0, EnumC0490k1.EVENT_TYPE_FIRST_ACTIVATION);
    }

    public C0489k0 a(long j) {
        this.j = j;
        return this;
    }

    @NonNull
    public C0489k0 a(@NonNull N0 n0) {
        this.l = n0;
        return this;
    }

    @NonNull
    public C0489k0 a(@Nullable I0 i0) {
        this.m = i0;
        return this;
    }

    @NonNull
    public C0489k0 a(@Nullable Boolean bool) {
        this.o = bool;
        return this;
    }

    public C0489k0 a(@Nullable Integer num) {
        this.p = num;
        return this;
    }

    @NonNull
    public static C0489k0 a(Bundle bundle) {
        if (bundle != null) {
            try {
                C0489k0 c0489k0 = (C0489k0) bundle.getParcelable("CounterReport.Object");
                if (c0489k0 != null) {
                    return c0489k0;
                }
            } catch (Throwable unused) {
                return new C0489k0();
            }
        }
        return new C0489k0();
    }

    private static C0489k0 a(C0489k0 c0489k0, EnumC0490k1 enumC0490k1) {
        C0489k0 c0489k0D = d(c0489k0);
        c0489k0D.e = enumC0490k1.b();
        return c0489k0D;
    }

    public static C0489k0 a(C0489k0 c0489k0) {
        return a(c0489k0, EnumC0490k1.EVENT_TYPE_ALIVE);
    }

    public static C0489k0 a(C0489k0 c0489k0, @NonNull K0 k0) {
        C0489k0 c0489k0A = a(c0489k0, EnumC0490k1.EVENT_TYPE_START);
        String strA = k0.a();
        Vf vf = new Vf();
        if (strA != null) {
            vf.b = strA.getBytes();
        }
        c0489k0A.a(AbstractC0339e.a(vf));
        c0489k0A.k = c0489k0.k;
        c0489k0A.j = c0489k0.j;
        return c0489k0A;
    }

    public static C0489k0 a(C0489k0 c0489k0, C0369f4 c0369f4) {
        Context contextG = c0369f4.g();
        C0441i1 c0441i1C = new C0441i1(contextG, new A0(contextG)).c();
        try {
            c0441i1C.b();
        } catch (Throwable unused) {
        }
        C0489k0 c0489k0D = d(c0489k0);
        c0489k0D.e = EnumC0490k1.EVENT_TYPE_IDENTITY.b();
        c0489k0D.b = c0441i1C.a();
        return c0489k0D;
    }

    public static C0489k0 a(C0489k0 c0489k0, @NonNull Collection<C0528le> collection, @Nullable H h, @NonNull D d, @NonNull List<String> list) {
        String string;
        String str;
        C0489k0 c0489k0D = d(c0489k0);
        try {
            JSONArray jSONArray = new JSONArray();
            for (C0528le c0528le : collection) {
                jSONArray.put(new JSONObject().put("name", c0528le.a).put("granted", c0528le.b));
            }
            JSONObject jSONObject = new JSONObject();
            if (h != null) {
                jSONObject.put("background_restricted", h.b);
                H.a aVar = h.a;
                d.getClass();
                if (aVar != null) {
                    int iOrdinal = aVar.ordinal();
                    if (iOrdinal == 0) {
                        str = "ACTIVE";
                    } else if (iOrdinal == 1) {
                        str = "WORKING_SET";
                    } else if (iOrdinal == 2) {
                        str = "FREQUENT";
                    } else if (iOrdinal == 3) {
                        str = "RARE";
                    } else if (iOrdinal == 4) {
                        str = "RESTRICTED";
                    }
                    jSONObject.put("app_standby_bucket", str);
                }
                str = null;
                jSONObject.put("app_standby_bucket", str);
            }
            string = new JSONObject().put("permissions", jSONArray).put("background_restrictions", jSONObject).put("available_providers", new JSONArray((Collection) list)).toString();
        } catch (Throwable unused) {
            string = "";
        }
        c0489k0D.e = EnumC0490k1.EVENT_TYPE_PERMISSIONS.b();
        c0489k0D.b = string;
        return c0489k0D;
    }

    public static C0489k0 a(C0489k0 c0489k0, String str) {
        C0489k0 c0489k0D = d(c0489k0);
        c0489k0D.e = EnumC0490k1.EVENT_TYPE_APP_FEATURES.b();
        c0489k0D.b = str;
        return c0489k0D;
    }

    @NonNull
    public static C0489k0 a() {
        C0489k0 c0489k0 = new C0489k0();
        c0489k0.e = EnumC0490k1.EVENT_TYPE_SEND_REVENUE_EVENT.b();
        return c0489k0;
    }

    @NonNull
    public static C0489k0 a(@NonNull String str) {
        C0489k0 c0489k0 = new C0489k0();
        c0489k0.e = EnumC0490k1.EVENT_TYPE_WEBVIEW_SYNC.b();
        c0489k0.b = str;
        c0489k0.m = I0.JS;
        return c0489k0;
    }
}
