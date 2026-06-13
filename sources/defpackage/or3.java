package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.zzfs;
import com.google.android.gms.measurement.internal.zzkn;
import defpackage.ei3;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class or3 implements ei3.a, oo4 {
    public final Object a;

    public /* synthetic */ or3(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.oo4
    public final void a(String str, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            ((zzkn) this.a).zzaz().zzp(new jo4(this, str, bundle));
            return;
        }
        zzfs zzfsVar = ((zzkn) this.a).l;
        if (zzfsVar != null) {
            zzfsVar.zzay().zzd().zzb("AppId not known when logging event", "_err");
        }
    }

    @Override // ei3.a
    public final Object execute() {
        return Integer.valueOf(((cu0) this.a).j());
    }
}
