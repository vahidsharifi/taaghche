package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.res.Configuration;
import android.os.LocaleList;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.p1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0615p1 {
    private static volatile C0615p1 c;
    private static final Object d = new Object();

    @NonNull
    private List<String> a;

    @NonNull
    private final List<a> b = new ArrayList();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.p1$a */
    public interface a {
        void a();
    }

    @VisibleForTesting
    public C0615p1(Context context) {
        synchronized (this) {
            this.a = a(context.getResources().getConfiguration());
        }
    }

    public static C0615p1 a(@NonNull Context context) {
        if (c == null) {
            synchronized (d) {
                if (c == null) {
                    c = new C0615p1(context.getApplicationContext());
                }
            }
        }
        return c;
    }

    public void b(@NonNull Configuration configuration) {
        ArrayList arrayList;
        synchronized (this) {
            this.a = a(configuration);
            arrayList = new ArrayList(this.b);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a();
        }
    }

    @NonNull
    public List<String> a() {
        return this.a;
    }

    public synchronized void a(@NonNull a aVar) {
        this.b.add(aVar);
    }

    private List<String> a(@NonNull Configuration configuration) {
        if (U2.a(24)) {
            ArrayList arrayList = new ArrayList();
            LocaleList locales = configuration.getLocales();
            if (locales != null) {
                int size = locales.size();
                for (int i = 0; i < size; i++) {
                    Locale locale = locales.get(i);
                    if (locale != null) {
                        String strA = C0265b2.a(locale);
                        defpackage.kb.e(strA, "PhoneUtils.normalizedLocale(it)");
                        arrayList.add(strA);
                    }
                }
            }
            return arrayList;
        }
        return Collections.singletonList(C0265b2.a(configuration.locale));
    }
}
