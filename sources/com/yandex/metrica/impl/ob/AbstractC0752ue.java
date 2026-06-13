package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ue, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0752ue {
    private static final Be e = new Be("UNDEFINED_", null);
    public final String a;
    public final SharedPreferences b;
    private final Map<String, Object> c = new HashMap();
    private boolean d = false;

    public AbstractC0752ue(Context context, String str) {
        this.a = str;
        this.b = a(context);
        new Be(e.b(), str);
    }

    private SharedPreferences a(Context context) {
        return C0439i.a(context, d());
    }

    public void b() {
        synchronized (this) {
            a();
            this.c.clear();
            this.d = false;
        }
    }

    public String c() {
        return this.a;
    }

    public abstract String d();

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends AbstractC0752ue> T e() {
        synchronized (this) {
            this.d = true;
            this.c.clear();
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends AbstractC0752ue> T a(String str, Object obj) {
        synchronized (this) {
            if (obj != null) {
                this.c.put(str, obj);
            }
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends AbstractC0752ue> T a(String str) {
        synchronized (this) {
            this.c.put(str, this);
        }
        return this;
    }

    private void a() {
        SharedPreferences.Editor editorEdit = this.b.edit();
        if (this.d) {
            editorEdit.clear();
            editorEdit.apply();
            return;
        }
        for (Map.Entry<String, Object> entry : this.c.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value == this) {
                editorEdit.remove(key);
            } else if (value instanceof String) {
                editorEdit.putString(key, (String) value);
            } else if (value instanceof Long) {
                editorEdit.putLong(key, ((Long) value).longValue());
            } else if (value instanceof Integer) {
                editorEdit.putInt(key, ((Integer) value).intValue());
            } else if (value instanceof Boolean) {
                editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
            } else if (value != null) {
                throw new UnsupportedOperationException();
            }
        }
        editorEdit.apply();
    }
}
