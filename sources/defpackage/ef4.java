package defpackage;

import com.google.android.gms.internal.clearcut.zzca;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class ef4 extends bf4 {
    public ef4(int i) {
        super(i);
    }

    @Override // defpackage.bf4
    public final void i() {
        if (!this.d) {
            for (int i = 0; i < e(); i++) {
                Map.Entry entryC = c(i);
                if (((zzca) entryC.getKey()).zzaw()) {
                    entryC.setValue(Collections.unmodifiableList((List) entryC.getValue()));
                }
            }
            for (Map.Entry entry : f()) {
                if (((zzca) entry.getKey()).zzaw()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.i();
    }
}
