package defpackage;

import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.location.places.ui.PlaceAutocomplete;
import com.google.android.gms.location.places.ui.SupportPlaceAutocompleteFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class hi4 implements View.OnClickListener {
    public final /* synthetic */ SupportPlaceAutocompleteFragment a;

    public hi4(SupportPlaceAutocompleteFragment supportPlaceAutocompleteFragment) {
        this.a = supportPlaceAutocompleteFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int connectionStatusCode;
        SupportPlaceAutocompleteFragment supportPlaceAutocompleteFragment = this.a;
        if (supportPlaceAutocompleteFragment.d) {
            return;
        }
        try {
            Intent intentBuild = new PlaceAutocomplete.IntentBuilder(2).setBoundsBias(supportPlaceAutocompleteFragment.e).setFilter(supportPlaceAutocompleteFragment.f).zzg(supportPlaceAutocompleteFragment.c.getText().toString()).zzd(1).build(supportPlaceAutocompleteFragment.getActivity());
            supportPlaceAutocompleteFragment.d = true;
            supportPlaceAutocompleteFragment.startActivityForResult(intentBuild, 30421);
            connectionStatusCode = -1;
        } catch (GooglePlayServicesNotAvailableException e) {
            connectionStatusCode = e.errorCode;
        } catch (GooglePlayServicesRepairableException e2) {
            connectionStatusCode = e2.getConnectionStatusCode();
        }
        if (connectionStatusCode != -1) {
            GoogleApiAvailability.getInstance().showErrorDialogFragment(supportPlaceAutocompleteFragment.getActivity(), connectionStatusCode, 30422);
        }
    }
}
