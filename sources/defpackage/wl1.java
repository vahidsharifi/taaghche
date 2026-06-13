package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public final class wl1 implements ViewBinding {

    @NonNull
    public final MaterialCardView a;

    public wl1(@NonNull MaterialCardView materialCardView) {
        this.a = materialCardView;
    }

    @NonNull
    public static wl1 a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.item_playback_speed_item, viewGroup, false);
        MaterialCardView materialCardView = (MaterialCardView) viewInflate;
        if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, R.id.txtRowSpeedItemName)) != null) {
            return new wl1(materialCardView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.txtRowSpeedItemName)));
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public final View getRoot() {
        return this.a;
    }
}
