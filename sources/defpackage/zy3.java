package defpackage;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.rtm.client.ExceptionProcessor;

/* JADX INFO: loaded from: classes2.dex */
public final class zy3 implements qy3 {

    @NonNull
    public final ExceptionProcessor a;

    public zy3(@NonNull az3 az3Var, @NonNull Context context) {
        this.a = new ExceptionProcessor(context, new yx3());
    }

    @Override // defpackage.qy3
    public final void reportException(@Nullable String str, @Nullable Throwable th) {
        try {
            this.a.onException(str, th);
        } catch (Throwable unused) {
        }
    }
}
