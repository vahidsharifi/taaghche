package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import defpackage.xt1;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public interface ProgressUpdater {
    @NonNull
    xt1<Void> updateProgress(@NonNull Context context, @NonNull UUID uuid, @NonNull Data data);
}
