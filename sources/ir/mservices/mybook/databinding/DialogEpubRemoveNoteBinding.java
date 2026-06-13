package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes2.dex */
public final class DialogEpubRemoveNoteBinding implements ViewBinding {

    @NonNull
    public final ButtonWithLoading epubNoteCancel;

    @NonNull
    public final TextView epubNoteDesc;

    @NonNull
    public final ButtonWithLoading epubNoteRemove;

    @NonNull
    private final FrameLayout rootView;

    private DialogEpubRemoveNoteBinding(@NonNull FrameLayout frameLayout, @NonNull ButtonWithLoading buttonWithLoading, @NonNull TextView textView, @NonNull ButtonWithLoading buttonWithLoading2) {
        this.rootView = frameLayout;
        this.epubNoteCancel = buttonWithLoading;
        this.epubNoteDesc = textView;
        this.epubNoteRemove = buttonWithLoading2;
    }

    @NonNull
    public static DialogEpubRemoveNoteBinding bind(@NonNull View view) {
        int i = R.id.epubNoteCancel;
        ButtonWithLoading buttonWithLoading = (ButtonWithLoading) ViewBindings.findChildViewById(view, R.id.epubNoteCancel);
        if (buttonWithLoading != null) {
            i = R.id.epubNoteDesc;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.epubNoteDesc);
            if (textView != null) {
                i = R.id.epubNoteRemove;
                ButtonWithLoading buttonWithLoading2 = (ButtonWithLoading) ViewBindings.findChildViewById(view, R.id.epubNoteRemove);
                if (buttonWithLoading2 != null) {
                    return new DialogEpubRemoveNoteBinding((FrameLayout) view, buttonWithLoading, textView, buttonWithLoading2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogEpubRemoveNoteBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogEpubRemoveNoteBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_epub_remove_note, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
