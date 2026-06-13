package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ul1 implements ViewBinding {

    @NonNull
    public final MaterialCardView a;

    @NonNull
    public final View b;

    public ul1(@NonNull MaterialCardView materialCardView, @NonNull View view) {
        this.a = materialCardView;
        this.b = view;
    }

    @NonNull
    public static ul1 a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.item_auto_turn_off_item, viewGroup, false);
        int i = R.id.imgAutoTurnOffCheck;
        if (((AppCompatImageView) ViewBindings.findChildViewById(viewInflate, R.id.imgAutoTurnOffCheck)) != null) {
            i = R.id.txtRowTurnOffTime;
            if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, R.id.txtRowTurnOffTime)) != null) {
                i = R.id.vPlaybackLineTop;
                View viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, R.id.vPlaybackLineTop);
                if (viewFindChildViewById != null) {
                    return new ul1((MaterialCardView) viewInflate, viewFindChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public final View getRoot() {
        return this.a;
    }
}
