package defpackage;

import android.os.Trace;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(29)
public final class tm3 {
    public static void a(@NonNull String str, int i) {
        Trace.beginAsyncSection(str, i);
    }

    public static void b(@NonNull String str, int i) {
        Trace.endAsyncSection(str, i);
    }

    public static void c(@NonNull String str, int i) {
        Trace.setCounter(str, i);
    }
}
