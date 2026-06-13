package defpackage;

import com.google.android.gms.internal.auth.zzdx;
import com.google.android.gms.internal.auth.zzeb;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class od4 implements zzdx {
    public int a = 0;
    public final int b;
    public final /* synthetic */ zzeb c;

    public od4(zzeb zzebVar) {
        this.c = zzebVar;
        this.b = zzebVar.zzd();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a < this.b;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Byte next() {
        return Byte.valueOf(zza());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.auth.zzdx
    public final byte zza() {
        int i = this.a;
        if (i >= this.b) {
            throw new NoSuchElementException();
        }
        this.a = i + 1;
        return this.c.a(i);
    }
}
