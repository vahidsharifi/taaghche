package com.google.android.gms.location.places.ui;

import android.annotation.TargetApi;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.places.AutocompleteFilter;
import com.google.android.gms.location.places.Place;
import com.google.android.gms.location.places.R;
import com.google.android.gms.maps.model.LatLngBounds;
import defpackage.ge4;
import defpackage.nb4;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(12)
@Deprecated
public class PlaceAutocompleteFragment extends Fragment {
    public View a;
    public View b;
    public EditText c;
    public boolean d;

    @Nullable
    public LatLngBounds e;

    @Nullable
    public AutocompleteFilter f;

    @Nullable
    public PlaceSelectionListener g;

    public final void a() {
        this.b.setVisibility(this.c.getText().toString().isEmpty() ^ true ? 0 : 8);
    }

    @Override // android.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        this.d = false;
        if (i == 30421) {
            if (i2 == -1) {
                Place place = PlaceAutocomplete.getPlace(getActivity(), intent);
                PlaceSelectionListener placeSelectionListener = this.g;
                if (placeSelectionListener != null) {
                    placeSelectionListener.onPlaceSelected(place);
                }
                setText(place.getName().toString());
            } else if (i2 == 2) {
                Status status = PlaceAutocomplete.getStatus(getActivity(), intent);
                PlaceSelectionListener placeSelectionListener2 = this.g;
                if (placeSelectionListener2 != null) {
                    placeSelectionListener2.onError(status);
                }
            }
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.place_autocomplete_fragment, viewGroup, false);
        this.a = viewInflate.findViewById(R.id.place_autocomplete_search_button);
        this.b = viewInflate.findViewById(R.id.place_autocomplete_clear_button);
        this.c = (EditText) viewInflate.findViewById(R.id.place_autocomplete_search_input);
        ge4 ge4Var = new ge4(this);
        this.a.setOnClickListener(ge4Var);
        this.c.setOnClickListener(ge4Var);
        this.b.setOnClickListener(new nb4(this));
        a();
        return viewInflate;
    }

    @Override // android.app.Fragment
    public void onDestroyView() {
        this.a = null;
        this.b = null;
        this.c = null;
        super.onDestroyView();
    }

    public void setBoundsBias(@Nullable LatLngBounds latLngBounds) {
        this.e = latLngBounds;
    }

    public void setFilter(@Nullable AutocompleteFilter autocompleteFilter) {
        this.f = autocompleteFilter;
    }

    public void setHint(CharSequence charSequence) {
        this.c.setHint(charSequence);
        this.a.setContentDescription(charSequence);
    }

    public void setOnPlaceSelectedListener(PlaceSelectionListener placeSelectionListener) {
        this.g = placeSelectionListener;
    }

    public void setText(CharSequence charSequence) {
        this.c.setText(charSequence);
        a();
    }
}
