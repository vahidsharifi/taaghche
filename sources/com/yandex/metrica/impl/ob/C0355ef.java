package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.Yf;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ef, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0355ef implements Cif {
    @Override // com.yandex.metrica.impl.ob.Cif
    @Nullable
    public Yf.d.a.b a(@Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        Wf[] wfArr;
        Yf.d.a.b bVar = new Yf.d.a.b();
        if (num != null) {
            bVar.d = num.intValue();
        }
        if (str != null) {
            bVar.e = str;
        }
        Wf[] wfArrB = null;
        try {
            try {
                if (!TextUtils.isEmpty(str3)) {
                    wfArrB = C0317d2.b(new JSONArray(str3));
                }
            } catch (Throwable unused) {
            }
            wfArr = wfArrB;
        } catch (Throwable unused2) {
            wfArr = new Wf[]{C0317d2.b(new JSONObject(str3))};
        }
        if (wfArr != null) {
            bVar.b = wfArr;
        }
        if (!TextUtils.isEmpty(str2)) {
            Zf[] zfArrA = new Zf[0];
            try {
                zfArrA = C0317d2.a(new JSONArray(str2));
            } catch (Throwable unused3) {
            }
            bVar.c = zfArrA;
        }
        return bVar;
    }
}
