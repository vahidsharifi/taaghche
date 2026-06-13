package ir.mservices.mybook.adapters.featuredBox;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.ap;
import defpackage.eu3;
import defpackage.f8;
import defpackage.jp;
import defpackage.pk0;
import defpackage.qk2;
import defpackage.qk3;
import ir.mservices.mybook.R;
import ir.mservices.mybook.adapters.featuredBox.FeaturedBoxViewHolder;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.TextView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class FeaturedBoxViewHolder extends eu3 {
    public View b;

    @Optional
    @InjectView(R.id.featuredBoxBookPanel)
    public View bookPanel;
    public MainActivity c;

    @Optional
    @InjectView(R.id.featuredBoxCallToActionPanel)
    public View callToActionPanel;

    @Optional
    @InjectView(R.id.featuredBoxCallToActionText)
    public TextView callToActionText;
    public a d;
    public a e;
    public a f;
    public a g;
    public a h;

    @Optional
    @InjectView(R.id.featuredBoxLogo)
    public ImageView logo;

    @Optional
    @InjectView(R.id.featuredBoxSubtitle)
    public TextView subTitle;

    @Optional
    @InjectView(R.id.featuredBoxTitle)
    public TextView title;

    public class a implements f8 {
        public BookCoverImageView a;
        public BookCoverImageView b;

        public a(BookCoverImageView bookCoverImageView) {
            this.b = bookCoverImageView;
            this.a = bookCoverImageView;
        }

        public static void a(final a aVar, final ArrayList arrayList, final int i, final pk0 pk0Var) {
            StringBuilder sb;
            String str;
            aVar.getClass();
            jp jpVar = (jp) arrayList.get(i);
            aVar.b.setAudioBookCover(jpVar.isAudioBook());
            BookCoverImageView bookCoverImageView = aVar.b;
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
            aVar.b.z(ap.l(jpVar.isAudioBook(), jpVar.getCoverUri()), jpVar.isShowOverlay());
            aVar.b.setOnClickListener(new View.OnClickListener() { // from class: sx0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FeaturedBoxViewHolder.a aVar2 = this.a;
                    FeaturedBoxViewHolder.this.c.L0(arrayList, i, pk0Var);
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

    public FeaturedBoxViewHolder(MainActivity mainActivity, View view) {
        ButterKnife.inject(this, view);
        qk3.b();
        this.b = view;
        this.c = mainActivity;
        this.d = new a((BookCoverImageView) view.findViewById(R.id.featuredBoxBook1));
        this.e = new a((BookCoverImageView) view.findViewById(R.id.featuredBoxBook2));
        this.f = new a((BookCoverImageView) view.findViewById(R.id.featuredBoxBook3));
        this.g = new a((BookCoverImageView) view.findViewById(R.id.featuredBoxBook4));
        this.h = new a((BookCoverImageView) view.findViewById(R.id.featuredBoxBook5));
        this.d.a.getLayoutParams().width = ap.g();
        this.e.a.getLayoutParams().width = ap.g();
        this.f.a.getLayoutParams().width = ap.g();
        this.g.a.getLayoutParams().width = ap.g();
        this.h.a.getLayoutParams().width = ap.g();
        this.g.b.setElevation(qk2.c(4.0f, mainActivity));
        this.e.b.setElevation(qk2.c(8.0f, mainActivity));
        this.d.b.setElevation(qk2.c(12.0f, mainActivity));
        this.f.b.setElevation(qk2.c(16.0f, mainActivity));
        this.h.b.setElevation(qk2.c(20.0f, mainActivity));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.g.b.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.e.b.getLayoutParams();
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f.b.getLayoutParams();
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.h.b.getLayoutParams();
        layoutParams.setMargins(ap.f() * 2, layoutParams.topMargin, 0, 0);
        layoutParams2.setMargins(ap.f(), layoutParams2.topMargin, 0, 0);
        layoutParams3.setMargins(0, layoutParams3.topMargin, ap.f(), 0);
        layoutParams4.setMargins(0, layoutParams4.topMargin, ap.f() * 2, 0);
        this.g.b.setLayoutParams(layoutParams);
        this.e.b.setLayoutParams(layoutParams2);
        this.f.b.setLayoutParams(layoutParams3);
        this.h.b.setLayoutParams(layoutParams4);
    }

    public static void b(FeaturedBoxViewHolder featuredBoxViewHolder, pk0 pk0Var) {
        featuredBoxViewHolder.c.l0(pk0Var, null, false);
    }

    @Override // defpackage.eu3
    public final View a() {
        return this.b;
    }
}
