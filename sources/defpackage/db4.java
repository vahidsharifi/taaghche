package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.measurement.zzcb;
import com.google.android.gms.internal.measurement.zzcc;
import com.google.android.gms.internal.measurement.zzcl;
import com.google.android.gms.internal.measurement.zzee;
import com.google.android.gms.measurement.internal.zzfk;

/* JADX INFO: loaded from: classes2.dex */
public final class db4 extends pd4 {
    public final /* synthetic */ Context e;
    public final /* synthetic */ Bundle f;
    public final /* synthetic */ zzee g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db4(zzee zzeeVar, String str, String str2, Context context, Bundle bundle) {
        super(zzeeVar, true);
        this.g = zzeeVar;
        this.e = context;
        this.f = bundle;
    }

    @Override // defpackage.pd4
    public final void a() {
        zzcc zzccVarAsInterface;
        try {
            Preconditions.checkNotNull(this.e);
            zzee zzeeVar = this.g;
            Context context = this.e;
            zzeeVar.getClass();
            try {
                zzccVarAsInterface = zzcb.asInterface(DynamiteModule.load(context, DynamiteModule.PREFER_HIGHEST_OR_REMOTE_VERSION, ModuleDescriptor.MODULE_ID).instantiate("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
            } catch (DynamiteModule.LoadingException e) {
                zzeeVar.a(e, true, false);
                zzccVarAsInterface = null;
            }
            zzeeVar.h = zzccVarAsInterface;
            if (this.g.h == null) {
                this.g.getClass();
                return;
            }
            int localVersion = DynamiteModule.getLocalVersion(this.e, ModuleDescriptor.MODULE_ID);
            ((zzcc) Preconditions.checkNotNull(this.g.h)).initialize(ObjectWrapper.wrap(this.e), new zzcl(42097L, Math.max(localVersion, r0), DynamiteModule.getRemoteVersion(this.e, ModuleDescriptor.MODULE_ID) < localVersion, null, null, null, this.f, zzfk.zza(this.e)), this.a);
        } catch (Exception e2) {
            this.g.a(e2, true, false);
        }
    }
}
