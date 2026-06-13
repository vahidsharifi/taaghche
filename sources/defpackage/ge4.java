package defpackage;

import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.location.places.ui.PlaceAutocomplete;
import com.google.android.gms.location.places.ui.PlaceAutocompleteFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class ge4 implements View.OnClickListener {
    public final /* synthetic */ PlaceAutocompleteFragment a;

    public ge4(PlaceAutocompleteFragment placeAutocompleteFragment) {
        this.a = placeAutocompleteFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int connectionStatusCode;
        PlaceAutocompleteFragment placeAutocompleteFragment = this.a;
        if (placeAutocompleteFragment.d) {
            return;
        }
        try {
            Intent intentBuild = new PlaceAutocomplete.IntentBuilder(2).setBoundsBias(placeAutocompleteFragment.e).setFilter(placeAutocompleteFragment.f).zzg(placeAutocompleteFragment.c.getText().toString()).zzd(1).build(placeAutocompleteFragment.getActivity());
            placeAutocompleteFragment.d = true;
            placeAutocompleteFragment.startActivityForResult(intentBuild, 30421);
            connectionStatusCode = -1;
        } catch (GooglePlayServicesNotAvailableException e) {
            connectionStatusCode = e.errorCode;
        } catch (GooglePlayServicesRepairableException e2) {
            connectionStatusCode = e2.getConnectionStatusCode();
        }
        if (connectionStatusCode != -1) {
            GoogleApiAvailability.getInstance().showErrorDialogFragment(placeAutocompleteFragment.getActivity(), connectionStatusCode, 30422);
        }
    }
}
