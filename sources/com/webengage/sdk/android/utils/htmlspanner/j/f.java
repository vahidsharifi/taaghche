package com.webengage.sdk.android.utils.htmlspanner.j;

/* JADX INFO: loaded from: classes2.dex */
public final class f {
    private String a;

    public f(String str) {
        this.a = str;
    }

    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return ((f) obj).a.equalsIgnoreCase(this.a);
        }
        return false;
    }

    public int hashCode() {
        return toString().hashCode();
    }

    public String toString() {
        return this.a;
    }
}
