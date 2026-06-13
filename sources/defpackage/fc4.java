package defpackage;

import com.google.android.gms.internal.places.zzax;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class fc4 extends vb4 {
    public fc4(int i) {
        super(i);
    }

    @Override // defpackage.vb4
    public final void a() {
        if (!this.d) {
            for (int i = 0; i < f(); i++) {
                Map.Entry entryB = b(i);
                if (((zzax) entryB.getKey()).zzaz()) {
                    entryB.setValue(Collections.unmodifiableList((List) entryB.getValue()));
                }
            }
            for (Map.Entry entry : g()) {
                if (((zzax) entry.getKey()).zzaz()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.a();
    }
}
