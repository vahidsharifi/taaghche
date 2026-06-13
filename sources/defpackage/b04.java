package defpackage;

import androidx.annotation.BinderThread;
import com.google.android.gms.common.api.internal.zaaw;
import com.google.android.gms.signin.internal.zac;
import com.google.android.gms.signin.internal.zak;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class b04 extends zac {
    public final WeakReference<zaaw> a;

    public b04(zaaw zaawVar) {
        this.a = new WeakReference<>(zaawVar);
    }

    @Override // com.google.android.gms.signin.internal.zac, com.google.android.gms.signin.internal.zae
    @BinderThread
    public final void zab(zak zakVar) {
        zaaw zaawVar = this.a.get();
        if (zaawVar == null) {
            return;
        }
        zaawVar.a.b(new a04(zaawVar, zaawVar, zakVar));
    }
}
