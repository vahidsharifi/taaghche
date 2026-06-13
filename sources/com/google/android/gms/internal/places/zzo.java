package com.google.android.gms.internal.places;

import com.google.android.gms.internal.places.zzm;
import com.google.android.gms.internal.places.zzo;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzo<MessageType extends zzm<MessageType, BuilderType>, BuilderType extends zzo<MessageType, BuilderType>> implements zzcj {
    public abstract BuilderType b(MessageType messagetype);

    @Override // com.google.android.gms.internal.places.zzcj
    public final /* synthetic */ zzcj zzb(zzck zzckVar) {
        if (zzbg().getClass().isInstance(zzckVar)) {
            return b((zzm) zzckVar);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    @Override // 
    /* JADX INFO: renamed from: zzx, reason: merged with bridge method [inline-methods] */
    public abstract BuilderType clone();
}
