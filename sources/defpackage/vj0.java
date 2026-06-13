package defpackage;

import androidx.viewbinding.ViewBinding;
import defpackage.dk;
import ir.mservices.mybook.readingtime.viewmodel.ReadingDeskViewModel;

/* JADX INFO: loaded from: classes2.dex */
public final class vj0 extends qk<jp> {
    public static final /* synthetic */ int e = 0;
    public final ViewBinding b;
    public final ReadingDeskViewModel c;
    public final dk.a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj0(ViewBinding viewBinding, ReadingDeskViewModel readingDeskViewModel, dk.a aVar) {
        super(viewBinding, aVar);
        kb.f(readingDeskViewModel, "viewModel");
        kb.f(aVar, "onClick");
        this.b = viewBinding;
        this.c = readingDeskViewModel;
        this.d = aVar;
    }
}
