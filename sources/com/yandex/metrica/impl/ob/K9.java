package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public abstract class K9 {
    private final A8 a;
    private final String b;

    public K9(A8 a8) {
        this(a8, null);
    }

    public long a(String str, long j) {
        return this.a.a(str, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends K9> T b(String str, String str2) {
        synchronized (this) {
            this.a.a(str, str2);
        }
        return this;
    }

    public boolean c(@NonNull String str) {
        return this.a.a(str);
    }

    public Be d(String str) {
        return new Be(str, this.b);
    }

    @Nullable
    public String e(@NonNull String str) {
        return this.a.b(str, (String) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends K9> T f(String str) {
        synchronized (this) {
            this.a.b(str);
        }
        return this;
    }

    public K9(A8 a8, String str) {
        this.a = a8;
        this.b = str;
    }

    public int a(@NonNull String str, int i) {
        return this.a.a(str, i);
    }

    @NonNull
    public Set<String> e() {
        return this.a.a();
    }

    @Nullable
    public String a(@NonNull String str, @Nullable String str2) {
        return this.a.b(str, str2);
    }

    public boolean a(String str, boolean z) {
        return this.a.b(str, z);
    }

    public void d() {
        synchronized (this) {
            this.a.b();
        }
    }

    @Nullable
    public List<String> a(@NonNull String str, @Nullable List<String> list) {
        String[] strArr = list == null ? null : (String[]) list.toArray(new String[list.size()]);
        String strB = this.a.b(str, (String) null);
        if (!TextUtils.isEmpty(strB)) {
            try {
                JSONArray jSONArray = new JSONArray(strB);
                strArr = new String[jSONArray.length()];
                for (int i = 0; i < jSONArray.length(); i++) {
                    strArr[i] = jSONArray.optString(i);
                }
            } catch (Throwable unused) {
            }
        }
        if (strArr == null) {
            return null;
        }
        return Arrays.asList(strArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends K9> T b(String str, long j) {
        synchronized (this) {
            this.a.b(str, j);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public <T extends K9> T b(String str, int i) {
        synchronized (this) {
            this.a.b(str, i);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends K9> T b(String str, boolean z) {
        synchronized (this) {
            this.a.a(str, z);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends K9> T b(String str, List<String> list) {
        String string;
        String[] strArr = (String[]) list.toArray(new String[list.size()]);
        try {
            JSONArray jSONArray = new JSONArray();
            for (String str2 : strArr) {
                jSONArray.put(str2);
            }
            string = jSONArray.toString();
        } catch (Throwable unused) {
            string = null;
        }
        this.a.a(str, string);
        return this;
    }
}
