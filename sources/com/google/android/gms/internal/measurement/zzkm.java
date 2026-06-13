package com.google.android.gms.internal.measurement;

import defpackage.mm4;

/* JADX INFO: loaded from: classes2.dex */
public class zzkm {
    public volatile zzlg a;
    public volatile zziy b;

    static {
        zzjl.zza();
    }

    public final void a(zzlg zzlgVar) {
        if (this.a != null) {
            return;
        }
        synchronized (this) {
            if (this.a == null) {
                try {
                    this.a = zzlgVar;
                    this.b = zziy.zzb;
                } catch (zzkj unused) {
                    this.a = zzlgVar;
                    this.b = zziy.zzb;
                }
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzkm)) {
            return false;
        }
        zzkm zzkmVar = (zzkm) obj;
        zzlg zzlgVar = this.a;
        zzlg zzlgVar2 = zzkmVar.a;
        if (zzlgVar == null && zzlgVar2 == null) {
            return zzb().equals(zzkmVar.zzb());
        }
        if (zzlgVar != null && zzlgVar2 != null) {
            return zzlgVar.equals(zzlgVar2);
        }
        if (zzlgVar != null) {
            zzkmVar.a(zzlgVar.zzbL());
            return zzlgVar.equals(zzkmVar.a);
        }
        a(zzlgVar2.zzbL());
        return this.a.equals(zzlgVar2);
    }

    public int hashCode() {
        return 1;
    }

    public final int zza() {
        if (this.b != null) {
            return ((mm4) this.b).b.length;
        }
        if (this.a != null) {
            return this.a.zzbt();
        }
        return 0;
    }

    public final zziy zzb() {
        if (this.b != null) {
            return this.b;
        }
        synchronized (this) {
            if (this.b != null) {
                return this.b;
            }
            if (this.a == null) {
                this.b = zziy.zzb;
            } else {
                this.b = this.a.zzbp();
            }
            return this.b;
        }
    }
}
