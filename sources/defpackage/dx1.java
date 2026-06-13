package defpackage;

import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.collection.LruCache;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class dx1 {
    public static final dx1 b = new dx1();
    public final LruCache<String, cx1> a = new LruCache<>(20);

    @VisibleForTesting
    public dx1() {
    }
}
