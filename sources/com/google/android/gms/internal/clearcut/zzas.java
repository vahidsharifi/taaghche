package com.google.android.gms.internal.clearcut;

import com.google.android.gms.internal.clearcut.zzas;
import com.google.android.gms.internal.clearcut.zzat;
import defpackage.e84;
import defpackage.p0;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzas<MessageType extends zzas<MessageType, BuilderType>, BuilderType extends zzat<MessageType, BuilderType>> implements zzdo {
    private static boolean zzey = false;
    public int zzex = 0;

    public void a(int i) {
        throw new UnsupportedOperationException();
    }

    public int b() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.clearcut.zzdo
    public final zzbb zzr() {
        try {
            int iZzas = zzas();
            zzbb zzbbVar = zzbb.zzfi;
            byte[] bArr = new byte[iZzas];
            zzbn zzbnVarZzc = zzbn.zzc(bArr);
            zzb(zzbnVarZzc);
            if (zzbnVarZzc.zzag() == 0) {
                return new e84(bArr);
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
