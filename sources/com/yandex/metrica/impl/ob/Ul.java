package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.Zl;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Ul implements InterfaceC0560ml {

    @NonNull
    private final List<Zl> a;

    public Ul(@NonNull List<Zl> list) {
        this.a = list;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0560ml
    @NonNull
    public Object a(@NonNull Jl jl, @NonNull Nl nl, @NonNull C0361el c0361el, int i) {
        JSONArray jSONArray = new JSONArray();
        if (this.a.isEmpty()) {
            return jSONArray;
        }
        for (Zl zl : this.a) {
            Zl.b bVarA = zl.a(c0361el);
            int i2 = 0;
            if ((nl.f || zl.a()) && (bVarA == null || !nl.i)) {
                JSONObject jSONObjectA = zl.a(nl, bVarA);
                int length = jSONObjectA.toString().getBytes().length + 1;
                int length2 = jSONArray.length();
                if (i + length <= nl.n && length2 < nl.m) {
                    jSONArray.put(jSONObjectA);
                    i2 = length;
                }
            }
            i += i2;
        }
        return jSONArray;
    }
}
