package com.webengage.sdk.android.actions.rules.k;

import com.webengage.sdk.android.actions.database.DataHolder;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private String a;
    private List<String> b;

    public d(String str) {
        this.b = null;
        this.a = str;
        this.b = c.a().a(this.a, DataHolder.get().D());
    }

    public d(List<String> list) {
        this.a = null;
        this.b = list;
    }

    public Object a() {
        boolean zD = DataHolder.get().D();
        if (this.b == null) {
            this.b = c.a().a(this.a, zD);
        }
        try {
            return c.a().a(this.b, zD);
        } catch (Exception unused) {
            return null;
        }
    }

    public String toString() {
        return this.a;
    }
}
