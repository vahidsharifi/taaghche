package com.webengage.sdk.android;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class d0 implements Serializable {
    private String a;
    private Object b;

    private d0() {
        this.a = null;
        this.b = null;
    }

    public d0(String str, Object obj) {
        this.a = str;
        this.b = obj;
    }

    public String a() {
        return this.a;
    }

    public Object b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        return false;
    }

    public int hashCode() {
        if (this.a == null || this.b == null) {
            return super.hashCode();
        }
        return (this.a + this.b).hashCode();
    }
}
