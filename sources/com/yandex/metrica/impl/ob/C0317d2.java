package com.yandex.metrica.impl.ob;

import android.content.ContentValues;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.M;
import com.yandex.metrica.impl.ob.Yf;
import com.yandex.metrica.impl.ob.Zc;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0317d2 {
    private static Map<EnumC0874z6, Integer> a;
    private static SparseArray<EnumC0874z6> b;
    private static final Map<EnumC0490k1, Integer> c;
    private static final Map<EnumC0490k1, C0278bf> d;
    public static final /* synthetic */ int e = 0;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d2$a */
    public class a implements InterfaceC0629pf {
        @Override // com.yandex.metrica.impl.ob.InterfaceC0629pf
        @NonNull
        public byte[] a(@NonNull C0252af c0252af, @NonNull C0556mh c0556mh) {
            if (!TextUtils.isEmpty(c0252af.b)) {
                try {
                    Ig igA = Ig.a(Base64.decode(c0252af.b, 0));
                    C0253ag c0253ag = new C0253ag();
                    String str = igA.a;
                    c0253ag.b = str == null ? new byte[0] : str.getBytes();
                    c0253ag.d = igA.b;
                    c0253ag.c = igA.c;
                    int iOrdinal = igA.d.ordinal();
                    int i = 2;
                    if (iOrdinal == 1) {
                        i = 1;
                    } else if (iOrdinal != 2) {
                        i = 0;
                    }
                    c0253ag.e = i;
                    return AbstractC0339e.a(c0253ag);
                } catch (Throwable unused) {
                }
            }
            return new byte[0];
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d2$b */
    public class b implements InterfaceC0304cf {
        @Override // com.yandex.metrica.impl.ob.InterfaceC0304cf
        @Nullable
        public Integer a(@NonNull C0252af c0252af) {
            return c0252af.k;
        }
    }

    static {
        HashMap map = new HashMap();
        EnumC0874z6 enumC0874z6 = EnumC0874z6.FOREGROUND;
        map.put(enumC0874z6, 0);
        EnumC0874z6 enumC0874z62 = EnumC0874z6.BACKGROUND;
        map.put(enumC0874z62, 1);
        a = Collections.unmodifiableMap(map);
        SparseArray<EnumC0874z6> sparseArray = new SparseArray<>();
        sparseArray.put(0, enumC0874z6);
        sparseArray.put(1, enumC0874z62);
        b = sparseArray;
        HashMap map2 = new HashMap();
        EnumC0490k1 enumC0490k1 = EnumC0490k1.EVENT_TYPE_INIT;
        map2.put(enumC0490k1, 1);
        EnumC0490k1 enumC0490k12 = EnumC0490k1.EVENT_TYPE_REGULAR;
        map2.put(enumC0490k12, 4);
        EnumC0490k1 enumC0490k13 = EnumC0490k1.EVENT_TYPE_SEND_REFERRER;
        map2.put(enumC0490k13, 5);
        EnumC0490k1 enumC0490k14 = EnumC0490k1.EVENT_TYPE_ALIVE;
        map2.put(enumC0490k14, 7);
        EnumC0490k1 enumC0490k15 = EnumC0490k1.EVENT_TYPE_EXCEPTION_UNHANDLED;
        map2.put(enumC0490k15, 3);
        EnumC0490k1 enumC0490k16 = EnumC0490k1.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF;
        map2.put(enumC0490k16, 26);
        EnumC0490k1 enumC0490k17 = EnumC0490k1.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_INTENT;
        map2.put(enumC0490k17, 26);
        EnumC0490k1 enumC0490k18 = EnumC0490k1.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE;
        map2.put(enumC0490k18, 26);
        EnumC0490k1 enumC0490k19 = EnumC0490k1.EVENT_TYPE_ANR;
        map2.put(enumC0490k19, 25);
        EnumC0490k1 enumC0490k110 = EnumC0490k1.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH;
        map2.put(enumC0490k110, 3);
        EnumC0490k1 enumC0490k111 = EnumC0490k1.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF;
        map2.put(enumC0490k111, 26);
        EnumC0490k1 enumC0490k112 = EnumC0490k1.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH;
        map2.put(enumC0490k112, 3);
        EnumC0490k1 enumC0490k113 = EnumC0490k1.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF;
        map2.put(enumC0490k113, 26);
        EnumC0490k1 enumC0490k114 = EnumC0490k1.EVENT_TYPE_CURRENT_SESSION_CRASHPAD_CRASH_PROTOBUF;
        map2.put(enumC0490k114, 26);
        EnumC0490k1 enumC0490k115 = EnumC0490k1.EVENT_TYPE_API_NATIVE_CRASH_PROTOBUF;
        map2.put(enumC0490k115, 26);
        EnumC0490k1 enumC0490k116 = EnumC0490k1.EVENT_TYPE_EXCEPTION_USER;
        map2.put(enumC0490k116, 6);
        EnumC0490k1 enumC0490k117 = EnumC0490k1.EVENT_TYPE_EXCEPTION_USER_PROTOBUF;
        map2.put(enumC0490k117, 27);
        EnumC0490k1 enumC0490k118 = EnumC0490k1.EVENT_TYPE_EXCEPTION_USER_CUSTOM_PROTOBUF;
        map2.put(enumC0490k118, 27);
        EnumC0490k1 enumC0490k119 = EnumC0490k1.EVENT_TYPE_IDENTITY;
        map2.put(enumC0490k119, 8);
        map2.put(EnumC0490k1.EVENT_TYPE_IDENTITY_LIGHT, 28);
        EnumC0490k1 enumC0490k120 = EnumC0490k1.EVENT_TYPE_STATBOX;
        map2.put(enumC0490k120, 11);
        EnumC0490k1 enumC0490k121 = EnumC0490k1.EVENT_TYPE_SET_USER_INFO;
        map2.put(enumC0490k121, 12);
        EnumC0490k1 enumC0490k122 = EnumC0490k1.EVENT_TYPE_REPORT_USER_INFO;
        map2.put(enumC0490k122, 12);
        EnumC0490k1 enumC0490k123 = EnumC0490k1.EVENT_TYPE_FIRST_ACTIVATION;
        map2.put(enumC0490k123, 13);
        EnumC0490k1 enumC0490k124 = EnumC0490k1.EVENT_TYPE_START;
        map2.put(enumC0490k124, 2);
        EnumC0490k1 enumC0490k125 = EnumC0490k1.EVENT_TYPE_APP_OPEN;
        map2.put(enumC0490k125, 16);
        EnumC0490k1 enumC0490k126 = EnumC0490k1.EVENT_TYPE_APP_UPDATE;
        map2.put(enumC0490k126, 17);
        EnumC0490k1 enumC0490k127 = EnumC0490k1.EVENT_TYPE_PERMISSIONS;
        map2.put(enumC0490k127, 18);
        EnumC0490k1 enumC0490k128 = EnumC0490k1.EVENT_TYPE_APP_FEATURES;
        map2.put(enumC0490k128, 19);
        EnumC0490k1 enumC0490k129 = EnumC0490k1.EVENT_TYPE_SEND_USER_PROFILE;
        map2.put(enumC0490k129, 20);
        EnumC0490k1 enumC0490k130 = EnumC0490k1.EVENT_TYPE_SEND_REVENUE_EVENT;
        map2.put(enumC0490k130, 21);
        EnumC0490k1 enumC0490k131 = EnumC0490k1.EVENT_TYPE_SEND_AD_REVENUE_EVENT;
        map2.put(enumC0490k131, 40);
        EnumC0490k1 enumC0490k132 = EnumC0490k1.EVENT_TYPE_SEND_ECOMMERCE_EVENT;
        map2.put(enumC0490k132, 35);
        map2.put(EnumC0490k1.EVENT_TYPE_CLEANUP, 29);
        EnumC0490k1 enumC0490k133 = EnumC0490k1.EVENT_TYPE_VIEW_TREE;
        map2.put(enumC0490k133, 30);
        EnumC0490k1 enumC0490k134 = EnumC0490k1.EVENT_TYPE_RAW_VIEW_TREE;
        map2.put(enumC0490k134, 34);
        EnumC0490k1 enumC0490k135 = EnumC0490k1.EVENT_TYPE_STATBOX_EXP;
        map2.put(enumC0490k135, 36);
        EnumC0490k1 enumC0490k136 = EnumC0490k1.EVENT_TYPE_WEBVIEW_SYNC;
        map2.put(enumC0490k136, 38);
        c = Collections.unmodifiableMap(map2);
        HashMap map3 = new HashMap();
        We we = new We();
        Ze ze = new Ze();
        Xe xe = new Xe();
        Te te = new Te();
        C0604of c0604of = new C0604of();
        C0504kf c0504kf = new C0504kf();
        C0278bf c0278bfA = C0278bf.a().a((InterfaceC0629pf) c0504kf).a((Ye) c0504kf).a();
        C0278bf c0278bfA2 = C0278bf.a().a(ze).a();
        C0278bf c0278bfA3 = C0278bf.a().a(te).a();
        C0278bf c0278bfA4 = C0278bf.a().a(c0604of).a();
        C0278bf c0278bfA5 = C0278bf.a().a(we).a();
        C0278bf c0278bfA6 = C0278bf.a().a(new C0654qf()).a();
        map3.put(enumC0490k12, c0278bfA2);
        map3.put(enumC0490k13, C0278bf.a().a(new a()).a());
        map3.put(enumC0490k14, C0278bf.a().a(we).a(xe).a(new Ue()).a(new Ve()).a());
        map3.put(enumC0490k110, c0278bfA);
        map3.put(enumC0490k112, c0278bfA);
        map3.put(enumC0490k111, c0278bfA);
        map3.put(enumC0490k113, c0278bfA);
        map3.put(enumC0490k114, c0278bfA);
        map3.put(enumC0490k115, c0278bfA);
        map3.put(enumC0490k116, c0278bfA2);
        map3.put(enumC0490k117, c0278bfA3);
        map3.put(enumC0490k118, c0278bfA3);
        map3.put(enumC0490k119, C0278bf.a().a(ze).a(new C0380ff()).a());
        map3.put(enumC0490k120, c0278bfA2);
        map3.put(enumC0490k121, c0278bfA2);
        map3.put(enumC0490k122, c0278bfA2);
        map3.put(enumC0490k15, c0278bfA2);
        map3.put(enumC0490k16, c0278bfA3);
        map3.put(enumC0490k17, c0278bfA3);
        map3.put(enumC0490k18, c0278bfA3);
        map3.put(enumC0490k19, c0278bfA3);
        map3.put(enumC0490k124, C0278bf.a().a(new We()).a(te).a());
        map3.put(EnumC0490k1.EVENT_TYPE_CUSTOM_EVENT, C0278bf.a().a(new b()).a());
        map3.put(enumC0490k125, c0278bfA2);
        map3.put(enumC0490k127, c0278bfA5);
        map3.put(enumC0490k128, c0278bfA5);
        map3.put(enumC0490k129, c0278bfA3);
        map3.put(enumC0490k130, c0278bfA3);
        map3.put(enumC0490k131, c0278bfA3);
        map3.put(enumC0490k132, c0278bfA4);
        map3.put(enumC0490k133, c0278bfA2);
        map3.put(enumC0490k134, c0278bfA2);
        map3.put(enumC0490k1, c0278bfA6);
        map3.put(enumC0490k126, c0278bfA6);
        map3.put(enumC0490k123, c0278bfA2);
        map3.put(enumC0490k135, c0278bfA2);
        map3.put(enumC0490k136, c0278bfA2);
        d = Collections.unmodifiableMap(map3);
    }

    @NonNull
    public static Yf.f a(ContentValues contentValues) {
        Long asLong = contentValues.getAsLong("start_time");
        Long asLong2 = contentValues.getAsLong("server_time_offset");
        Boolean asBoolean = contentValues.getAsBoolean("obtained_before_first_sync");
        Yf.f fVar = new Yf.f();
        if (asLong != null) {
            fVar.b = asLong.longValue();
            fVar.c = C0439i.a(asLong.longValue());
        }
        if (asLong2 != null) {
            fVar.d = asLong2.longValue();
        }
        if (asBoolean != null) {
            fVar.e = asBoolean.booleanValue();
        }
        return fVar;
    }

    @Nullable
    public static Wf[] b(@NonNull JSONArray jSONArray) {
        try {
            Wf[] wfArr = new Wf[jSONArray.length()];
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        wfArr[i] = b(jSONObjectOptJSONObject);
                    }
                } catch (Throwable unused) {
                    return wfArr;
                }
            }
            return wfArr;
        } catch (Throwable unused2) {
            return null;
        }
    }

    @NonNull
    public static Wf b(JSONObject jSONObject) {
        Wf wf = new Wf();
        int iOptInt = jSONObject.optInt("signal_strength", wf.c);
        if (iOptInt != -1) {
            wf.c = iOptInt;
        }
        wf.b = jSONObject.optInt("cell_id", wf.b);
        wf.d = jSONObject.optInt("lac", wf.d);
        wf.e = jSONObject.optInt("country_code", wf.e);
        wf.f = jSONObject.optInt("operator_id", wf.f);
        wf.g = jSONObject.optString("operator_name", wf.g);
        wf.h = jSONObject.optBoolean("is_connected", wf.h);
        wf.i = jSONObject.optInt("cell_type", 0);
        wf.j = jSONObject.optInt("pci", wf.j);
        wf.k = jSONObject.optLong("last_visible_time_offset", wf.k);
        wf.l = jSONObject.optInt("lte_rsrq", wf.l);
        wf.m = jSONObject.optInt("lte_rssnr", wf.m);
        wf.o = jSONObject.optInt("arfcn", wf.o);
        wf.n = jSONObject.optInt("lte_rssi", wf.n);
        wf.p = jSONObject.optInt("lte_bandwidth", wf.p);
        wf.q = jSONObject.optInt("lte_cqi", wf.q);
        return wf;
    }

    @NonNull
    public static EnumC0874z6 a(int i) {
        EnumC0874z6 enumC0874z6 = b.get(i);
        return enumC0874z6 == null ? EnumC0874z6.FOREGROUND : enumC0874z6;
    }

    public static Zf[] a(JSONArray jSONArray) {
        try {
            Zf[] zfArr = new Zf[jSONArray.length()];
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    zfArr[i] = a(jSONArray.getJSONObject(i));
                } catch (Throwable unused) {
                    return zfArr;
                }
            }
            return zfArr;
        } catch (Throwable unused2) {
            return null;
        }
    }

    @NonNull
    private static Zf a(JSONObject jSONObject) {
        try {
            Zf zf = new Zf();
            zf.b = jSONObject.getString("mac");
            zf.c = jSONObject.getInt("signal_strength");
            zf.d = jSONObject.getString("ssid");
            zf.e = jSONObject.optBoolean("is_connected");
            zf.f = jSONObject.optLong("last_visible_offset_seconds", 0L);
            return zf;
        } catch (Throwable unused) {
            Zf zf2 = new Zf();
            zf2.b = jSONObject.optString("mac");
            return zf2;
        }
    }

    public static int a(@NonNull EnumC0874z6 enumC0874z6) {
        Integer num = a.get(enumC0874z6);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Nullable
    public static Integer b(@Nullable EnumC0490k1 enumC0490k1) {
        if (enumC0490k1 == null) {
            return null;
        }
        return c.get(enumC0490k1);
    }

    @NonNull
    public static C0278bf a(@Nullable EnumC0490k1 enumC0490k1) {
        C0278bf c0278bf = enumC0490k1 != null ? d.get(enumC0490k1) : null;
        return c0278bf == null ? C0278bf.b() : c0278bf;
    }

    public static int a(@NonNull M.b.a aVar) {
        int iOrdinal = aVar.ordinal();
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                i = 3;
                if (iOrdinal != 3) {
                    i = 4;
                    if (iOrdinal != 4) {
                        return 0;
                    }
                }
            }
        }
        return i;
    }

    public static int a(@NonNull Zc.a aVar) {
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 1) {
            return 0;
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? 3 : 2;
        }
        return 1;
    }
}
