package defpackage;

import com.facebook.c;
import defpackage.mx0;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public final class cj1 implements mx0.a {
    @Override // mx0.a
    public final void a(boolean z) {
        if (z && c.a()) {
            File fileB = ej1.b();
            File[] fileArrListFiles = fileB == null ? new File[0] : fileB.listFiles(new et0());
            ArrayList arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                bt0 bt0Var = new bt0(file);
                if ((bt0Var.b == null || bt0Var.c == null) ? false : true) {
                    arrayList.add(bt0Var);
                }
            }
            Collections.sort(arrayList, new ct0());
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < arrayList.size() && i < 1000; i++) {
                jSONArray.put(arrayList.get(i));
            }
            ej1.d("error_reports", jSONArray, new dt0(arrayList));
        }
    }
}
