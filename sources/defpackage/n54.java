package defpackage;

import com.google.android.gms.internal.measurement.zzap;
import com.google.android.gms.internal.measurement.zzat;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class n54 implements Iterator<zzap> {
    public final /* synthetic */ Iterator a;

    public n54(Iterator it) {
        this.a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ zzap next() {
        return new zzat((String) this.a.next());
    }
}
