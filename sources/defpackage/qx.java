package defpackage;

import android.os.Handler;
import android.util.SparseArray;
import ir.mservices.mybook.adapters.a;

/* JADX INFO: loaded from: classes2.dex */
public final class qx implements Runnable {
    public final /* synthetic */ a a;

    public qx(a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.a;
        SparseArray<hy> sparseArray = aVar.f;
        aVar.e(sparseArray.get(sparseArray.get(aVar.h.id).parent));
        a aVar2 = this.a;
        aVar2.f(aVar2.d.pop().intValue());
        this.a.e = true;
        new Handler().post(new hg0(this, 2));
    }
}
