package ir.mservices.mybook.core;

import android.os.Bundle;
import defpackage.p62;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.fragments.SendGiftFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements p62.d<Bundle> {
    public final /* synthetic */ MainActivity.g a;

    public a(MainActivity.g gVar) {
        this.a = gVar;
    }

    @Override // p62.d
    public final void b(Bundle bundle) {
        Bundle bundle2 = bundle;
        if (bundle2 != null) {
            SendGiftFragment.x2(this.a.c.serialize(bundle2)).show(MainActivity.this.getSupportFragmentManager(), (String) null);
        }
    }
}
