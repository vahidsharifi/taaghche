package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.R;
import ir.mservices.mybook.adapters.classicBox.BooksBoxRecyclerHolder;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.TextView;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class vp extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public MainActivity a;
    public qm b;
    public pk0 c;
    public String d;
    public String e;

    public vp(MainActivity mainActivity, qm qmVar) {
        this.a = mainActivity;
        b(qmVar, null, false, this.d, this.e);
    }

    public final void b(qm qmVar, pk0 pk0Var, boolean z, String str, String str2) {
        if (pk0Var == null) {
            pk0Var = new pk0();
        }
        this.c = pk0Var;
        if (str == null) {
            str = "";
        }
        this.d = str;
        if (str2 == null) {
            str2 = "";
        }
        this.e = str2;
        if (qmVar == null) {
            qmVar = new qm();
        }
        this.b = qmVar;
        if (z) {
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        qm qmVar = this.b;
        if (qmVar == null) {
            return 0;
        }
        return qmVar.getBooks().length;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        StringBuilder sb;
        String str;
        final BooksBoxRecyclerHolder booksBoxRecyclerHolder = (BooksBoxRecyclerHolder) viewHolder;
        if (this.b.getBooks().length > i) {
            final qm qmVar = this.b;
            final pk0 pk0Var = this.c;
            booksBoxRecyclerHolder.getClass();
            final jp jpVar = qmVar.getBooks()[i];
            if (qmVar.hasTextbook && jpVar.isAudioBook()) {
                ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) booksBoxRecyclerHolder.b.getLayoutParams())).topMargin = ap.c() - ap.d();
            } else {
                ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) booksBoxRecyclerHolder.b.getLayoutParams())).topMargin = 0;
            }
            booksBoxRecyclerHolder.cover.setAudioBookCover(jpVar.isAudioBook());
            BookCoverImageView bookCoverImageView = booksBoxRecyclerHolder.cover;
            if (jpVar.isAudioBook()) {
                sb = new StringBuilder();
                str = "کتاب صوتی ";
            } else {
                sb = new StringBuilder();
                str = "کتاب متنی ";
            }
            sb.append(str);
            sb.append(jpVar.getTitle());
            bookCoverImageView.setContentDescription(sb.toString());
            booksBoxRecyclerHolder.cover.z(ap.l(jpVar.isAudioBook(), jpVar.getCoverUri()), jpVar.isShowOverlay());
            if (booksBoxRecyclerHolder.d) {
                booksBoxRecyclerHolder.title.setText(jpVar.getTitle());
                booksBoxRecyclerHolder.author.setText(jpVar.getAuthorsStringByType(1));
            }
            if (booksBoxRecyclerHolder.c) {
                TextView textView = booksBoxRecyclerHolder.price;
                float currentPrice = jpVar.getCurrentPrice(booksBoxRecyclerHolder.e.e());
                boolean zE = booksBoxRecyclerHolder.e.e();
                String strA = booksBoxRecyclerHolder.e.a();
                MainActivity mainActivity = booksBoxRecyclerHolder.a;
                textView.setSpannableStringBuilder(tf3.e(currentPrice, zE, strA, mainActivity, mainActivity.getResources().getDimensionPixelSize(R.dimen.text_size_micro)));
                if (jpVar.getCurrentBeforeOffPrice(booksBoxRecyclerHolder.e.e()) != 0.0f) {
                    booksBoxRecyclerHolder.beforeOffPrice.setVisibility(0);
                    TextView textView2 = booksBoxRecyclerHolder.beforeOffPrice;
                    float currentBeforeOffPrice = jpVar.getCurrentBeforeOffPrice(booksBoxRecyclerHolder.e.e());
                    boolean zE2 = booksBoxRecyclerHolder.e.e();
                    String strA2 = booksBoxRecyclerHolder.e.a();
                    MainActivity mainActivity2 = booksBoxRecyclerHolder.a;
                    textView2.setSpannableStringBuilder(tf3.e(currentBeforeOffPrice, zE2, strA2, mainActivity2, mainActivity2.getResources().getDimensionPixelSize(R.dimen.text_size_micro)));
                } else {
                    booksBoxRecyclerHolder.beforeOffPrice.setVisibility(8);
                }
            }
            if (ma0.m(jpVar.getSticker())) {
                booksBoxRecyclerHolder.cover.s();
            } else {
                booksBoxRecyclerHolder.cover.setOffLabel(jpVar.getSticker());
            }
            booksBoxRecyclerHolder.b.setOnClickListener(new View.OnClickListener() { // from class: yp
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BooksBoxRecyclerHolder booksBoxRecyclerHolder2 = booksBoxRecyclerHolder;
                    qm qmVar2 = qmVar;
                    int i2 = i;
                    pk0 pk0Var2 = pk0Var;
                    int i3 = BooksBoxRecyclerHolder.g;
                    booksBoxRecyclerHolder2.a(qmVar2, i2);
                    booksBoxRecyclerHolder2.a.L0(new ArrayList(Arrays.asList(qmVar2.getBooks())), i2, pk0Var2);
                }
            });
            booksBoxRecyclerHolder.cover.setOnClickListener(new View.OnClickListener() { // from class: zp
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BooksBoxRecyclerHolder booksBoxRecyclerHolder2 = booksBoxRecyclerHolder;
                    qm qmVar2 = qmVar;
                    int i2 = i;
                    pk0 pk0Var2 = pk0Var;
                    int i3 = BooksBoxRecyclerHolder.g;
                    booksBoxRecyclerHolder2.a(qmVar2, i2);
                    booksBoxRecyclerHolder2.a.L0(new ArrayList(Arrays.asList(qmVar2.getBooks())), i2, pk0Var2);
                }
            });
            booksBoxRecyclerHolder.cover.setOnLongClickListener(new View.OnLongClickListener() { // from class: aq
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    BooksBoxRecyclerHolder booksBoxRecyclerHolder2 = booksBoxRecyclerHolder;
                    jp jpVar2 = jpVar;
                    int i2 = BooksBoxRecyclerHolder.g;
                    booksBoxRecyclerHolder2.getClass();
                    if (!wv2.m()) {
                        d.c(booksBoxRecyclerHolder2.a, R.string.network_error, null, null, null);
                        return false;
                    }
                    fs2 fs2Var = new fs2(jpVar2);
                    fs2Var.H2(jpVar2, false, -1);
                    fs2Var.show(booksBoxRecyclerHolder2.a.getSupportFragmentManager(), "RecommendationFeedbackBottomSheetFragmentTag");
                    return true;
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewInflate = LayoutInflater.from(this.a).inflate(R.layout.item_cover_with_title, viewGroup, false);
        MainActivity mainActivity = this.a;
        qm qmVar = this.b;
        return new BooksBoxRecyclerHolder(mainActivity, viewInflate, qmVar.showPrice, qmVar.showTitle, this.d);
    }
}
