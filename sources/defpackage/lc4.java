package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.measurement.zzcc;
import com.google.android.gms.internal.measurement.zzee;

/* JADX INFO: loaded from: classes2.dex */
public final class lc4 extends pd4 {
    public final /* synthetic */ String e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ zzee g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc4(zzee zzeeVar, String str, Object obj) {
        super(zzeeVar, false);
        this.g = zzeeVar;
        this.e = str;
        this.f = obj;
    }

    @Override // defpackage.pd4
    public final void a() {
        ((zzcc) Preconditions.checkNotNull(this.g.h)).logHealthData(5, this.e, ObjectWrapper.wrap(this.f), ObjectWrapper.wrap(null), ObjectWrapper.wrap(null));
    }
}
