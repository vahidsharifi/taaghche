package com.yandex.metrica.impl.ob;

import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class M {

    @NonNull
    private final InterfaceExecutorC0786vn a;

    @Nullable
    private volatile b b;
    private final List<c> c = new ArrayList();
    private final Xm<Intent> d;

    public class a implements Xm<Intent> {
        public a() {
        }

        @Override // com.yandex.metrica.impl.ob.Xm
        public void b(@Nullable Intent intent) {
            Intent intent2 = intent;
            b bVar = M.this.b;
            b.a aVar = bVar == null ? null : bVar.b;
            b bVarA = M.this.a(intent2);
            M.this.b = bVarA;
            if (aVar != bVarA.b) {
                ((C0761un) M.this.a).execute(new L(this, bVarA));
            }
        }
    }

    public static class b {

        @Nullable
        public final Integer a;

        @NonNull
        public final a b;

        public enum a {
            UNKNOWN(-1),
            NONE(0),
            USB(1),
            WIRELESS(2),
            AC(3);

            private final int a;

            a(int i) {
                this.a = i;
            }

            public int a() {
                return this.a;
            }

            public static a a(Integer num) {
                if (num != null) {
                    a[] aVarArrValues = values();
                    for (int i = 0; i < 5; i++) {
                        a aVar = aVarArrValues[i];
                        if (aVar.a == num.intValue()) {
                            return aVar;
                        }
                    }
                }
                return UNKNOWN;
            }
        }

        public b(@Nullable Integer num, @NonNull a aVar) {
            this.a = num;
            this.b = aVar;
        }
    }

    public interface c {
        void a(@NonNull b.a aVar);
    }

    public M(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull K k) {
        a aVar = new a();
        this.d = aVar;
        this.a = interfaceExecutorC0786vn;
        this.b = a(k.c(aVar));
    }

    @NonNull
    public b.a b() {
        b bVar = this.b;
        return bVar == null ? b.a.UNKNOWN : bVar.b;
    }

    @Nullable
    public Integer a() {
        b bVar = this.b;
        if (bVar == null) {
            return null;
        }
        return bVar.a;
    }

    public synchronized void a(@NonNull c cVar) {
        this.c.add(cVar);
        ((C0276bd) cVar).a(b());
    }

    public static void a(M m, b.a aVar) {
        synchronized (m) {
            Iterator<c> it = m.c.iterator();
            while (it.hasNext()) {
                it.next().a(aVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public b a(@Nullable Intent intent) {
        b.a aVar = b.a.UNKNOWN;
        Integer numValueOf = null;
        if (intent != null) {
            int intExtra = intent.getIntExtra(FirebaseAnalytics.Param.LEVEL, -1);
            int intExtra2 = intent.getIntExtra("scale", -1);
            if (intExtra > 0 && intExtra2 > 0) {
                numValueOf = Integer.valueOf((intExtra * 100) / intExtra2);
            }
            int intExtra3 = intent.getIntExtra("plugged", -1);
            aVar = b.a.NONE;
            if (intExtra3 == 1) {
                aVar = b.a.AC;
            } else if (intExtra3 == 2) {
                aVar = b.a.USB;
            } else if (intExtra3 == 4) {
                aVar = b.a.WIRELESS;
            }
        }
        return new b(numValueOf, aVar);
    }
}
