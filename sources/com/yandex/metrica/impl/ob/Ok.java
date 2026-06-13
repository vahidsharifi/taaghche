package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Ok {

    @NonNull
    private final LinkedList<JSONObject> a;

    @NonNull
    private final I9 b;

    @NonNull
    private final LinkedList<String> c;

    @NonNull
    private final InterfaceC0510kl d;
    private int e;

    public Ok(int i, @NonNull I9 i9) {
        this(i, i9, new Jk());
    }

    public void a(@NonNull JSONObject jSONObject) {
        if (this.a.size() == this.e) {
            this.a.removeLast();
            this.c.removeLast();
        }
        String string = jSONObject.toString();
        this.a.addFirst(jSONObject);
        this.c.addFirst(string);
        if (this.c.isEmpty()) {
            return;
        }
        this.b.a(this.c);
    }

    @NonNull
    public List<JSONObject> b() {
        return this.a;
    }

    @VisibleForTesting
    public Ok(int i, @NonNull I9 i9, @NonNull InterfaceC0510kl interfaceC0510kl) {
        this.a = new LinkedList<>();
        this.c = new LinkedList<>();
        this.e = i;
        this.b = i9;
        this.d = interfaceC0510kl;
        a(i9);
    }

    private void a(@NonNull I9 i9) {
        List<String> listH = i9.h();
        for (int iMax = Math.max(0, listH.size() - this.e); iMax < listH.size(); iMax++) {
            String str = listH.get(iMax);
            try {
                this.a.addLast(new JSONObject(str));
                this.c.addLast(str);
            } catch (Throwable unused) {
            }
        }
    }

    @NonNull
    public JSONObject a() {
        return this.d.a(new JSONArray((Collection) this.a));
    }
}
