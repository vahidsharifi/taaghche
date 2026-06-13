package defpackage;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.measurement.zzcc;

/* JADX INFO: loaded from: classes2.dex */
public final class wd4 extends pd4 {
    public final /* synthetic */ Bundle e;
    public final /* synthetic */ Activity f;
    public final /* synthetic */ qe4 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd4(qe4 qe4Var, Bundle bundle, Activity activity) {
        super(qe4Var.a, true);
        this.g = qe4Var;
        this.e = bundle;
        this.f = activity;
    }

    @Override // defpackage.pd4
    public final void a() {
        Bundle bundle;
        if (this.e != null) {
            bundle = new Bundle();
            if (this.e.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = this.e.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        ((zzcc) Preconditions.checkNotNull(this.g.a.h)).onActivityCreated(ObjectWrapper.wrap(this.f), bundle, this.b);
    }
}
