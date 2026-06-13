package defpackage;

import android.view.View;
import com.google.android.gms.location.places.ui.SupportPlaceAutocompleteFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class lg4 implements View.OnClickListener {
    public final /* synthetic */ SupportPlaceAutocompleteFragment a;

    public lg4(SupportPlaceAutocompleteFragment supportPlaceAutocompleteFragment) {
        this.a = supportPlaceAutocompleteFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.a.setText("");
    }
}
