package com.google.android.gms.internal.auth;

import com.google.android.gms.internal.auth.zzeo;
import com.google.android.gms.internal.auth.zzeq;
import defpackage.ai4;

/* JADX INFO: loaded from: classes2.dex */
public class zzeo<MessageType extends zzeq<MessageType, BuilderType>, BuilderType extends zzeo<MessageType, BuilderType>> extends zzdl<MessageType, BuilderType> {
    public final MessageType a;
    public MessageType b;
    public boolean c = false;

    public zzeo(MessageType messagetype) {
        this.a = messagetype;
        this.b = (MessageType) messagetype.d(4);
    }

    @Override // com.google.android.gms.internal.auth.zzdl
    public final /* bridge */ /* synthetic */ zzdl b(zzdm zzdmVar) {
        zze((zzeq) zzdmVar);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.auth.zzdl
    /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public final BuilderType clone() {
        BuilderType buildertype = (BuilderType) this.a.d(5);
        buildertype.zze(zzg());
        return buildertype;
    }

    public final BuilderType zze(MessageType messagetype) {
        if (this.c) {
            MessageType messagetype2 = (MessageType) this.b.d(4);
            ai4.c.a(messagetype2.getClass()).d(messagetype2, this.b);
            this.b = messagetype2;
            this.c = false;
        }
        MessageType messagetype3 = this.b;
        ai4.c.a(messagetype3.getClass()).d(messagetype3, messagetype);
        return this;
    }

    @Override // com.google.android.gms.internal.auth.zzfp
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public MessageType zzg() {
        if (this.c) {
            return this.b;
        }
        MessageType messagetype = this.b;
        ai4.c.a(messagetype.getClass()).a(messagetype);
        this.c = true;
        return this.b;
    }

    @Override // com.google.android.gms.internal.auth.zzfr
    public final /* bridge */ /* synthetic */ zzfq zzh() {
        return this.a;
    }
}
