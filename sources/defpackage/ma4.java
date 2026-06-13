package defpackage;

import android.app.Activity;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.measurement.zzcc;
import com.google.android.gms.internal.measurement.zzee;

/* JADX INFO: loaded from: classes2.dex */
public final class ma4 extends pd4 {
    public final /* synthetic */ Activity e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;
    public final /* synthetic */ zzee h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma4(zzee zzeeVar, Activity activity, String str, String str2) {
        super(zzeeVar, true);
        this.h = zzeeVar;
        this.e = activity;
        this.f = str;
        this.g = str2;
    }

    @Override // defpackage.pd4
    public final void a() {
        ((zzcc) Preconditions.checkNotNull(this.h.h)).setCurrentScreen(ObjectWrapper.wrap(this.e), this.f, this.g, this.a);
    }
}
