package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.P3;
import java.util.HashMap;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.u2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0740u2 implements InterfaceC0765v2<P3.a> {
    private final Context a;

    public C0740u2(@NonNull Context context) {
        this.a = context;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0765v2, defpackage.w31
    @Nullable
    public Object invoke() {
        Cursor cursorQuery;
        String string;
        String string2;
        P3.a aVar = null;
        try {
            cursorQuery = this.a.getContentResolver().query(Uri.parse("content://com.yandex.preinstallsatellite.appmetrica.provider/clids"), null, null, null, null);
        } catch (Throwable th) {
            th = th;
            cursorQuery = null;
        }
        try {
            if (cursorQuery != null) {
                HashMap map = new HashMap();
                while (cursorQuery.moveToNext()) {
                    try {
                        string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("clid_key"));
                        string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("clid_value"));
                    } catch (Throwable unused) {
                    }
                    if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                        B2.a("Invalid clid {%s : %s}", string, string2);
                    } else {
                        map.put(string, string2);
                    }
                }
                B2.a("Clids from satellite: %s", map);
                P3.a aVar2 = new P3.a(map, E0.SATELLITE);
                U2.a(cursorQuery);
                aVar = aVar2;
            } else {
                B2.a("No Satellite content provider found", new Object[0]);
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                B2.a(th, "Error while getting satellite clids", new Object[0]);
            } finally {
                U2.a(cursorQuery);
            }
        }
        return aVar;
    }
}
