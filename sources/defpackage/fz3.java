package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.yandex.metrica.rtm.service.EventToReporterProxy;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class fz3 implements ty3 {

    @NonNull
    public final EventToReporterProxy a;

    public fz3(@NonNull az3 az3Var, @NonNull Context context, @NonNull Executor executor, @NonNull bz3 bz3Var) {
        this.a = new EventToReporterProxy(new yx3(), context, executor, new jy3());
    }

    @Override // defpackage.ty3
    public final void reportData(@NonNull Bundle bundle) {
        try {
            this.a.reportData(bundle);
        } catch (Throwable unused) {
        }
    }
}
