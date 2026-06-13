package defpackage;

import com.google.android.gms.common.api.internal.ApiKey;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes.dex */
public final class sz3 {
    public final ApiKey<?> a;
    public final TaskCompletionSource<Boolean> b = new TaskCompletionSource<>();

    public sz3(ApiKey<?> apiKey) {
        this.a = apiKey;
    }
}
