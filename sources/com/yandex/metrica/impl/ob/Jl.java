package com.yandex.metrica.impl.ob;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class Jl {

    @Nullable
    private C0759ul a;

    public void a(@NonNull C0809wl c0809wl, @NonNull View view, @NonNull InterfaceC0535ll interfaceC0535ll) {
        C0759ul c0759ulB = c0809wl.b(null, view, 0);
        this.a = c0759ulB;
        if (c0759ulB != null) {
            a(c0809wl, c0759ulB, view, 1, interfaceC0535ll);
        }
    }

    @NonNull
    public JSONObject a(@NonNull Nl nl, @NonNull C0361el c0361el, int i) {
        C0759ul c0759ul = this.a;
        JSONObject jSONObject = c0759ul != null ? c0759ul.a(nl, c0361el, i, 0).c : null;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    private void a(@NonNull C0809wl c0809wl, @NonNull C0759ul c0759ul, @NonNull View view, int i, @NonNull InterfaceC0535ll interfaceC0535ll) {
        ArrayList<View> arrayList = (ArrayList) c0809wl.a(view, i);
        if (arrayList.size() == 0) {
            interfaceC0535ll.a(c0759ul.a());
            return;
        }
        for (View view2 : arrayList) {
            C0759ul c0759ulB = c0809wl.b(c0759ul.a(), view2, i);
            if (c0759ulB != null) {
                c0759ul.a(c0759ulB);
                a(c0809wl, c0759ulB, view2, i + 1, interfaceC0535ll);
            }
        }
    }
}
