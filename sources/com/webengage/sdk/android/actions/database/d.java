package com.webengage.sdk.android.actions.database;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
class d implements s {
    public e a;
    public m b;
    public Context c;

    public d(e eVar, m mVar, Context context) {
        this.a = eVar;
        this.b = mVar;
        this.c = context;
    }

    @Override // com.webengage.sdk.android.actions.database.s
    public boolean a(com.webengage.sdk.android.l lVar) {
        this.a.a(lVar);
        if (this.a.a() >= 5 && r.d()) {
            this.b.a(this.a.a(5));
        }
        return true;
    }
}
