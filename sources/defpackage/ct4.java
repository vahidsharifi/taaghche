package defpackage;

import com.google.android.gms.internal.places.zzab;
import com.google.android.gms.internal.places.zzw;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class ct4 implements zzab {
    public int a = 0;
    public final int b;
    public final /* synthetic */ zzw c;

    public ct4(zzw zzwVar) {
        this.c = zzwVar;
        this.b = zzwVar.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a < this.b;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Byte next() {
        return Byte.valueOf(nextByte());
    }

    @Override // com.google.android.gms.internal.places.zzab
    public final byte nextByte() {
        int i = this.a;
        if (i >= this.b) {
            throw new NoSuchElementException();
        }
        this.a = i + 1;
        return this.c.h(i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
