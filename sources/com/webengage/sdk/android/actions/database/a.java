package com.webengage.sdk.android.actions.database;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class a extends com.webengage.sdk.android.a {
    private Context c;

    public a(Context context) {
        super(context);
        this.c = null;
        this.c = context.getApplicationContext();
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Object obj) {
        String strD = d();
        y yVarB = y.b(this.c);
        if (strD.isEmpty()) {
            strD = g();
        }
        Map<String, Object> mapA = yVarB.a(strD);
        if (mapA == null || mapA.size() <= 0) {
            return null;
        }
        DataHolder.get().c(mapA);
        return null;
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Map<String, Object> map) {
        return null;
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
    }
}
