package com.yandex.metrica.impl.ob;

import android.content.ContentValues;
import android.content.Context;
import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.yandex.metrica.impl.ob.A;
import com.yandex.metrica.impl.ob.Yi;
import com.yandex.metrica.impl.ob.Zc;
import com.yandex.metrica.impl.ob.mo;
import java.util.Collection;
import java.util.EnumMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0639q0 {

    @NonNull
    private final Context a;

    @NonNull
    private final M b;

    @NonNull
    private final E c;

    @NonNull
    private final C0403gd d;

    @NonNull
    private final C0292c3 e;
    private ContentValues f;
    private C0556mh g;

    public C0639q0(Context context) {
        this(context, P0.i().d(), P0.i().c(), C0403gd.a(context), C0266b3.a(context));
    }

    public C0639q0 a(ContentValues contentValues) {
        this.f = contentValues;
        return this;
    }

    public C0639q0 a(@NonNull C0556mh c0556mh) {
        this.g = c0556mh;
        return this;
    }

    public void a() {
        JSONObject jSONObject = new JSONObject();
        try {
            a(jSONObject);
        } catch (Throwable unused) {
            jSONObject = new JSONObject();
        }
        this.f.put("report_request_parameters", jSONObject.toString());
    }

    @VisibleForTesting
    public C0639q0(@NonNull Context context, @NonNull M m, @NonNull E e, @NonNull C0403gd c0403gd, @NonNull C0266b3 c0266b3) {
        this.a = context;
        this.b = m;
        this.c = e;
        this.d = c0403gd;
        this.e = c0266b3.a();
    }

    private void a(@NonNull JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectPutOpt = jSONObject.putOpt("dId", this.g.g()).putOpt("uId", this.g.x()).putOpt("appVer", this.g.f()).putOpt("appBuild", this.g.b());
        this.g.getClass();
        JSONObject jSONObjectPutOpt2 = jSONObjectPutOpt.putOpt("analyticsSdkVersionName", "5.0.1");
        this.g.getClass();
        JSONObject jSONObjectPutOpt3 = jSONObjectPutOpt2.putOpt("kitBuildNumber", "45001730").putOpt("kitBuildType", this.g.k()).putOpt("osVer", this.g.p()).putOpt("osApiLev", Integer.valueOf(this.g.o())).putOpt("lang", this.g.l()).putOpt("root", this.g.i()).putOpt("app_debuggable", this.g.A()).putOpt("app_framework", this.g.c()).putOpt("attribution_id", Integer.valueOf(this.g.D()));
        this.g.getClass();
        jSONObjectPutOpt3.putOpt("commit_hash", "fb7e0efe03cf04247ae82fcaf243871b99308f0f");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(@NonNull C0562mn c0562mn, @NonNull A.a aVar, @NonNull io<Yi.b, Object> ioVar) {
        Location locationI;
        C0343e3 c0343e3B;
        C0489k0 c0489k0 = c0562mn.a;
        this.f.put("name", c0489k0.a);
        this.f.put("value", c0489k0.b);
        this.f.put("type", Integer.valueOf(c0489k0.e));
        this.f.put("custom_type", Integer.valueOf(c0489k0.f));
        this.f.put("error_environment", c0489k0.h());
        this.f.put("user_info", c0489k0.o());
        this.f.put("truncated", Integer.valueOf(c0489k0.h));
        this.f.put("connection_type", Integer.valueOf(C0265b2.b(this.a)));
        this.f.put("profile_id", c0489k0.l());
        this.f.put("encrypting_mode", Integer.valueOf(c0562mn.b.a()));
        this.f.put("first_occurrence_status", Integer.valueOf(c0489k0.i().a));
        I0 i0M = c0489k0.m();
        if (i0M != null) {
            this.f.put("source", Integer.valueOf(i0M.a));
        }
        Boolean boolC = c0489k0.c();
        if (boolC != null) {
            this.f.put("attribution_id_changed", boolC);
        }
        this.f.put("open_id", c0489k0.j());
        this.f.put("app_environment", aVar.a);
        this.f.put("app_environment_revision", Long.valueOf(aVar.b));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("enabled", this.g.R());
            if (this.g.R()) {
                locationI = this.g.I();
                if (locationI == null) {
                    locationI = this.d.a();
                    c0343e3B = null;
                } else {
                    c0343e3B = C0343e3.a(locationI);
                }
            } else {
                locationI = null;
                c0343e3B = null;
            }
            if (c0343e3B == null && locationI != null) {
                c0343e3B = C0343e3.b(locationI);
            }
            if (c0343e3B != null) {
                a(jSONObject, c0343e3B);
            }
            this.f.put("location_info", jSONObject.toString());
        } catch (Throwable unused) {
        }
        EnumMap enumMap = new EnumMap(Yi.b.class);
        Bk bkW = P0.i().w();
        LinkedList linkedList = new LinkedList();
        bkW.a(new C0614p0(this, linkedList));
        Yi.b bVar = Yi.b.WIFI;
        enumMap.put(bVar, this.e.a());
        Yi.b bVar2 = Yi.b.CELL;
        enumMap.put(bVar2, linkedList.isEmpty() ? null : (Collection) linkedList.getFirst());
        mo<Map<Yi.b, Object>> moVar = ioVar.get(enumMap);
        this.f.put("has_omitted_data", Integer.valueOf(moVar.a == mo.a.NOT_CHANGED ? 1 : 0));
        mo.a aVar2 = moVar.a;
        D d = moVar.b;
        Collection collection = d == 0 ? null : (Collection) ((Map) d).get(bVar2);
        bkW.a(new C0589o0(this));
        mo.a aVar3 = mo.a.NEW;
        if ((aVar2 == aVar3 || aVar2 == mo.a.REFRESH) && collection != null) {
            this.f.put("cell_info", Bm.a((Collection<Yj>) collection).toString());
        }
        mo.a aVar4 = moVar.a;
        D d2 = moVar.b;
        Collection collection2 = d2 != 0 ? (Collection) ((Map) d2).get(bVar) : null;
        if ((aVar4 == mo.a.REFRESH || aVar4 == aVar3) && collection2 != null) {
            this.f.put("wifi_network_info", Z2.a(collection2).toString());
        }
        this.f.put("battery_charge_type", Integer.valueOf(this.b.b().a()));
        this.f.put("collection_mode", Zc.a.a(this.c.c()).a());
    }

    private void a(@NonNull JSONObject jSONObject, @NonNull C0343e3 c0343e3) throws JSONException {
        jSONObject.put("lat", c0343e3.getLatitude());
        jSONObject.put("lon", c0343e3.getLongitude());
        jSONObject.putOpt(CrashlyticsController.FIREBASE_TIMESTAMP, Long.valueOf(c0343e3.getTime()));
        jSONObject.putOpt("precision", c0343e3.hasAccuracy() ? Float.valueOf(c0343e3.getAccuracy()) : null);
        jSONObject.putOpt("direction", c0343e3.hasBearing() ? Float.valueOf(c0343e3.getBearing()) : null);
        jSONObject.putOpt("speed", c0343e3.hasSpeed() ? Float.valueOf(c0343e3.getSpeed()) : null);
        jSONObject.putOpt("altitude", c0343e3.hasAltitude() ? Double.valueOf(c0343e3.getAltitude()) : null);
        jSONObject.putOpt("provider", O2.a(c0343e3.getProvider(), null));
        jSONObject.putOpt("original_provider", c0343e3.a());
    }
}
