package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import defpackage.ez3;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class G5 extends AbstractC0693s5 {
    public G5(C0369f4 c0369f4) {
        super(c0369f4);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0569n5
    public boolean a(@NonNull C0489k0 c0489k0) {
        String strO = c0489k0.o();
        ez3 ez3VarA = C0439i.a(strO);
        String strH = a().h();
        ez3 ez3VarA2 = C0439i.a(strH);
        if (!ez3VarA.equals(ez3VarA2)) {
            boolean z = false;
            if (TextUtils.isEmpty(ez3VarA.a) && !TextUtils.isEmpty(ez3VarA2.a)) {
                c0489k0.e(strH);
                a(c0489k0, Tm.LOGOUT);
            } else {
                if (!TextUtils.isEmpty(ez3VarA.a) && TextUtils.isEmpty(ez3VarA2.a)) {
                    a(c0489k0, Tm.LOGIN);
                } else {
                    if (!TextUtils.isEmpty(ez3VarA.a) && !ez3VarA.a.equals(ez3VarA2.a)) {
                        z = true;
                    }
                    if (z) {
                        a(c0489k0, Tm.SWITCH);
                    } else {
                        a(c0489k0, Tm.UPDATE);
                    }
                }
            }
            a().a(strO);
        }
        return true;
    }

    private void a(C0489k0 c0489k0, Tm tm) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("action", tm.toString());
            string = jSONObject.toString();
        } catch (Throwable unused) {
            string = null;
        }
        c0489k0.f(string);
        a().r().b(c0489k0);
    }
}
