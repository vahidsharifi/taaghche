package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0480jg;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Pe implements InterfaceC0425ha<Oe, C0480jg.a> {

    @NonNull
    private final Ne a = new Ne();

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0480jg.a b(@NonNull Oe oe) {
        C0480jg.a aVar = new C0480jg.a();
        if (!TextUtils.isEmpty(oe.a)) {
            aVar.b = oe.a;
        }
        aVar.c = oe.b.toString();
        aVar.d = oe.c;
        aVar.e = oe.d;
        aVar.f = this.a.b(oe.e).intValue();
        return aVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Oe a(@NonNull C0480jg.a aVar) {
        JSONObject jSONObject;
        String str = aVar.b;
        String str2 = aVar.c;
        if (!TextUtils.isEmpty(str2)) {
            try {
                jSONObject = new JSONObject(str2);
            } catch (Throwable unused) {
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
        }
        return new Oe(str, jSONObject, aVar.d, aVar.e, this.a.a(Integer.valueOf(aVar.f)));
    }
}
