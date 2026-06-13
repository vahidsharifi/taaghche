package com.google.protobuf;

import defpackage.jt;

/* JADX INFO: loaded from: classes2.dex */
public class t {
    public volatile b0 a;
    public volatile jt b;

    static {
        k.a();
    }

    public final b0 a(b0 b0Var) {
        if (this.a == null) {
            synchronized (this) {
                if (this.a == null) {
                    try {
                        this.a = b0Var;
                        this.b = jt.b;
                    } catch (InvalidProtocolBufferException unused) {
                        this.a = b0Var;
                        this.b = jt.b;
                    }
                }
            }
        }
        return this.a;
    }

    public final jt b() {
        if (this.b != null) {
            return this.b;
        }
        synchronized (this) {
            if (this.b != null) {
                return this.b;
            }
            if (this.a == null) {
                this.b = jt.b;
            } else {
                this.b = this.a.toByteString();
            }
            return this.b;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        b0 b0Var = this.a;
        b0 b0Var2 = tVar.a;
        return (b0Var == null && b0Var2 == null) ? b().equals(tVar.b()) : (b0Var == null || b0Var2 == null) ? b0Var != null ? b0Var.equals(tVar.a(b0Var.getDefaultInstanceForType())) : a(b0Var2.getDefaultInstanceForType()).equals(b0Var2) : b0Var.equals(b0Var2);
    }

    public int hashCode() {
        return 1;
    }
}
