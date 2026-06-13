package com.google.android.gms.location.places.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.places.AutocompleteFilter;
import com.google.android.gms.location.places.Place;
import com.google.android.gms.location.places.R;
import com.google.android.gms.maps.model.LatLngBounds;
import defpackage.hi4;
import defpackage.lg4;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class SupportPlaceAutocompleteFragment extends Fragment {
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

    @Override // androidx.fragment.app.Fragment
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

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.place_autocomplete_fragment, viewGroup, false);
        this.a = viewInflate.findViewById(R.id.place_autocomplete_search_button);
        this.b = viewInflate.findViewById(R.id.place_autocomplete_clear_button);
        this.c = (EditText) viewInflate.findViewById(R.id.place_autocomplete_search_input);
        hi4 hi4Var = new hi4(this);
        this.a.setOnClickListener(hi4Var);
        this.c.setOnClickListener(hi4Var);
        this.b.setOnClickListener(new lg4(this));
        u2();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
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
        u2();
    }

    public final void u2() {
        this.b.setVisibility(this.c.getText().toString().isEmpty() ^ true ? 0 : 8);
    }
}
