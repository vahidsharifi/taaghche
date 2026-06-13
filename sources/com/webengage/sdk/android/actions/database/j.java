package com.webengage.sdk.android.actions.database;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class j implements s {
    private Context a;
    private m b;

    public j(Context context, m mVar) {
        this.a = context;
        this.b = mVar;
    }

    private boolean a() {
        i iVarB = i.b(this.a);
        for (int iD = iVarB.d(); iD > 0 && r.d(); iD -= 10) {
            this.b.a(iVarB.a(10));
        }
        return true;
    }

    @Override // com.webengage.sdk.android.actions.database.s
    public boolean a(com.webengage.sdk.android.l lVar) {
        return a();
    }

    public boolean a(ArrayList<com.webengage.sdk.android.l> arrayList) {
        return a();
    }
}
