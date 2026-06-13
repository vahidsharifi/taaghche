package ir.mservices.mybook.fragments.bookDetails.viewHolders;

import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.da;
import defpackage.jp;
import defpackage.ma0;
import defpackage.nn;
import defpackage.qk3;
import defpackage.tf3;
import defpackage.tn;
import defpackage.xm;
import defpackage.xp;
import defpackage.z6;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class BookDetailsHorizontalMetadataViewHolder extends tn {
    public static SimpleDateFormat g = new SimpleDateFormat("yyyy/MM/dd", Locale.getDefault());
    public static SimpleDateFormat h = new SimpleDateFormat("yyyy", Locale.getDefault());
    public MainActivity b;
    public View c;
    public jp d;

    @Optional
    @InjectView(R.id.divider_under_medadata)
    public View divider;
    public nn e;
    public boolean f;

    @Optional
    @InjectView(R.id.panel_recycler_view)
    public RecyclerView panelRV;

    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            if (BookDetailsHorizontalMetadataViewHolder.this.f || recyclerView.computeHorizontalScrollOffset() != 0) {
                return;
            }
            BookDetailsHorizontalMetadataViewHolder bookDetailsHorizontalMetadataViewHolder = BookDetailsHorizontalMetadataViewHolder.this;
            bookDetailsHorizontalMetadataViewHolder.f = true;
            if (bookDetailsHorizontalMetadataViewHolder.b.f.a.getBoolean("PREFS_BD_TAGS_END_FLAG", false)) {
                z6.b(bookDetailsHorizontalMetadataViewHolder.b.f.a, "PREFS_BD_TAGS_END_FLAG", false);
                return;
            }
            String str = bookDetailsHorizontalMetadataViewHolder.d.isAudioBook() ? "Audio" : "Text";
            int id = bookDetailsHorizontalMetadataViewHolder.d.getId();
            int i3 = bookDetailsHorizontalMetadataViewHolder.b.e.d().id;
            xm xmVar = da.e;
            if (xmVar != null) {
                xmVar.c("bd_scroll_tagsend", xmVar.d(id, i3, str));
            }
        }
    }

    public BookDetailsHorizontalMetadataViewHolder(MainActivity mainActivity, View view) {
        super(view);
        this.c = view;
        this.b = mainActivity;
        ButterKnife.inject(this, view);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(mainActivity);
        linearLayoutManager.setOrientation(0);
        linearLayoutManager.setReverseLayout(true);
        this.panelRV.setLayoutManager(linearLayoutManager);
        xp xpVar = new xp(this.panelRV.getContext(), linearLayoutManager.getOrientation());
        xpVar.setDrawable(qk3.b().o2(mainActivity));
        this.panelRV.addItemDecoration(xpVar);
        this.panelRV.addOnScrollListener(new a());
        nn nnVar = new nn(mainActivity);
        this.e = nnVar;
        this.panelRV.setAdapter(nnVar);
        this.divider.setBackgroundColor(qk3.b().u0(this.b));
    }

    public final String a() {
        String str;
        if (this.d.getFileSizeOnServer(false) == 0) {
            return null;
        }
        MainActivity mainActivity = this.b;
        long fileSizeOnServer = this.d.getFileSizeOnServer(false);
        Pattern pattern = tf3.a;
        new AbsoluteSizeSpan((int) mainActivity.getResources().getDimension(R.dimen.text_size_small));
        if (fileSizeOnServer < 1024) {
            str = String.format("%d", Long.valueOf(fileSizeOnServer));
        } else if (fileSizeOnServer < 1048576) {
            DecimalFormat decimalFormat = new DecimalFormat("#.0");
            double d = fileSizeOnServer;
            Double.isNaN(d);
            Double.isNaN(d);
            str = String.format("%s", decimalFormat.format(d / 1024.0d));
        } else if (fileSizeOnServer < 1073741824) {
            DecimalFormat decimalFormat2 = new DecimalFormat("#.0");
            double d2 = fileSizeOnServer;
            Double.isNaN(d2);
            Double.isNaN(d2);
            str = String.format("%s", decimalFormat2.format(d2 / 1048576.0d));
        } else if (fileSizeOnServer < 1099511627776L) {
            DecimalFormat decimalFormat3 = new DecimalFormat("#.0");
            double d3 = fileSizeOnServer;
            Double.isNaN(d3);
            Double.isNaN(d3);
            str = String.format("%s", decimalFormat3.format(d3 / 1.073741824E9d));
        } else if (fileSizeOnServer < 1125899906842624L) {
            DecimalFormat decimalFormat4 = new DecimalFormat("#.0");
            double d4 = fileSizeOnServer;
            Double.isNaN(d4);
            Double.isNaN(d4);
            str = String.format("%s", decimalFormat4.format(d4 / 1.099511627776E12d));
        } else {
            DecimalFormat decimalFormat5 = new DecimalFormat("#.0");
            double d5 = fileSizeOnServer;
            Double.isNaN(d5);
            Double.isNaN(d5);
            str = String.format("%s", decimalFormat5.format(d5 / 1.125899906842624E15d));
        }
        return String.valueOf(new SpannableStringBuilder(tf3.b(str).replace('.', (char) 1643)));
    }

    public final String b() {
        if (ma0.m(this.d.getISBN())) {
            return null;
        }
        return tf3.b(this.d.getISBN());
    }
}
