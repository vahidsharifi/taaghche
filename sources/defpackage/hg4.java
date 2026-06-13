package defpackage;

import com.google.android.gms.auth.api.accounttransfer.DeviceMetaData;

/* JADX INFO: loaded from: classes.dex */
public final class hg4 extends pm4<DeviceMetaData> {
    public final /* synthetic */ ki4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg4(ki4 ki4Var, yn4 yn4Var) {
        super(yn4Var);
        this.b = ki4Var;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.gms.internal.auth.zzan, com.google.android.gms.internal.auth.zzat
    public final void zzc(DeviceMetaData deviceMetaData) {
        this.b.d.setResult((T) deviceMetaData);
    }
}
