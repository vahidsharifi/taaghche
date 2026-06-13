package com.yandex.metrica.impl.ob;

import androidx.annotation.Nullable;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public class Yi {

    @Nullable
    public final a a;

    @Nullable
    public final a b;

    public static class a {
        public final int a;
        public final long b;

        public a(int i, long j) {
            this.a = i;
            this.b = j;
        }

        public String toString() {
            StringBuilder sbA = p12.a("Item{refreshEventCount=");
            sbA.append(this.a);
            sbA.append(", refreshPeriodSeconds=");
            sbA.append(this.b);
            sbA.append('}');
            return sbA.toString();
        }
    }

    public enum b {
        WIFI,
        CELL
    }

    public Yi(@Nullable a aVar, @Nullable a aVar2) {
        this.a = aVar;
        this.b = aVar2;
    }

    public String toString() {
        StringBuilder sbA = p12.a("ThrottlingConfig{cell=");
        sbA.append(this.a);
        sbA.append(", wifi=");
        sbA.append(this.b);
        sbA.append('}');
        return sbA.toString();
    }
}
