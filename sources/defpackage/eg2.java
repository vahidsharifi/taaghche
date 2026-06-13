package defpackage;

import android.os.PersistableBundle;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(22)
public final class eg2 {
    @DoNotInline
    public static final void a(PersistableBundle persistableBundle, String str, boolean z) {
        kb.f(persistableBundle, "persistableBundle");
        persistableBundle.putBoolean(str, z);
    }

    @DoNotInline
    public static final void b(PersistableBundle persistableBundle, String str, boolean[] zArr) {
        kb.f(persistableBundle, "persistableBundle");
        kb.f(zArr, "value");
        persistableBundle.putBooleanArray(str, zArr);
    }
}
