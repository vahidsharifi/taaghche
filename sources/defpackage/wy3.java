package defpackage;

import androidx.annotation.NonNull;
import com.yandex.metrica.rtm.client.DataSender;
import com.yandex.metrica.rtm.client.ReporterDescriptor;

/* JADX INFO: loaded from: classes2.dex */
public final class wy3 implements ny3 {
    public wy3(@NonNull dz3 dz3Var, @NonNull String str, boolean z) {
        new DataSender(new gz3(), new ReporterDescriptor(str, z));
    }
}
