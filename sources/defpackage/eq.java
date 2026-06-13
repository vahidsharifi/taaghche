package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.eq;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.TextView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class eq extends RecyclerView.ViewHolder {
    public final MainActivity a;
    public final a b;
    public final a c;
    public final xx2 d;

    public class a implements f8 {
        public View a;
        public BookCoverImageView b;
        public TextView c;
        public TextView d;

        public a(View view, BookCoverImageView bookCoverImageView, TextView textView, TextView textView2) {
            this.a = view;
            this.b = bookCoverImageView;
            this.c = textView;
            this.d = textView2;
            textView2.setPaintFlags(textView2.getPaintFlags() | 16);
            this.b.setElevation(qk2.c(5.0f, eq.this.a));
            mc mcVarB = qk3.b();
            TextView textView3 = this.c;
            textView3.setTextColor(mcVarB.A(textView3.getContext()));
            TextView textView4 = this.c;
            textView4.setBackground(mcVarB.N0(textView4.getContext()));
            this.d.setTextColor(mcVarB.I1(this.c.getContext()));
        }

        public static void a(final a aVar, final ArrayList arrayList, final int i, boolean z, boolean z2, final pk0 pk0Var, final String str) {
            StringBuilder sb;
            String str2;
            aVar.getClass();
            final jp jpVar = (jp) arrayList.get(i);
            aVar.b.setAudioBookCover(jpVar.isAudioBook());
            aVar.b.z(ap.l(jpVar.isAudioBook(), jpVar.getCoverUri()), jpVar.isShowOverlay());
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
            if (z) {
                TextView textView = aVar.c;
                float currentPrice = jpVar.getCurrentPrice(eq.this.d.e());
                boolean zE = eq.this.d.e();
                String strA = eq.this.d.a();
                MainActivity mainActivity = eq.this.a;
                textView.setSpannableStringBuilder(tf3.e(currentPrice, zE, strA, mainActivity, mainActivity.getResources().getDimensionPixelSize(R.dimen.text_size_micro)));
                aVar.c.setVisibility(0);
                if (jpVar.getCurrentBeforeOffPrice(eq.this.d.e()) != 0.0f) {
                    aVar.d.setVisibility(0);
                    TextView textView2 = aVar.d;
                    float currentBeforeOffPrice = jpVar.getCurrentBeforeOffPrice(eq.this.d.e());
                    boolean zE2 = eq.this.d.e();
                    String strA2 = eq.this.d.a();
                    MainActivity mainActivity2 = eq.this.a;
                    textView2.setSpannableStringBuilder(tf3.e(currentBeforeOffPrice, zE2, strA2, mainActivity2, mainActivity2.getResources().getDimensionPixelSize(R.dimen.text_size_micro)));
                } else if (z2) {
                    aVar.d.setVisibility(4);
                } else {
                    aVar.d.setVisibility(8);
                }
            } else {
                aVar.c.setVisibility(8);
                aVar.d.setVisibility(8);
            }
            if (ma0.m(jpVar.getSticker())) {
                aVar.b.s();
            } else {
                aVar.b.setOffLabel(jpVar.getSticker());
            }
            aVar.a.setOnClickListener(new View.OnClickListener() { // from class: cq
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    eq.a aVar2 = this.a;
                    ArrayList arrayList2 = arrayList;
                    int i2 = i;
                    String str3 = str;
                    pk0 pk0Var2 = pk0Var;
                    aVar2.getClass();
                    jp jpVar2 = (jp) arrayList2.get(i2);
                    String str4 = jpVar2.isAudioBook() ? "Audio" : jpVar2.getHasPhysicalEdition() ? "Text physical" : "Text";
                    ArrayList arrayList3 = new ArrayList();
                    Iterator<hy> it = jpVar2.getCategories().iterator();
                    while (it.hasNext()) {
                        arrayList3.add(it.next().title);
                    }
                    t81.t(String.valueOf(jpVar2.getId()), jpVar2.getTitle(), arrayList3, jpVar2.getPublisher(), jpVar2.getPrice(), str4, str3, String.valueOf(eq.this.a.e.d().id));
                    eq.this.a.L0(arrayList2, i2, pk0Var2);
                }
            });
            aVar.a.setOnLongClickListener(new View.OnLongClickListener() { // from class: dq
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    eq.a aVar2 = this.a;
                    jp jpVar2 = jpVar;
                    aVar2.getClass();
                    if (!wv2.m()) {
                        d.c(eq.this.a, R.string.network_error, null, null, null);
                        return false;
                    }
                    fs2 fs2Var = new fs2(jpVar2);
                    fs2Var.H2(jpVar2, false, -1);
                    fs2Var.show(eq.this.a.getSupportFragmentManager(), "RecommendationFeedbackBottomSheetFragmentTag");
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

    public eq(MainActivity mainActivity, View view) {
        int dimensionPixelSize;
        super(view);
        this.a = mainActivity;
        this.d = mainActivity.g;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        cp cpVar = ap.g;
        if (cpVar == null) {
            dimensionPixelSize = 0;
        } else {
            dimensionPixelSize = (cpVar.a.getResources().getDimensionPixelSize(R.dimen.new_small_padding) * 2) + cpVar.n;
        }
        layoutParams.width = dimensionPixelSize;
        a aVar = new a(view.findViewById(R.id.towRow1book), (BookCoverImageView) view.findViewById(R.id.towRow1Cover), (TextView) view.findViewById(R.id.towRow1Price), (TextView) view.findViewById(R.id.towRow1BeforeOffPrice));
        this.b = aVar;
        a aVar2 = new a(view.findViewById(R.id.towRow2book), (BookCoverImageView) view.findViewById(R.id.towRow2Cover), (TextView) view.findViewById(R.id.towRow2Price), (TextView) view.findViewById(R.id.towRow2BeforeOffPrice));
        this.c = aVar2;
        aVar.b.getLayoutParams().width = ap.n();
        aVar2.b.getLayoutParams().width = ap.n();
    }
}
