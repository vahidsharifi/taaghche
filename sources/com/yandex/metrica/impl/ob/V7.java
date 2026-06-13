package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class V7 implements M7<File> {

    @NonNull
    private final Context a;

    @Nullable
    private final File b;

    @NonNull
    private final J9 c;

    @NonNull
    private final L0 d;

    @NonNull
    private final Q7 e;

    @NonNull
    private final N7<String> f;

    @NonNull
    private final InterfaceExecutorC0786vn g;

    public static class a implements Xm<File> {
        @Override // com.yandex.metrica.impl.ob.Xm
        public void b(@NonNull File file) {
            file.delete();
        }
    }

    public static class b implements Xm<String> {

        @NonNull
        private final N7<String> a;

        public b(@NonNull N7<String> n7) {
            this.a = n7;
        }

        @Override // com.yandex.metrica.impl.ob.Xm
        public void b(@NonNull String str) {
            String str2 = str;
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            this.a.b(str2);
        }
    }

    public static class c implements Xm<String> {

        @NonNull
        private final N7<String> a;

        public c(@NonNull N7<String> n7) {
            this.a = n7;
        }

        @Override // com.yandex.metrica.impl.ob.Xm
        public void b(@NonNull String str) {
            String str2 = str;
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            this.a.a(str2);
        }
    }

    @VisibleForTesting
    public V7(@NonNull Context context, @NonNull L0 l0, @NonNull Q7 q7, @NonNull N7<String> n7, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull J9 j9) {
        this.a = context;
        this.d = l0;
        this.b = l0.b(context);
        this.e = q7;
        this.f = n7;
        this.g = interfaceExecutorC0786vn;
        this.c = j9;
    }

    @Override // com.yandex.metrica.impl.ob.M7
    public void a(@NonNull File file) {
        b bVar = new b(this.f);
        ((C0761un) this.g).execute(new RunnableC0270b7(file, this.e, new a(), bVar));
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private void a2(@Nullable File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists()) {
            fileArrListFiles = new File[0];
        } else {
            fileArrListFiles = file.listFiles(new U7(this));
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
        }
        for (File file2 : fileArrListFiles) {
            ((C0761un) this.g).execute(new RunnableC0270b7(file2, this.e, new a(), new c(this.f)));
        }
    }

    @Override // com.yandex.metrica.impl.ob.M7
    public synchronized void a() {
        File fileB;
        if (U2.a(21) && (fileB = this.d.b(this.a.getFilesDir(), "YandexMetricaNativeCrashes")) != null) {
            if (this.c.o()) {
                if (fileB.exists()) {
                    try {
                        fileB.delete();
                    } catch (Throwable unused) {
                    }
                }
            } else {
                a2(fileB);
                this.c.p();
            }
        }
        a2(this.b);
    }
}
