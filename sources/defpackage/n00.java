package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import carbon.widget.ImageView;
import com.google.android.gms.maps.model.LatLng;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class n00 extends RecyclerView.ViewHolder {
    public Context a;
    public LinearLayout b;
    public LinearLayout c;
    public TextView d;
    public TextView e;
    public TextView f;
    public TextView g;
    public TextView h;
    public ImageView i;
    public LatLng j;

    public class a extends GridLayoutManager {
        public a(Context context) {
            super(context, 10, 1, false);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public final boolean isLayoutRTL() {
            return super.isLayoutRTL();
        }
    }

    public n00(Context context, @NonNull View view) {
        super(view);
        this.a = context;
        this.b = (LinearLayout) view.findViewById(R.id.parent);
        this.c = (LinearLayout) view.findViewById(R.id.mainBackground);
        this.d = (TextView) view.findViewById(R.id.title);
        this.e = (TextView) view.findViewById(R.id.description);
        this.f = (TextView) view.findViewById(R.id.direction);
        this.i = (ImageView) view.findViewById(R.id.imgCoverTabletBackground);
        this.h = (TextView) view.findViewById(R.id.gift);
        this.g = (TextView) view.findViewById(R.id.outOfCapacity);
        new a(context);
    }
}
