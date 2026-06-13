package com.google.android.gms.internal.clearcut;

import com.google.android.gms.internal.clearcut.zzfu;

/* JADX INFO: loaded from: classes2.dex */
public class zzfu<M extends zzfu<M>> extends zzfz {
    public zzfw b;

    @Override // com.google.android.gms.internal.clearcut.zzfz
    public int b() {
        if (this.b != null) {
            int i = 0;
            while (true) {
                zzfw zzfwVar = this.b;
                if (i >= zzfwVar.c) {
                    break;
                }
                zzfwVar.b[i].d();
                i++;
            }
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.clearcut.zzfz
    public void zza(zzfs zzfsVar) {
        if (this.b == null) {
            return;
        }
        int i = 0;
        while (true) {
            zzfw zzfwVar = this.b;
            if (i >= zzfwVar.c) {
                return;
            }
            zzfwVar.b[i].c();
            i++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzfz
    /* JADX INFO: renamed from: zzeo, reason: merged with bridge method [inline-methods] */
    public M clone() {
        M m = (M) super.clone();
        zzfy.zza(this, m);
        return m;
    }

    @Override // com.google.android.gms.internal.clearcut.zzfz
    /* JADX INFO: renamed from: zzep */
    public /* synthetic */ zzfz clone() {
        return (zzfu) clone();
    }
}
