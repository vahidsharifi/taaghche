package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.location.Location;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.yandex.metrica.impl.ob.M;
import com.yandex.metrica.impl.ob.Zc;
import java.io.UnsupportedEncodingException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Fc {

    @NonNull
    private Context a;

    public Fc(@NonNull Context context) {
        this.a = context;
    }

    @Nullable
    public String a(@NonNull C0701sd c0701sd) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("collection_mode", c0701sd.a.a());
            jSONObject.put("lat", c0701sd.c().getLatitude());
            jSONObject.put("lon", c0701sd.c().getLongitude());
            jSONObject.putOpt(CrashlyticsController.FIREBASE_TIMESTAMP, Long.valueOf(c0701sd.c().getTime()));
            jSONObject.putOpt("receive_timestamp", Long.valueOf(c0701sd.e()));
            jSONObject.put("receive_elapsed_realtime_seconds", c0701sd.d());
            jSONObject.putOpt("precision", c0701sd.c().hasAccuracy() ? Float.valueOf(c0701sd.c().getAccuracy()) : null);
            jSONObject.putOpt("direction", c0701sd.c().hasBearing() ? Float.valueOf(c0701sd.c().getBearing()) : null);
            jSONObject.putOpt("speed", c0701sd.c().hasSpeed() ? Float.valueOf(c0701sd.c().getSpeed()) : null);
            jSONObject.putOpt("altitude", c0701sd.c().hasAltitude() ? Double.valueOf(c0701sd.c().getAltitude()) : null);
            jSONObject.putOpt("provider", O2.a(c0701sd.c().getProvider(), null));
            jSONObject.put("charge_type", c0701sd.a().a());
            string = jSONObject.toString();
        } catch (Throwable unused) {
            string = null;
        }
        if (string == null) {
            return null;
        }
        try {
            return Bm.b(this.a, string);
        } catch (UnsupportedEncodingException unused2) {
            return null;
        }
    }

    @Nullable
    public C0701sd b(long j, @NonNull String str) {
        String strA;
        try {
            strA = Bm.a(this.a, str);
        } catch (UnsupportedEncodingException unused) {
            strA = null;
        }
        if (strA != null && !TextUtils.isEmpty(strA)) {
            try {
                JSONObject jSONObject = new JSONObject(strA);
                long jOptLong = jSONObject.optLong("receive_timestamp", 0L);
                long jOptLong2 = jSONObject.optLong("receive_elapsed_realtime_seconds", 0L);
                Zc.a aVarA = Zc.a.a(jSONObject.optString("collection_mode"));
                Location location = new Location(jSONObject.optString("provider", null));
                location.setLongitude(jSONObject.optDouble("lon", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
                location.setLatitude(jSONObject.optDouble("lat", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
                location.setTime(jSONObject.optLong(CrashlyticsController.FIREBASE_TIMESTAMP, 0L));
                location.setAccuracy((float) jSONObject.optDouble("precision", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
                location.setBearing((float) jSONObject.optDouble("direction", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
                location.setSpeed((float) jSONObject.optDouble("speed", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
                location.setAltitude(jSONObject.optDouble("altitude", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
                return new C0701sd(aVarA, jOptLong, jOptLong2, location, M.b.a.a(Integer.valueOf(jSONObject.optInt("charge_type", Integer.MIN_VALUE))), Long.valueOf(j));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    @Nullable
    public Wc a(long j, @NonNull String str) {
        String strA;
        try {
            strA = Bm.a(this.a, str);
        } catch (UnsupportedEncodingException unused) {
            strA = null;
        }
        if (strA == null || TextUtils.isEmpty(strA)) {
            return null;
        }
        try {
            Wc wc = new Wc();
            try {
                wc.a(Long.valueOf(j));
                JSONObject jSONObject = new JSONObject(strA);
                wc.b(jSONObject.optLong(CrashlyticsController.FIREBASE_TIMESTAMP, 0L));
                wc.a(jSONObject.optLong("elapsed_realtime_seconds", 0L));
                wc.a(jSONObject.optJSONArray("cell_info"));
                wc.b(jSONObject.optJSONArray("wifi_info"));
                wc.a(M.b.a.a(Integer.valueOf(jSONObject.optInt("charge_type", Integer.MIN_VALUE))));
                wc.a(Zc.a.a(jSONObject.optString("collection_mode")));
            } catch (Throwable unused2) {
            }
            return wc;
        } catch (Throwable unused3) {
            return null;
        }
    }

    @Nullable
    public String a(@NonNull Wc wc) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(CrashlyticsController.FIREBASE_TIMESTAMP, wc.d());
            jSONObject.put("elapsed_realtime_seconds", wc.c());
            jSONObject.putOpt("wifi_info", wc.g());
            jSONObject.putOpt("cell_info", wc.a());
            if (wc.b() != null) {
                jSONObject.put("charge_type", wc.b().a());
            }
            if (wc.e() != null) {
                jSONObject.put("collection_mode", wc.e().a());
            }
            string = jSONObject.toString();
        } catch (Throwable unused) {
            string = null;
        }
        if (string == null) {
            return null;
        }
        try {
            return Bm.b(this.a, string);
        } catch (UnsupportedEncodingException unused2) {
            return null;
        }
    }
}
