package com.yandex.metrica.impl.ob;

import android.content.ContentValues;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class N3 implements InterfaceC0340e0<Map<String, ? extends String>> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0340e0, defpackage.y31
    public Object invoke(ContentValues contentValues) {
        String asString = contentValues.getAsString("clids");
        HashMap<String, String> mapD = Bm.d(asString);
        if (Bm.d(mapD)) {
            return mapD;
        }
        B2.b(defpackage.ze.d("Passed clids (", asString, ") are invalid."), new Object[0]);
        return null;
    }
}
