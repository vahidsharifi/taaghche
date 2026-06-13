package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.C0580ng;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class Dj {
    @NonNull
    public C0580ng.x[] a(@Nullable JSONArray jSONArray) {
        int i;
        if (jSONArray == null) {
            return new C0580ng.x[0];
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                Integer num = null;
                Integer numA = Bm.a(jSONObject, "type", (Integer) null);
                if (numA != null) {
                    int iIntValue = numA.intValue();
                    if (iIntValue == 0) {
                        i = 0;
                    } else if (iIntValue == 1) {
                        i = 1;
                    } else if (iIntValue == 2) {
                        i = 2;
                    } else if (iIntValue == 3) {
                        i = 3;
                    }
                    num = i;
                }
                String strB = Bm.b(jSONObject, "value");
                if (num != null && strB != null) {
                    C0580ng.x xVar = new C0580ng.x();
                    xVar.b = num.intValue();
                    xVar.c = strB;
                    arrayList.add(xVar);
                }
            } catch (Throwable unused) {
            }
        }
        return (C0580ng.x[]) arrayList.toArray(new C0580ng.x[0]);
    }
}
