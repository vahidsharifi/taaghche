package com.yandex.metrica.impl.ob;

import defpackage.o12;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public final class Wi {
    private final int a;

    public Wi(int i) {
        this.a = i;
    }

    public final int a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof Wi) && this.a == ((Wi) obj).a;
        }
        return true;
    }

    public int hashCode() {
        return this.a;
    }

    public String toString() {
        return o12.a(p12.a("StartupUpdateConfig(intervalSeconds="), this.a, ")");
    }
}
