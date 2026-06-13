package com.webengage.sdk.android.actions.database;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class c implements s {
    private e a;
    private j b;

    public c(e eVar, j jVar) {
        this.a = eVar;
        this.b = jVar;
    }

    @Override // com.webengage.sdk.android.actions.database.s
    public boolean a(com.webengage.sdk.android.l lVar) {
        ArrayList<com.webengage.sdk.android.l> arrayList = new ArrayList<>();
        arrayList.add(lVar);
        return a(arrayList);
    }

    public boolean a(ArrayList<com.webengage.sdk.android.l> arrayList) {
        return this.a.a(arrayList) && this.b.a(arrayList);
    }
}
