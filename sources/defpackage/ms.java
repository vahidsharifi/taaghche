package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(18)
public final class ms {
    @DoNotInline
    public static final void a(Bundle bundle, String str, IBinder iBinder) {
        kb.f(bundle, "bundle");
        kb.f(str, "key");
        bundle.putBinder(str, iBinder);
    }
}
