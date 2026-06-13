package com.google.android.gms.internal.common;

import defpackage.at4;
import defpackage.ls4;
import defpackage.or3;
import defpackage.xq4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzx {
    public final zzo a;
    public final boolean b;
    public final or3 c;

    public zzx(or3 or3Var, boolean z, zzo zzoVar) {
        this.c = or3Var;
        this.b = z;
        this.a = zzoVar;
    }

    public static zzx zzc(zzo zzoVar) {
        return new zzx(new or3(zzoVar), false, xq4.a);
    }

    public final zzx zzb() {
        return new zzx(this.c, true, this.a);
    }

    public final Iterable<String> zzd(CharSequence charSequence) {
        return new at4(this, charSequence);
    }

    public final List<String> zzf(CharSequence charSequence) {
        charSequence.getClass();
        ls4 ls4Var = new ls4(this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (ls4Var.hasNext()) {
            arrayList.add((String) ls4Var.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
