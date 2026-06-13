package ir.taaghche.player.base.fragment;

import android.app.Application;
import com.google.android.exoplayer2.util.MimeTypes;
import defpackage.ch2;
import defpackage.kb;

/* JADX INFO: loaded from: classes3.dex */
public class PlayerBaseFragmentViewModel extends ch2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerBaseFragmentViewModel(Application application) {
        super(application);
        kb.f(application, MimeTypes.BASE_TYPE_APPLICATION);
    }
}
