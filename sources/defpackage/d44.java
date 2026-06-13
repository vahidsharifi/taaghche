package defpackage;

import com.google.android.gms.internal.measurement.zzap;
import com.google.android.gms.internal.measurement.zzat;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class d44 implements Iterator<zzap> {
    public final /* synthetic */ Iterator a;
    public final /* synthetic */ Iterator b;

    public d44(Iterator it, Iterator it2) {
        this.a = it;
        this.b = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a.hasNext()) {
            return true;
        }
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ zzap next() {
        if (this.a.hasNext()) {
            return new zzat(((Integer) this.a.next()).toString());
        }
        if (this.b.hasNext()) {
            return new zzat((String) this.b.next());
        }
        throw new NoSuchElementException();
    }
}
