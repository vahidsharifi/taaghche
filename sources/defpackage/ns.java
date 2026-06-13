package defpackage;

import android.os.Bundle;
import android.util.Size;
import android.util.SizeF;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(21)
public final class ns {
    @DoNotInline
    public static final void a(Bundle bundle, String str, Size size) {
        kb.f(bundle, "bundle");
        kb.f(str, "key");
        bundle.putSize(str, size);
    }

    @DoNotInline
    public static final void b(Bundle bundle, String str, SizeF sizeF) {
        kb.f(bundle, "bundle");
        kb.f(str, "key");
        bundle.putSizeF(str, sizeF);
    }
}
