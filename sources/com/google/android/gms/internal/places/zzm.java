package com.google.android.gms.internal.places;

import com.google.android.gms.internal.places.zzm;
import com.google.android.gms.internal.places.zzo;
import defpackage.p0;
import defpackage.y44;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzm<MessageType extends zzm<MessageType, BuilderType>, BuilderType extends zzo<MessageType, BuilderType>> implements zzck {
    private static boolean zzdu = false;
    public int zzdt = 0;

    void a(int i) {
        throw new UnsupportedOperationException();
    }

    public int b() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.places.zzck
    public final zzw zzv() {
        try {
            int iZzbh = zzbh();
            zzw zzwVar = zzw.zzeg;
            byte[] bArr = new byte[iZzbh];
            zzaj zzajVarZzc = zzaj.zzc(bArr);
            zzc(zzajVarZzc);
            if (zzajVarZzc.zzak() == 0) {
                return new y44(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sbC = p0.c(name.length() + 62 + 10, "Serializing ", name, " to a ", "ByteString");
            sbC.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sbC.toString(), e);
        }
    }
}
