package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import defpackage.th3;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ai, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0255ai {

    @NonNull
    private final R2 a;

    @NonNull
    private final Zh b;

    public C0255ai(@NonNull Zh zh) {
        this(zh, new R2());
    }

    public long a(int i) {
        return a().optLong(String.valueOf(i));
    }

    @VisibleForTesting
    public C0255ai(@NonNull Zh zh, @NonNull R2 r2) {
        this.b = zh;
        this.a = r2;
    }

    public void a(int i, long j) {
        JSONObject jSONObjectA = a();
        try {
            jSONObjectA.put(String.valueOf(i), j);
        } catch (Throwable unused) {
        }
        this.b.a(jSONObjectA.toString());
    }

    public void a(long j) {
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObjectA = a();
        Iterator<String> itKeys = jSONObjectA.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (this.a.b(jSONObjectA.optLong(next), j, th3.a("last socket open on ", next))) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jSONObjectA.remove((String) it.next());
        }
        this.b.a(jSONObjectA.toString());
    }

    @NonNull
    private JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        String strA = this.b.a();
        if (TextUtils.isEmpty(strA)) {
            return jSONObject;
        }
        try {
            return new JSONObject(strA);
        } catch (Throwable unused) {
            return jSONObject;
        }
    }
}
