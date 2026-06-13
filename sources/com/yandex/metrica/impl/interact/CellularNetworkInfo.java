package com.yandex.metrica.impl.interact;

import android.content.Context;
import android.text.TextUtils;
import com.yandex.metrica.impl.ob.Bk;
import com.yandex.metrica.impl.ob.Dk;
import com.yandex.metrica.impl.ob.Ek;
import com.yandex.metrica.impl.ob.Y;
import com.yandex.metrica.impl.ob.Yj;
import defpackage.i0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class CellularNetworkInfo {
    public String a = "";

    public class a implements Ek {
        public a() {
        }

        @Override // com.yandex.metrica.impl.ob.Ek
        public final void a(Dk dk) {
            Yj yjB = dk.b();
            if (yjB != null) {
                String strM = yjB.m();
                String strN = yjB.n();
                Integer numL = yjB.l();
                Integer numK = yjB.k();
                Integer numB = yjB.b();
                Integer numE = yjB.e();
                Integer numP = yjB.p();
                HashMap map = new HashMap();
                map.put("network_type", strM);
                map.put("operator_name", strN);
                map.put("country_code", numK != null ? String.valueOf(numK) : null);
                map.put("operator_id", numL != null ? String.valueOf(numL) : null);
                map.put("cell_id", numB != null ? String.valueOf(numB) : null);
                map.put("lac", numE != null ? String.valueOf(numE) : null);
                map.put("signal_strength", numP != null ? String.valueOf(numP) : null);
                StringBuilder sb = new StringBuilder();
                String str = "";
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = (String) entry.getValue();
                    if (!TextUtils.isEmpty(str2)) {
                        sb.append(str);
                        i0.c(sb, (String) entry.getKey(), "=", str2);
                        str = "&";
                    }
                }
                CellularNetworkInfo.this.a = sb.toString();
            }
        }
    }

    public CellularNetworkInfo(Context context) {
        new Bk(context, Y.g().d().b()).a(new a());
    }

    public String getCelluralInfo() {
        return this.a;
    }
}
