package defpackage;

import com.google.android.gms.measurement.internal.zzar;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class h64 implements Iterator<String> {
    public final Iterator<String> a;

    public h64(zzar zzarVar) {
        this.a = zzarVar.a.keySet().iterator();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String next() {
        return this.a.next();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
