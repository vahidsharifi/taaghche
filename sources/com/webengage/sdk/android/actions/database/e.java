package com.webengage.sdk.android.actions.database;

import android.content.Context;
import com.google.android.exoplayer2.util.MimeTypes;
import com.webengage.sdk.android.Logger;
import defpackage.p12;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
class e implements s {
    public Context a;

    public e(Context context) {
        this.a = context;
    }

    public int a() {
        return i.b(this.a).d();
    }

    public ArrayList<com.webengage.sdk.android.l> a(int i) {
        return i.b(this.a).a(i);
    }

    @Override // com.webengage.sdk.android.actions.database.s
    public boolean a(com.webengage.sdk.android.l lVar) {
        if (lVar == null) {
            return false;
        }
        i.b(this.a).a(lVar);
        if (!lVar.b().equals(MimeTypes.BASE_TYPE_APPLICATION)) {
            return true;
        }
        StringBuilder sbA = p12.a("Event : ");
        sbA.append(lVar.d());
        sbA.append(" successfully Logged");
        Logger.d("WebEngage", sbA.toString());
        return true;
    }

    public boolean a(ArrayList<com.webengage.sdk.android.l> arrayList) {
        if (arrayList == null) {
            return true;
        }
        Iterator<com.webengage.sdk.android.l> it = arrayList.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
        return true;
    }
}
