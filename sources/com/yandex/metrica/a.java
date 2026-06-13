package com.yandex.metrica;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.ReporterConfig;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends ReporterConfig {

    @Nullable
    public final Integer a;

    @Nullable
    public final Integer b;
    public final Map<String, String> c;

    /* JADX INFO: renamed from: com.yandex.metrica.a$a, reason: collision with other inner class name */
    public static class C0115a {
        public ReporterConfig.Builder a;
        public Integer b;
        public Integer c;
        public LinkedHashMap<String, String> d = new LinkedHashMap<>();

        public C0115a(String str) {
            this.a = ReporterConfig.newConfigBuilder(str);
        }
    }

    public a(@NonNull C0115a c0115a) {
        super(c0115a.a);
        this.b = c0115a.b;
        this.a = c0115a.c;
        LinkedHashMap<String, String> linkedHashMap = c0115a.d;
        this.c = linkedHashMap == null ? null : Collections.unmodifiableMap(linkedHashMap);
    }

    public a(ReporterConfig reporterConfig) {
        super(reporterConfig);
        if (reporterConfig instanceof a) {
            a aVar = (a) reporterConfig;
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }
}
