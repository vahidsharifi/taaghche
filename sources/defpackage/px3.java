package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class px3 {

    @VisibleForTesting
    public static final Map<String, String> a = new HashMap();

    public static File a(@NonNull UUID uuid) {
        return new File(at0.b(), uuid.toString() + ".dat");
    }
}
