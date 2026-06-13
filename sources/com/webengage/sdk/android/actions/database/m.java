package com.webengage.sdk.android.actions.database;

import android.content.Context;
import com.webengage.sdk.android.WebEngage;
import com.webengage.sdk.android.g0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
class m implements s {
    public Context a;

    public m(Context context) {
        this.a = context;
    }

    @Override // com.webengage.sdk.android.actions.database.s
    public boolean a(com.webengage.sdk.android.l lVar) {
        ArrayList<com.webengage.sdk.android.l> arrayList = new ArrayList<>();
        arrayList.add(lVar);
        return a(arrayList);
    }

    public boolean a(ArrayList<com.webengage.sdk.android.l> arrayList) {
        WebEngage.startService(com.webengage.sdk.android.o.a(g0.e, arrayList, this.a), this.a);
        return true;
    }
}
