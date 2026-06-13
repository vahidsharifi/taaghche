package defpackage;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import defpackage.uc;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface ra extends Application.ActivityLifecycleCallbacks, uc.b {
    void a(@NonNull oa oaVar);

    void c();

    @Nullable
    Map<String, jv1> d();

    @WorkerThread
    void e();

    void f();

    @WorkerThread
    void g(@NonNull Context context, @NonNull oz ozVar, String str, String str2, boolean z);

    boolean h();

    void i();
}
