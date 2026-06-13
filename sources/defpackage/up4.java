package defpackage;

import com.google.android.gms.internal.measurement.zzjp;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class up4 extends jq4 {
    public up4(int i) {
        super(i);
    }

    @Override // defpackage.jq4
    public final void a() {
        if (!this.d) {
            for (int i = 0; i < b(); i++) {
                Map.Entry entryD = d(i);
                if (((zzjp) entryD.getKey()).zzc()) {
                    entryD.setValue(Collections.unmodifiableList((List) entryD.getValue()));
                }
            }
            for (Map.Entry entry : this.c.isEmpty() ? g61.g : this.c.entrySet()) {
                if (((zzjp) entry.getKey()).zzc()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.a();
    }
}
