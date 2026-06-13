package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class I7 implements Ym<File, H7>, Xm<File> {
    @Override // com.yandex.metrica.impl.ob.Ym
    @Nullable
    public H7 a(@NonNull File file) {
        String strA = V0.a(file);
        if (!TextUtils.isEmpty(strA)) {
            try {
                return new H7(strA);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    @Override // com.yandex.metrica.impl.ob.Xm
    public void b(@NonNull File file) {
        try {
            file.delete();
        } catch (Throwable unused) {
        }
    }
}
