package defpackage;

import androidx.core.location.LocationManagerCompat;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.viewholder.QuoteViewHolder;
import ir.mservices.presentation.views.MyEllipsizeTextView;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wu1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wu1(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                LocationManagerCompat.m mVar = (LocationManagerCompat.m) this.b;
                if (mVar.b == ((Executor) this.c)) {
                    mVar.a.onStarted();
                    break;
                }
                break;
            case 1:
                ((AudioRendererEventListener.EventDispatcher) this.b).lambda$disabled$6((DecoderCounters) this.c);
                break;
            case 2:
                QuoteViewHolder quoteViewHolder = (QuoteViewHolder) this.b;
                eo2 eo2Var = (eo2) this.c;
                if (quoteViewHolder.d != 4) {
                    MyEllipsizeTextView myEllipsizeTextView = quoteViewHolder.quoteBodyText;
                    if (myEllipsizeTextView.getText().toString().endsWith(myEllipsizeTextView.g)) {
                        eo2Var.isExpanded = true;
                        quoteViewHolder.c(true);
                    }
                } else {
                    String str = quoteViewHolder.z ? "Audio" : "Text";
                    int i = eo2Var.bookId;
                    int i2 = quoteViewHolder.s.g.d().id;
                    xm xmVar = da.e;
                    if (xmVar != null) {
                        xmVar.c("bd_click_quotes", xmVar.d(i, i2, str));
                    }
                    ((MainActivity) quoteViewHolder.c).R0(eo2Var);
                }
                break;
            default:
                ((rm2) this.b).b.d.d(new mb0((d92) this.c, false));
                break;
        }
    }
}
