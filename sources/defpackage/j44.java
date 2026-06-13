package defpackage;

import com.google.android.gms.internal.measurement.zzae;
import com.google.android.gms.internal.measurement.zzap;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class j44 implements Iterator<zzap> {
    public int a = 0;
    public final /* synthetic */ zzae b;

    public j44(zzae zzaeVar) {
        this.b = zzaeVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a < this.b.zzc();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ zzap next() {
        if (this.a >= this.b.zzc()) {
            throw new NoSuchElementException(v1.b(32, "Out of bounds index: ", this.a));
        }
        zzae zzaeVar = this.b;
        int i = this.a;
        this.a = i + 1;
        return zzaeVar.zze(i);
    }
}
