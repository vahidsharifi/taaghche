package defpackage;

import android.view.View;
import com.google.android.gms.location.places.ui.PlaceAutocompleteFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class nb4 implements View.OnClickListener {
    public final /* synthetic */ PlaceAutocompleteFragment a;

    public nb4(PlaceAutocompleteFragment placeAutocompleteFragment) {
        this.a = placeAutocompleteFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.a.setText("");
    }
}
