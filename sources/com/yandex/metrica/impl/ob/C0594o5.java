package com.yandex.metrica.impl.ob;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ac.CrashpadServiceHelper;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0594o5 extends AbstractC0693s5 {
    private final Xm<String> b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o5$a */
    public class a implements Xm<String> {
        @Override // com.yandex.metrica.impl.ob.Xm
        public void b(@NonNull String str) {
            String str2 = str;
            if (U2.a(21)) {
                CrashpadServiceHelper.a(str2);
            }
        }
    }

    public C0594o5(@NonNull C0369f4 c0369f4) {
        this(c0369f4, new a());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0569n5
    public boolean a(@NonNull C0489k0 c0489k0) {
        Bundle bundleK = c0489k0.k();
        if (bundleK == null) {
            return true;
        }
        String string = bundleK.getString("payload_crash_id");
        if (TextUtils.isEmpty(string)) {
            return true;
        }
        this.b.b(string);
        return true;
    }

    public C0594o5(@NonNull C0369f4 c0369f4, @NonNull Xm<String> xm) {
        super(c0369f4);
        this.b = xm;
    }
}
