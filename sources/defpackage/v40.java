package defpackage;

import android.hardware.SensorManager;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class v40 {

    @Nullable
    public static SensorManager b;

    @Nullable
    public static iu3 c;

    @Nullable
    public static String d;
    public static Boolean f;
    public static volatile Boolean g;
    public static final ju3 a = new ju3();
    public static final AtomicBoolean e = new AtomicBoolean(true);

    static {
        Boolean bool = Boolean.FALSE;
        f = bool;
        g = bool;
    }
}
