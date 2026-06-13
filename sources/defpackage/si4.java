package defpackage;

import com.google.android.gms.internal.auth.zzek;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class si4 extends ej4 {
    public si4(int i) {
        super(i);
    }

    @Override // defpackage.ej4
    public final void a() {
        if (!this.d) {
            for (int i = 0; i < b(); i++) {
                Map.Entry entryD = d(i);
                if (((zzek) entryD.getKey()).zzc()) {
                    entryD.setValue(Collections.unmodifiableList((List) entryD.getValue()));
                }
            }
            for (Map.Entry entry : this.c.isEmpty() ? lu.b : this.c.entrySet()) {
                if (((zzek) entry.getKey()).zzc()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.a();
    }
}
