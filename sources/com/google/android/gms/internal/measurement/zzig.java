package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzig;
import com.google.android.gms.internal.measurement.zzih;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzig<MessageType extends zzih<MessageType, BuilderType>, BuilderType extends zzig<MessageType, BuilderType>> implements zzlf {
    public abstract BuilderType b(MessageType messagetype);

    @Override // 
    public abstract BuilderType zzaq();

    public BuilderType zzas(byte[] bArr, int i, int i2) {
        throw null;
    }

    public BuilderType zzat(byte[] bArr, int i, int i2, zzjl zzjlVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzlf
    public final /* bridge */ /* synthetic */ zzlf zzau(zzlg zzlgVar) {
        if (zzbL().getClass().isInstance(zzlgVar)) {
            return b((zzih) zzlgVar);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    @Override // com.google.android.gms.internal.measurement.zzlf
    public final /* bridge */ /* synthetic */ zzlf zzav(byte[] bArr) {
        return zzas(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.measurement.zzlf
    public final /* bridge */ /* synthetic */ zzlf zzaw(byte[] bArr, zzjl zzjlVar) {
        return zzat(bArr, 0, bArr.length, zzjlVar);
    }
}
