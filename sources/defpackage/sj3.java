package defpackage;

import com.google.android.exoplayer2.extractor.mp3.IndexSeeker;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class sj3 {
    public static final long a = je0.F("kotlinx.coroutines.scheduler.resolution.ns", IndexSeeker.MIN_TIME_BETWEEN_POINTS_US, 1, Long.MAX_VALUE);
    public static final int b;
    public static final int c;
    public static final long d;
    public static i72 e;
    public static final qj3 f;
    public static final qj3 g;

    static {
        int i = mi3.a;
        if (i < 2) {
            i = 2;
        }
        b = je0.I("kotlinx.coroutines.scheduler.core.pool.size", i, 1, 0, 8);
        c = je0.I("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        d = TimeUnit.SECONDS.toNanos(je0.F("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        e = i72.b;
        f = new qj3(0);
        g = new qj3(1);
    }
}
