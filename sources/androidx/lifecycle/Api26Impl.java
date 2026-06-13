package androidx.lifecycle;

import androidx.annotation.RequiresApi;
import defpackage.kb;
import java.time.Duration;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(26)
public final class Api26Impl {
    public static final Api26Impl INSTANCE = new Api26Impl();

    private Api26Impl() {
    }

    public final long toMillis(Duration duration) {
        kb.f(duration, "timeout");
        return duration.toMillis();
    }
}
