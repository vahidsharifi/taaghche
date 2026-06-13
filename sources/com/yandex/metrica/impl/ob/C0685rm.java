package com.yandex.metrica.impl.ob;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0685rm {

    @NonNull
    private final Set<String> a;

    public C0685rm(@NonNull Set<String> set) {
        this.a = set;
    }

    @Nullable
    public String a() {
        if (!U2.a(21)) {
            return a(new String[]{Build.CPU_ABI, Build.CPU_ABI2});
        }
        String strA = a(Build.SUPPORTED_64_BIT_ABIS);
        return strA != null ? strA : a(Build.SUPPORTED_32_BIT_ABIS);
    }

    @Nullable
    private String a(String[] strArr) {
        for (String str : strArr) {
            if (this.a.contains(str)) {
                return str;
            }
        }
        return null;
    }
}
