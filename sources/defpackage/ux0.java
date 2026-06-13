package defpackage;

import androidx.annotation.Nullable;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public final class ux0 {
    public boolean a;
    public int b;
    public Map<String, Map<String, a>> c;
    public boolean d;
    public xw0 e;
    public boolean f;
    public boolean g;
    public String h;
    public JSONArray i;

    @Nullable
    public String j;

    @Nullable
    public String k;

    @Nullable
    public String l;

    public static class a {
        public String a;
        public String b;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    public ux0(boolean z, int i, Map map, boolean z2, xw0 xw0Var, boolean z3, boolean z4, JSONArray jSONArray, String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.a = z;
        this.c = map;
        this.e = xw0Var;
        this.b = i;
        this.d = z2;
        this.f = z3;
        this.g = z4;
        this.i = jSONArray;
        this.h = str;
        this.j = str2;
        this.k = str3;
        this.l = str4;
    }
}
