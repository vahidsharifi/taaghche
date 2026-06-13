package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.R;
import ir.mservices.presentation.BookCoverImageView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class hq extends RecyclerView.ViewHolder {
    public FragmentActivity a;
    public View b;
    public a c;
    public a d;
    public a e;
    public a f;
    public a g;

    public class a implements f8 {
        public BookCoverImageView a;
        public BookCoverImageView b;

        public a(BookCoverImageView bookCoverImageView) {
            this.b = bookCoverImageView;
            this.a = bookCoverImageView;
        }

        public static void a(a aVar, ArrayList arrayList, int i, pk0 pk0Var, String str) {
            StringBuilder sb;
            String str2;
            aVar.getClass();
            jp jpVar = (jp) arrayList.get(i);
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
            if (ma0.m(jpVar.getSticker())) {
                aVar.b.s();
            } else {
                aVar.b.setOffLabel(jpVar.getSticker());
            }
            aVar.a.setOnClickListener(new gq(aVar, arrayList, i, str, pk0Var));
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

    public hq(FragmentActivity fragmentActivity, View view) {
        super(view);
        this.b = view;
        this.a = fragmentActivity;
        this.c = new a((BookCoverImageView) view.findViewById(R.id.vitrinCover1));
        this.d = new a((BookCoverImageView) view.findViewById(R.id.vitrinCover2));
        this.e = new a((BookCoverImageView) view.findViewById(R.id.vitrinCover3));
        this.f = new a((BookCoverImageView) view.findViewById(R.id.vitrinCover4));
        this.g = new a((BookCoverImageView) view.findViewById(R.id.vitrinCover5));
        ViewGroup.LayoutParams layoutParams = this.c.a.getLayoutParams();
        cp cpVar = ap.g;
        layoutParams.width = cpVar == null ? 0 : cpVar.l;
        this.d.a.getLayoutParams().width = ap.o();
        this.e.a.getLayoutParams().width = ap.o();
        this.f.a.getLayoutParams().width = ap.o();
        this.g.a.getLayoutParams().width = ap.o();
        RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) view.getLayoutParams();
        cp cpVar2 = ap.g;
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = cpVar2 != null ? (cpVar2.a.getResources().getDimensionPixelSize(R.dimen.new_small_padding) * 2) + (cpVar2.a.getResources().getDimensionPixelSize(R.dimen.new_medium_padding) * 2) + (cpVar2.k * 2) + cpVar2.l : 0;
    }
}
