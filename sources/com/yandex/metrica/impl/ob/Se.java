package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.PreloadInfo;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Se {

    @Nullable
    private Oe a;

    public Se(@Nullable PreloadInfo preloadInfo, @NonNull Lm lm, boolean z) {
        if (preloadInfo != null) {
            if (!TextUtils.isEmpty(preloadInfo.getTrackingId())) {
                this.a = new Oe(preloadInfo.getTrackingId(), new JSONObject(preloadInfo.getAdditionalParams()), true, z, E0.APP);
            } else if (lm.c()) {
                lm.a("Required field \"PreloadInfo.trackingId\" is empty!\nThis preload info will be skipped.");
            }
        }
    }

    @NonNull
    public JSONObject a(@NonNull JSONObject jSONObject) {
        Oe oe = this.a;
        if (oe != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("trackingId", oe.a);
                    jSONObject2.put("additionalParams", oe.b);
                    jSONObject2.put("wasSet", oe.c);
                    jSONObject2.put("autoTracking", oe.d);
                    jSONObject2.put("source", oe.e.a());
                } catch (Throwable unused) {
                }
                jSONObject.put("preloadInfo", jSONObject2);
            } catch (Throwable unused2) {
            }
        }
        return jSONObject;
    }
}
