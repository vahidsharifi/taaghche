package com.yandex.metrica.impl.ob;

import android.annotation.SuppressLint;
import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"UseSparseArrays"})
class Qk implements InterfaceC0387fm {

    @NonNull
    private final W0 a;

    @NonNull
    private final Dl b;

    @NonNull
    private final Rm c;
    private Map<Long, Long> d;

    public Qk() {
        this(Rh.a(), new Dl(), new Qm());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0387fm
    public synchronized void a(@NonNull Activity activity, long j) {
        this.d.put(Long.valueOf(j), Long.valueOf(this.c.a()));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0387fm
    public void a(@NonNull Activity activity, boolean z) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0337dm
    public void a(@NonNull Throwable th, @NonNull C0362em c0362em) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0337dm
    public boolean a(@NonNull Ll ll) {
        return false;
    }

    @VisibleForTesting
    public Qk(@NonNull W0 w0, @NonNull Dl dl, @NonNull Rm rm) {
        this.d = new HashMap();
        this.a = w0;
        this.b = dl;
        this.c = rm;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0337dm
    public synchronized void a(long j, @NonNull Activity activity, @NonNull Jl jl, @NonNull List<Zl> list, @NonNull Ll ll, @NonNull C0386fl c0386fl) {
        long jA = this.c.a();
        Long l = this.d.get(Long.valueOf(j));
        if (l != null) {
            this.d.remove(Long.valueOf(j));
            W0 w0 = this.a;
            Dl dl = this.b;
            long jLongValue = jA - l.longValue();
            dl.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("time_millis", jLongValue);
            } catch (Throwable unused) {
            }
            w0.reportEvent("ui_parsing_time", jSONObject.toString());
        } else {
            this.a.reportError("ui_parsing_diagnostics", new IllegalStateException("Unexpected situation: no start time"));
        }
    }
}
