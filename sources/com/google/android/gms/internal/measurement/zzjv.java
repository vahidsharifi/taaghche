package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjv;
import com.google.android.gms.internal.measurement.zzjz;
import defpackage.am4;
import defpackage.pp4;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class zzjv<MessageType extends zzjz<MessageType, BuilderType>, BuilderType extends zzjv<MessageType, BuilderType>> extends zzig<MessageType, BuilderType> {
    public final MessageType a;
    public MessageType b;
    public boolean c = false;

    public zzjv(MessageType messagetype) {
        this.a = messagetype;
        this.b = (MessageType) messagetype.j(4);
    }

    @Override // com.google.android.gms.internal.measurement.zzig
    public final /* bridge */ /* synthetic */ zzig b(zzih zzihVar) {
        zzay((zzjz) zzihVar);
        return this;
    }

    public final void c() {
        MessageType messagetype = (MessageType) this.b.j(4);
        pp4.c.a(messagetype.getClass()).zzg(messagetype, this.b);
        this.b = messagetype;
    }

    public final MessageType zzaA() {
        MessageType messagetype = (MessageType) zzaC();
        boolean zA = true;
        byte bByteValue = ((Byte) messagetype.j(1)).byteValue();
        if (bByteValue != 1) {
            if (bByteValue == 0) {
                zA = false;
            } else {
                zA = pp4.c.a(messagetype.getClass()).a(messagetype);
                messagetype.j(2);
            }
        }
        if (zA) {
            return messagetype;
        }
        throw new zzmh(messagetype);
    }

    @Override // com.google.android.gms.internal.measurement.zzlf
    /* JADX INFO: renamed from: zzaB, reason: merged with bridge method [inline-methods] */
    public MessageType zzaC() {
        if (this.c) {
            return this.b;
        }
        MessageType messagetype = this.b;
        pp4.c.a(messagetype.getClass()).zzf(messagetype);
        this.c = true;
        return this.b;
    }

    @Override // com.google.android.gms.internal.measurement.zzig
    public final /* bridge */ /* synthetic */ zzig zzas(byte[] bArr, int i, int i2) throws zzkj {
        zzaz(bArr, 0, i2, zzjl.zza());
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.zzig
    public final /* bridge */ /* synthetic */ zzig zzat(byte[] bArr, int i, int i2, zzjl zzjlVar) throws zzkj {
        zzaz(bArr, 0, i2, zzjlVar);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzig
    /* JADX INFO: renamed from: zzax, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final BuilderType zzaq() {
        BuilderType buildertype = (BuilderType) this.a.j(5);
        buildertype.zzay(zzaC());
        return buildertype;
    }

    public final BuilderType zzay(MessageType messagetype) {
        if (this.c) {
            c();
            this.c = false;
        }
        MessageType messagetype2 = this.b;
        pp4.c.a(messagetype2.getClass()).zzg(messagetype2, messagetype);
        return this;
    }

    public final BuilderType zzaz(byte[] bArr, int i, int i2, zzjl zzjlVar) throws zzkj {
        if (this.c) {
            c();
            this.c = false;
        }
        try {
            pp4.c.a(this.b.getClass()).d(this.b, bArr, 0, i2, new am4(zzjlVar));
            return this;
        } catch (zzkj e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw zzkj.d();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlh
    public final /* bridge */ /* synthetic */ zzlg zzbL() {
        return this.a;
    }
}
