package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.tp;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.TextView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class tp extends RecyclerView.ViewHolder {
    public MainActivity a;
    public TextView b;
    public View c;
    public View d;
    public a e;
    public a f;
    public a g;
    public xx2 h;

    public class a implements f8 {
        public View a;
        public BookCoverImageView b;
        public TextView c;
        public TextView d;
        public TextView e;
        public View f;
        public TextView g;
        public TextView h;
        public View i;

        public a(View view, BookCoverImageView bookCoverImageView, TextView textView, TextView textView2, TextView textView3, View view2, TextView textView4, TextView textView5, View view3) {
            this.a = view;
            this.b = bookCoverImageView;
            this.c = textView;
            this.d = textView2;
            this.e = textView3;
            this.f = view2;
            this.g = textView4;
            this.h = textView5;
            this.i = view3;
            textView5.setPaintFlags(textView5.getPaintFlags() | 16);
            if (ap.q()) {
                ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                cp cpVar = ap.g;
                layoutParams.height = cpVar == null ? 0 : cpVar.i();
            }
            mc mcVarB = qk3.b();
            this.c.setTextColor(mcVarB.A(tp.this.a));
            this.d.setTextColor(mcVarB.A(tp.this.a));
            this.e.setTextColor(mcVarB.S(tp.this.a));
            this.g.setTextColor(mcVarB.A(tp.this.a));
            this.g.setBackground(mcVarB.N0(tp.this.a));
            this.h.setTextColor(mcVarB.I1(tp.this.a));
            View view4 = this.i;
            if (view4 != null) {
                view4.setBackgroundColor(mcVarB.u0(tp.this.a));
            }
        }

        public static void a(final a aVar, ArrayList arrayList, int i, int i2, boolean z, pk0 pk0Var, String str) {
            StringBuilder sb;
            String str2;
            aVar.getClass();
            final jp jpVar = (jp) arrayList.get(i);
            aVar.c.setText(tf3.b(Integer.toString(i2)));
            aVar.b.setAudioBookCover(jpVar.isAudioBook());
            BookCoverImageView bookCoverImageView = aVar.b;
            if (jpVar.isAudioBook()) {
                sb = new StringBuilder();
                str2 = "کتاب صوتی ";
            } else {
                sb = new StringBuilder();
                str2 = "کتاب متنی ";
            }
            sb.append(str2);
            sb.append(jpVar.getTitle());
            bookCoverImageView.setContentDescription(sb.toString());
            aVar.b.z(ap.l(jpVar.isAudioBook(), jpVar.getCoverUri()), jpVar.isShowOverlay());
            aVar.d.setText(jpVar.getTitle());
            aVar.e.setText(jpVar.getAuthorsStringByType(1));
            if (z) {
                TextView textView = aVar.g;
                float currentPrice = jpVar.getCurrentPrice(tp.this.h.e());
                boolean zE = tp.this.h.e();
                String strA = tp.this.h.a();
                MainActivity mainActivity = tp.this.a;
                textView.setSpannableStringBuilder(tf3.e(currentPrice, zE, strA, mainActivity, mainActivity.getResources().getDimensionPixelSize(R.dimen.text_size_micro)));
                if (jpVar.getCurrentBeforeOffPrice(tp.this.h.e()) != 0.0f) {
                    aVar.h.setVisibility(0);
                    TextView textView2 = aVar.h;
                    float currentBeforeOffPrice = jpVar.getCurrentBeforeOffPrice(tp.this.h.e());
                    boolean zE2 = tp.this.h.e();
                    String strA2 = tp.this.h.a();
                    MainActivity mainActivity2 = tp.this.a;
                    textView2.setSpannableStringBuilder(tf3.e(currentBeforeOffPrice, zE2, strA2, mainActivity2, mainActivity2.getResources().getDimensionPixelSize(R.dimen.text_size_micro)));
                } else {
                    aVar.h.setVisibility(8);
                }
            } else if (!z) {
                aVar.g.setVisibility(8);
                aVar.h.setVisibility(8);
                ((LinearLayout.LayoutParams) aVar.e.getLayoutParams()).weight = 0.0f;
                ((LinearLayout.LayoutParams) aVar.e.getLayoutParams()).height = -2;
                aVar.f.setVisibility(8);
            }
            if (ma0.m(jpVar.getSticker())) {
                aVar.b.s();
            } else {
                aVar.b.setOffLabel(jpVar.getSticker());
            }
            aVar.a.setOnClickListener(new sp(aVar, arrayList, i, str, pk0Var));
            aVar.a.setOnLongClickListener(new View.OnLongClickListener() { // from class: rp
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    tp.a aVar2 = this.a;
                    jp jpVar2 = jpVar;
                    aVar2.getClass();
                    if (!wv2.m()) {
                        d.c(tp.this.a, R.string.network_error, null, null, null);
                        return false;
                    }
                    fs2 fs2Var = new fs2(jpVar2);
                    fs2Var.H2(jpVar2, false, -1);
                    fs2Var.show(tp.this.a.getSupportFragmentManager(), "RecommendationFeedbackBottomSheetFragmentTag");
                    return true;
                }
            });
        }

        @Override // defpackage.f8
        public final void J0() {
            this.b.setVisibility(0);
        }

        @Override // defpackage.f8
        public final void a0() {
            this.b.setVisibility(4);
        }
    }

    public tp(MainActivity mainActivity, View view) {
        int dimensionPixelSize;
        super(view);
        this.a = mainActivity;
        this.h = mainActivity.g;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        cp cpVar = ap.g;
        if (cpVar == null) {
            dimensionPixelSize = 0;
        } else {
            dimensionPixelSize = cpVar.d ? (cpVar.b - (cpVar.a.getResources().getDimensionPixelSize(R.dimen.new_large_padding) * 2)) / 2 : cpVar.b - (cpVar.a.getResources().getDimensionPixelSize(R.dimen.new_large_padding) * 2);
        }
        ((ViewGroup.MarginLayoutParams) layoutParams).width = dimensionPixelSize;
        this.b = (TextView) view.findViewById(R.id.rankedColumnTitle);
        this.c = view.findViewById(R.id.rankedColumnTitleDivider);
        this.d = view.findViewById(R.id.rankedColumnTitleWithLine);
        this.b.setTextColor(qk3.b().I1(mainActivity));
        this.c.setBackgroundColor(qk3.b().u0(mainActivity));
        this.e = new a(view.findViewById(R.id.rankedBook1), (BookCoverImageView) view.findViewById(R.id.rank1Cover), (TextView) view.findViewById(R.id.rank1Rank), (TextView) view.findViewById(R.id.rank1Title), (TextView) view.findViewById(R.id.rank1Author), view.findViewById(R.id.rank1PricePanel), (TextView) view.findViewById(R.id.rank1Price), (TextView) view.findViewById(R.id.rank1BeforeOffPrice), null);
        this.f = new a(view.findViewById(R.id.rankedBook2), (BookCoverImageView) view.findViewById(R.id.rank2Cover), (TextView) view.findViewById(R.id.rank2Rank), (TextView) view.findViewById(R.id.rank2Title), (TextView) view.findViewById(R.id.rank2Author), view.findViewById(R.id.rank2PricePanel), (TextView) view.findViewById(R.id.rank2Price), (TextView) view.findViewById(R.id.rank2BeforeOffPrice), view.findViewById(R.id.rankedBook2Divider));
        this.g = new a(view.findViewById(R.id.rankedBook3), (BookCoverImageView) view.findViewById(R.id.rank3Cover), (TextView) view.findViewById(R.id.rank3Rank), (TextView) view.findViewById(R.id.rank3Title), (TextView) view.findViewById(R.id.rank3Author), view.findViewById(R.id.rank3PricePanel), (TextView) view.findViewById(R.id.rank3Price), (TextView) view.findViewById(R.id.rank3BeforeOffPrice), view.findViewById(R.id.rankedBook3Divider));
    }
}
