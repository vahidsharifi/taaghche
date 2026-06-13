package com.yandex.metrica.impl.ob;

import androidx.annotation.RequiresApi;
import com.yandex.metrica.impl.ac.CrashpadServiceHelper;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(21)
public class RunnableC0572n8 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        CrashpadServiceHelper.deleteCompletedReports();
    }
}
