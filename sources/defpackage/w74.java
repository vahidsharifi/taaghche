package defpackage;

import com.google.android.gms.internal.clearcut.zzbb;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class w74 implements Iterator {
    public int a = 0;
    public final int b;
    public final /* synthetic */ zzbb c;

    public w74(zzbb zzbbVar) {
        this.c = zzbbVar;
        this.b = zzbbVar.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a < this.b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        try {
            zzbb zzbbVar = this.c;
            int i = this.a;
            this.a = i + 1;
            return Byte.valueOf(zzbbVar.zzj(i));
        } catch (IndexOutOfBoundsException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
