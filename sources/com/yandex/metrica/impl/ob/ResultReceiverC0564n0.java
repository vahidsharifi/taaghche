package com.yandex.metrica.impl.ob;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ParcelCreator"})
public class ResultReceiverC0564n0 extends ResultReceiver {
    public static final /* synthetic */ int b = 0;

    @NonNull
    private final a a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n0$a */
    public interface a {
        void a(int i, @NonNull Bundle bundle);
    }

    public ResultReceiverC0564n0(Handler handler, @NonNull a aVar) {
        super(handler);
        this.a = aVar;
    }

    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.setClassLoader(Ll.class.getClassLoader());
        this.a.a(i, bundle);
    }
}
