package ir.mservices.mybook.adapters.classicBox;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.ap;
import defpackage.f8;
import defpackage.hy;
import defpackage.jp;
import defpackage.mc;
import defpackage.qk3;
import defpackage.qm;
import defpackage.t81;
import defpackage.xx2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.BookCoverImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class BooksBoxRecyclerHolder extends RecyclerView.ViewHolder implements f8 {
    public static final /* synthetic */ int g = 0;
    public final MainActivity a;

    @Optional
    @InjectView(R.id.classicBookAuthor)
    public TextView author;
    public final View b;

    @Optional
    @InjectView(R.id.classicBookBeforeOffPrice)
    public ir.mservices.presentation.TextView beforeOffPrice;
    public final boolean c;

    @Optional
    @InjectView(R.id.classicBookCover)
    public BookCoverImageView cover;
    public final boolean d;
    public final xx2 e;
    public String f;

    @Optional
    @InjectView(R.id.classicBookPrice)
    public ir.mservices.presentation.TextView price;

    @Optional
    @InjectView(R.id.classicBookTitle)
    public TextView title;

    public BooksBoxRecyclerHolder(MainActivity mainActivity, View view, boolean z, boolean z2, String str) {
        super(view);
        ButterKnife.inject(this, view);
        this.b = view;
        this.a = mainActivity;
        this.f = str;
        this.e = mainActivity.g;
        this.cover.setLongClickable(true);
        ir.mservices.presentation.TextView textView = this.beforeOffPrice;
        textView.setPaintFlags(textView.getPaintFlags() | 16);
        mc mcVarB = qk3.b();
        this.title.setTextColor(mcVarB.A(mainActivity));
        this.author.setTextColor(mcVarB.S(mainActivity));
        this.price.setTextColor(mcVarB.A(mainActivity));
        this.price.setBackground(mcVarB.N0(mainActivity));
        this.beforeOffPrice.setTextColor(mcVarB.I1(mainActivity));
        this.c = z;
        if (z) {
            this.price.setVisibility(0);
            this.beforeOffPrice.setVisibility(0);
        } else {
            this.price.setVisibility(8);
            this.beforeOffPrice.setVisibility(8);
        }
        this.d = z2;
        if (z2) {
            this.title.setVisibility(0);
            this.author.setVisibility(0);
        } else {
            this.title.setVisibility(8);
            this.author.setVisibility(8);
        }
        view.getLayoutParams().width = (int) ((mainActivity.getResources().getDimension(R.dimen.new_small_padding) * 2.0f) + ap.d());
        this.cover.getLayoutParams().width = ap.d();
    }

    @Override // defpackage.f8
    public final void J0() {
        this.cover.setVisibility(0);
    }

    public final void a(qm qmVar, int i) {
        jp jpVar = (jp) Arrays.asList(qmVar.getBooks()).get(i);
        String str = jpVar.isAudioBook() ? "Audio" : jpVar.getHasPhysicalEdition() ? "Text physical" : "Text";
        ArrayList arrayList = new ArrayList();
        Iterator<hy> it = jpVar.getCategories().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().title);
        }
        t81.t(String.valueOf(jpVar.getId()), jpVar.getTitle(), arrayList, jpVar.getPublisher(), jpVar.getPrice(), str, this.f, String.valueOf(this.a.e.d().id));
    }

    @Override // defpackage.f8
    public final void a0() {
        this.cover.setVisibility(4);
    }
}
