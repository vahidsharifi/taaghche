package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes2.dex */
public final class xn4 {
    public final Clock a;
    public long b;

    public xn4(Clock clock) {
        Preconditions.checkNotNull(clock);
        this.a = clock;
    }
}
