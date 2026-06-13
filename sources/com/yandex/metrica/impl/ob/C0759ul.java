package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.Zl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ul, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0759ul {

    @NonNull
    private final List<C0759ul> a = new ArrayList();

    @NonNull
    private final Zl b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ul$a */
    public static class a {
        public final int a;
        public final int b;

        @Nullable
        public final JSONObject c;

        public a(int i, int i2, @Nullable JSONObject jSONObject) {
            this.a = i;
            this.b = i2;
            this.c = jSONObject;
        }
    }

    public C0759ul(@NonNull Zl zl) {
        this.b = zl;
    }

    public void a(@NonNull C0759ul c0759ul) {
        this.a.add(c0759ul);
    }

    @NonNull
    public Zl a() {
        return this.b;
    }

    @NonNull
    public a a(@NonNull Nl nl, @NonNull C0361el c0361el, int i, int i2) {
        int length;
        JSONArray jSONArray;
        JSONObject jSONObject = new JSONObject();
        int i3 = i2 + 1;
        try {
            Zl.b bVarA = this.b.a(c0361el);
            boolean z = true;
            boolean z2 = nl.f || this.b.a();
            if (bVarA != null && nl.i) {
                z = false;
            }
            if (z2 && z) {
                jSONObject = this.b.a(nl, bVarA);
            }
            length = jSONObject.toString().getBytes().length + i;
            try {
                jSONArray = new JSONArray();
                jSONObject.put("ch", jSONArray);
                length += 8;
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            length = i;
        }
        if (length <= nl.n && i3 <= nl.m) {
            Iterator<C0759ul> it = this.a.iterator();
            while (it.hasNext()) {
                a aVarA = it.next().a(nl, c0361el, length + 1, i3);
                JSONObject jSONObject2 = aVarA.c;
                if (jSONObject2 != null) {
                    jSONArray.put(jSONObject2);
                }
                int i4 = aVarA.a;
                if (i4 == 0) {
                    break;
                }
                i3 += aVarA.b;
                length += i4;
            }
            return new a(length - i, i3 - i2, jSONObject);
        }
        return new a(0, 0, null);
    }
}
