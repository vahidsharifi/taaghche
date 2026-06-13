package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.maps.model.LatLng;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.zc;
import ir.mservices.mybook.R;
import ir.mservices.mybook.checkInBox.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class k00 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public Context a;
    public List<zc> b = new ArrayList();
    public boolean c;

    public k00(Context context, boolean z) {
        this.a = context;
        this.c = z;
    }

    public final void b(List<zc> list) {
        this.b = list;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<zc> list = this.b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        final n00 n00Var = (n00) viewHolder;
        final zc zcVar = this.b.get(i);
        boolean z = this.c;
        n00Var.getClass();
        if (zcVar == null) {
            return;
        }
        if (z) {
            n00Var.c.getLayoutParams().height = qk2.c(96.0f, n00Var.a);
        } else {
            n00Var.c.getLayoutParams().height = qk2.c(105.0f, n00Var.a);
        }
        n00Var.e.setTextColor(n00Var.a.getResources().getColor(R.color.text_secondary));
        final boolean zEquals = TextUtils.equals(zcVar.errorMessage, "اتمام ظرفیت");
        if (zEquals) {
            n00Var.c.setBackground(ContextCompat.getDrawable(n00Var.a, R.drawable.design_checkin_red_gray));
            n00Var.d.setTextColor(n00Var.a.getResources().getColor(R.color.text_secondary));
            n00Var.h.setVisibility(8);
            n00Var.f.setVisibility(8);
            n00Var.g.setVisibility(0);
        } else {
            n00Var.c.setBackgroundColor(n00Var.a.getResources().getColor(R.color.white));
            n00Var.d.setTextColor(n00Var.a.getResources().getColor(R.color.text_primary));
            n00Var.h.setVisibility(0);
            n00Var.f.setVisibility(0);
            n00Var.g.setVisibility(8);
        }
        zc.a aVar = zcVar.center;
        if (aVar != null) {
            n00Var.j = (ma0.m(aVar.lat) || ma0.m(aVar.lng)) ? new LatLng(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) : new LatLng(aVar.lat(), aVar.lng());
        }
        int i2 = 1;
        if (!ma0.m(zcVar.markerImageUrl)) {
            ew2<Bitmap> ew2VarB = qk2.f(n00Var.a).b();
            ew2VarB.K = ma0.f(zcVar.markerImageUrl, 0, qk2.c(50.0f, n00Var.a));
            ew2VarB.M = true;
            ew2VarB.m(ContextCompat.getDrawable(n00Var.a, R.drawable.carbon_iconplaceholder)).z(new o00(n00Var));
        }
        if (!ma0.m(zcVar.title)) {
            n00Var.d.setText(zcVar.title);
        }
        if (!ma0.m(zcVar.description)) {
            n00Var.e.setText(zcVar.description);
        }
        n00Var.f.setOnClickListener(new View.OnClickListener() { // from class: l00
            /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList, java.util.List<ir.mservices.mybook.checkInBox.a$a>] */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n00 n00Var2 = n00Var;
                boolean z2 = zEquals;
                n00Var2.getClass();
                if (z2 || n00Var2.j == null) {
                    return;
                }
                a aVarA = a.a();
                LatLng latLng = n00Var2.j;
                aVarA.getClass();
                Iterator it = a.b.iterator();
                while (it.hasNext()) {
                    ((a.InterfaceC0145a) it.next()).k2(latLng);
                }
            }
        });
        n00Var.h.setOnClickListener(new View.OnClickListener() { // from class: m00
            /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList, java.util.List<ir.mservices.mybook.checkInBox.a$a>] */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z2 = zEquals;
                zc zcVar2 = zcVar;
                if (z2) {
                    return;
                }
                a aVarA = a.a();
                int i3 = zcVar2.id;
                aVarA.getClass();
                Iterator it = a.b.iterator();
                while (it.hasNext()) {
                    ((a.InterfaceC0145a) it.next()).Y0(i3);
                }
            }
        });
        n00Var.b.setOnClickListener(new nx(n00Var, i, i2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(this.a).inflate(R.layout.item_check_in_box, viewGroup, false);
        if (!this.c) {
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        }
        return new n00(this.a, linearLayout);
    }
}
