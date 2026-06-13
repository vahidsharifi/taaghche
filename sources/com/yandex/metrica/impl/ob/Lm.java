package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.Yf;

/* JADX INFO: loaded from: classes2.dex */
public class Lm extends Dm {
    private static final int[] d = {3, 6, 4};
    private static final Lm e = new Lm("");

    public Lm(@Nullable String str) {
        super(str);
    }

    public static Lm g() {
        return e;
    }

    public void a(@NonNull Yf.d dVar, String str) {
        boolean z;
        String string;
        for (Yf.d.a aVar : dVar.d) {
            if (aVar != null) {
                int[] iArr = d;
                int length = iArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        z = false;
                        break;
                    }
                    if (aVar.d == iArr[i]) {
                        z = true;
                        break;
                    }
                    i++;
                }
                if (z) {
                    StringBuilder sbE = defpackage.v1.e(str, ": ");
                    if (aVar.d == 3 && TextUtils.isEmpty(aVar.e)) {
                        string = "Native crash of app";
                    } else if (aVar.d == 4) {
                        StringBuilder sb = new StringBuilder(aVar.e);
                        byte[] bArr = aVar.f;
                        if (bArr != null) {
                            String str2 = new String(bArr);
                            if (!TextUtils.isEmpty(str2)) {
                                sb.append(" with value ");
                                sb.append(str2);
                            }
                        }
                        string = sb.toString();
                    } else {
                        string = aVar.e;
                    }
                    sbE.append(string);
                    b(sbE.toString());
                }
            }
        }
    }

    @Override // com.yandex.metrica.impl.ob.Co
    public String b() {
        return "AppMetrica";
    }

    public Lm() {
        this("");
    }
}
