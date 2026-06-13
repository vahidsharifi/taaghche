package defpackage;

import android.text.Editable;
import carbon.widget.SearchEditText;

/* JADX INFO: loaded from: classes.dex */
public final class c33 extends nb3 {
    public final /* synthetic */ SearchEditText a;

    public c33(SearchEditText searchEditText) {
        this.a = searchEditText;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        if (!this.a.z0.equals(editable.toString())) {
            SearchEditText searchEditText = this.a;
            if (searchEditText.B0 != 0) {
                String string = searchEditText.getText().toString();
                if (string.length() == 0) {
                    SearchEditText.a aVar = searchEditText.y0;
                    if (aVar != null) {
                        aVar.a();
                    }
                } else {
                    searchEditText.C0.clear();
                    if (string.length() != 0) {
                        for (int i = 0; i < searchEditText.B0.getItemCount(); i++) {
                            String[] strArrA = searchEditText.B0.a();
                            int length = strArrA.length;
                            int i2 = 0;
                            while (true) {
                                if (i2 < length) {
                                    String lowerCase = strArrA[i2].toLowerCase();
                                    if (lowerCase.indexOf(string) == 0) {
                                        searchEditText.C0.add((Type) searchEditText.B0.getItem());
                                        break;
                                    }
                                    String lowerCase2 = string.toLowerCase();
                                    int i3 = 0;
                                    for (int i4 = 0; i4 < lowerCase.length() && i3 < lowerCase2.length(); i4++) {
                                        if (lowerCase.charAt(i4) == lowerCase2.charAt(i3)) {
                                            i3++;
                                        }
                                    }
                                    if (i3 == lowerCase2.length()) {
                                        searchEditText.C0.add((Type) searchEditText.B0.getItem());
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        }
                    }
                    SearchEditText.a aVar2 = searchEditText.y0;
                    if (aVar2 != null) {
                        aVar2.a();
                    }
                }
            }
        }
        this.a.z0 = editable.toString();
    }
}
