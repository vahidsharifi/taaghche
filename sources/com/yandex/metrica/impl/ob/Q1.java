package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.util.SparseArray;
import com.yandex.metrica.YandexMetrica;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Q1 {

    public interface a {
        void a(Context context);
    }

    public abstract int a(C0827xe c0827xe);

    public abstract SparseArray<a> a();

    public synchronized void a(Context context) {
        C0827xe c0827xe = new C0827xe(context);
        int iA = a(c0827xe);
        int libraryApiLevel = YandexMetrica.getLibraryApiLevel();
        if (iA != libraryApiLevel) {
            if (iA > 0 && iA < libraryApiLevel) {
                SparseArray<a> sparseArrayA = a();
                while (true) {
                    iA++;
                    if (iA > libraryApiLevel) {
                        break;
                    }
                    a aVar = sparseArrayA.get(iA);
                    if (aVar != null) {
                        aVar.a(context);
                    }
                }
            }
            a(c0827xe, libraryApiLevel);
            c0827xe.b();
        }
    }

    public abstract void a(C0827xe c0827xe, int i);
}
