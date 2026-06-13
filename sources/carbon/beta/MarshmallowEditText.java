package carbon.beta;

import android.content.Context;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextMenu;
import android.view.Display;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.view.ContextThemeWrapper;
import carbon.widget.Button;
import carbon.widget.EditText;
import carbon.widget.LinearLayout;
import defpackage.g02;
import defpackage.ip0;
import ir.mservices.mybook.R;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class MarshmallowEditText extends EditText {
    public a A0;
    public ip0 y0;
    public boolean z0;

    public class a implements WindowManager {
        @Override // android.view.ViewManager
        public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
            view.setLayoutParams((WindowManager.LayoutParams) layoutParams);
        }

        @Override // android.view.WindowManager
        public final Display getDefaultDisplay() {
            return null;
        }

        @Override // android.view.ViewManager
        public final void removeView(View view) {
        }

        @Override // android.view.WindowManager
        public final void removeViewImmediate(View view) {
        }

        @Override // android.view.ViewManager
        public final void updateViewLayout(View view, ViewGroup.LayoutParams layoutParams) {
            view.setLayoutParams((WindowManager.LayoutParams) layoutParams);
        }
    }

    public class b implements ActionMode.Callback {
        public final /* synthetic */ ActionMode.Callback a;

        public b(ActionMode.Callback callback) {
            this.a = callback;
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return this.a.onActionItemClicked(actionMode, menuItem);
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return this.a.onCreateActionMode(actionMode, menu);
        }

        @Override // android.view.ActionMode.Callback
        public final void onDestroyActionMode(ActionMode actionMode) {
            MarshmallowEditText.this.y0.dismiss();
            this.a.onDestroyActionMode(actionMode);
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return this.a.onPrepareActionMode(actionMode, menu);
        }
    }

    public class c implements ActionMode.Callback {
        public final /* synthetic */ ActionMode.Callback a;

        public c(ActionMode.Callback callback) {
            this.a = callback;
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return this.a.onActionItemClicked(actionMode, menuItem);
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            this.a.onCreateActionMode(actionMode, menu);
            MarshmallowEditText.q(MarshmallowEditText.this, menu);
            menu.clear();
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public final void onDestroyActionMode(ActionMode actionMode) {
            this.a.onDestroyActionMode(actionMode);
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            MarshmallowEditText marshmallowEditText = MarshmallowEditText.this;
            ip0 ip0Var = marshmallowEditText.y0;
            if (ip0Var.getContentView().findViewById(R.id.carbon_cut).getVisibility() == 0 || ip0Var.getContentView().findViewById(R.id.carbon_copy).getVisibility() == 0 || ip0Var.getContentView().findViewById(R.id.carbon_paste).getVisibility() == 0 || ip0Var.getContentView().findViewById(R.id.carbon_selectAll).getVisibility() == 0) {
                ip0 ip0Var2 = marshmallowEditText.y0;
                ip0Var2.a = marshmallowEditText;
                ip0Var2.showAtLocation(marshmallowEditText, 8388659, 0, 0);
                ip0Var2.update();
                ip0Var2.getContentView().findViewById(R.id.carbon_menuContainer).setVisibility(0);
                marshmallowEditText.z0 = true;
            }
            return true;
        }
    }

    public class d implements ActionMode.Callback {
        public d() {
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            MarshmallowEditText.q(MarshmallowEditText.this, menu);
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public final void onDestroyActionMode(ActionMode actionMode) {
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return false;
        }
    }

    public class e implements ActionMode.Callback {
        public e() {
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            MarshmallowEditText.q(MarshmallowEditText.this, menu);
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public final void onDestroyActionMode(ActionMode actionMode) {
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return false;
        }
    }

    public MarshmallowEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.z0 = false;
        this.A0 = new a();
        r();
    }

    public static void q(MarshmallowEditText marshmallowEditText, Menu menu) {
        marshmallowEditText.getClass();
        TypedValue typedValue = new TypedValue();
        marshmallowEditText.getContext().getTheme().resolveAttribute(R.attr.carbon_editMenuTheme, typedValue, true);
        ip0 ip0Var = new ip0(new ContextThemeWrapper(marshmallowEditText.getContext(), typedValue.resourceId));
        marshmallowEditText.y0 = ip0Var;
        ip0Var.setOnDismissListener(new g02(marshmallowEditText));
        ip0 ip0Var2 = marshmallowEditText.y0;
        ip0Var2.c(menu.findItem(android.R.id.copy), (Button) ip0Var2.getContentView().findViewById(R.id.carbon_copy));
        ip0 ip0Var3 = marshmallowEditText.y0;
        ip0Var3.c(menu.findItem(android.R.id.cut), (Button) ip0Var3.getContentView().findViewById(R.id.carbon_cut));
        ip0 ip0Var4 = marshmallowEditText.y0;
        ip0Var4.c(menu.findItem(android.R.id.paste), (Button) ip0Var4.getContentView().findViewById(R.id.carbon_paste));
        ip0 ip0Var5 = marshmallowEditText.y0;
        ip0Var5.c(menu.findItem(android.R.id.selectAll), (Button) ip0Var5.getContentView().findViewById(R.id.carbon_selectAll));
    }

    @Override // android.widget.TextView
    public int getSelectionStart() {
        try {
            if (this.A0 != null) {
                Field declaredField = TextView.class.getDeclaredField("mCursorControllerMenu");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(this);
                Field declaredField2 = obj.getClass().getDeclaredField("mPopupWindow");
                declaredField2.setAccessible(true);
                PopupWindow popupWindow = (PopupWindow) declaredField2.get(obj);
                Field declaredField3 = popupWindow.getClass().getDeclaredField("mWindowManager");
                declaredField3.setAccessible(true);
                declaredField3.set(popupWindow, this.A0);
                Field declaredField4 = obj.getClass().getDeclaredField("mPopupWindowArrowDown");
                declaredField4.setAccessible(true);
                PopupWindow popupWindow2 = (PopupWindow) declaredField4.get(obj);
                Field declaredField5 = popupWindow2.getClass().getDeclaredField("mWindowManager");
                declaredField5.setAccessible(true);
                declaredField5.set(popupWindow2, this.A0);
                Field declaredField6 = obj.getClass().getDeclaredField("mPopupWindowArrowUp");
                declaredField6.setAccessible(true);
                PopupWindow popupWindow3 = (PopupWindow) declaredField6.get(obj);
                Field declaredField7 = popupWindow3.getClass().getDeclaredField("mWindowManager");
                declaredField7.setAccessible(true);
                declaredField7.set(popupWindow3, this.A0);
                this.A0 = null;
            }
        } catch (Exception unused) {
        }
        return super.getSelectionStart();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.z0) {
            ip0 ip0Var = this.y0;
            ip0Var.a = this;
            ip0Var.showAtLocation(this, 8388659, 0, 0);
            ip0Var.update();
            ((LinearLayout) ip0Var.getContentView().findViewById(R.id.carbon_menuContainer)).setVisibility(0);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onCreateContextMenu(ContextMenu contextMenu) {
        super.onCreateContextMenu(contextMenu);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.z0) {
            this.y0.b();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.b);
        this.z0 = savedState.a > 0;
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.z0 ? 1 : 0;
        return savedState;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        boolean zOnTextContextMenuItem = super.onTextContextMenuItem(i);
        if (i == 16908319) {
            showContextMenu();
        }
        return zOnTextContextMenuItem;
    }

    public final void r() {
        setCustomSelectionActionModeCallback(new d());
        if (Build.VERSION.SDK_INT >= 23) {
            setCustomInsertionActionModeCallback(new e());
        }
    }

    @Override // android.widget.TextView
    public final boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        ip0 ip0Var = this.y0;
        if (ip0Var != null) {
            ip0Var.update();
        }
        return frame;
    }

    @Override // android.view.View
    public final ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(new b(callback));
    }

    public static class SavedState implements Parcelable {
        public int a;
        public Parcelable b;
        public static final AnonymousClass1 c = new SavedState() { // from class: carbon.beta.MarshmallowEditText.SavedState.1
        };
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState() {
            this.b = null;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i) {
            parcel.writeParcelable(this.b, i);
            parcel.writeInt(this.a);
        }

        public SavedState(Parcelable parcelable) {
            this.b = parcelable == c ? null : parcelable;
        }

        public SavedState(Parcel parcel) {
            Parcelable parcelable = parcel.readParcelable(EditText.class.getClassLoader());
            this.b = parcelable == null ? c : parcelable;
            this.a = parcel.readInt();
        }
    }

    @Override // android.view.View
    public final ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(new c(callback), i);
    }

    public MarshmallowEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.z0 = false;
        this.A0 = new a();
        r();
    }
}
