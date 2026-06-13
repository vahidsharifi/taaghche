package defpackage;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.NestedScrollingChild;
import butterknife.internal.ButterKnifeProcessor;
import com.facebook.c;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class du3 {
    public static WeakReference<View> a = new WeakReference<>(null);

    @Nullable
    public static Method b = null;

    @RestrictTo({RestrictTo.Scope.GROUP_ID})
    public static List<View> a(View view) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                arrayList.add(viewGroup.getChildAt(i));
            }
        }
        return arrayList;
    }

    @RestrictTo({RestrictTo.Scope.GROUP_ID})
    public static int b(View view) {
        int i = view instanceof ImageView ? 2 : 0;
        if (view.isClickable()) {
            i |= 32;
        }
        ViewParent parent = view.getParent();
        if ((parent instanceof AdapterView) || (parent instanceof NestedScrollingChild)) {
            i |= 512;
        }
        if (!(view instanceof TextView)) {
            return ((view instanceof Spinner) || (view instanceof DatePicker)) ? i | 4096 : view instanceof RatingBar ? i | 65536 : view instanceof RadioGroup ? i | 16384 : ((view instanceof ViewGroup) && j(view, a.get())) ? i | 64 : i;
        }
        int i2 = i | 1024 | 1;
        if (view instanceof Button) {
            i2 |= 4;
            if (view instanceof Switch) {
                i2 |= 8192;
            } else if (view instanceof CheckBox) {
                i2 |= 32768;
            }
        }
        return view instanceof EditText ? i2 | 2048 : i2;
    }

    @RestrictTo({RestrictTo.Scope.GROUP_ID})
    public static JSONObject c(View view) {
        JSONArray jSONArray;
        List<View> listA;
        int i;
        if (view.getClass().getName().equals("com.facebook.react.ReactRootView")) {
            a = new WeakReference<>(view);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            l(view, jSONObject);
            jSONArray = new JSONArray();
            listA = a(view);
            i = 0;
        } catch (JSONException unused) {
        }
        while (true) {
            ArrayList arrayList = (ArrayList) listA;
            if (i >= arrayList.size()) {
                break;
            }
            jSONArray.put(c((View) arrayList.get(i)));
            i++;
            return jSONObject;
        }
        jSONObject.put("childviews", jSONArray);
        return jSONObject;
    }

    public static JSONObject d(View view) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("top", view.getTop());
            jSONObject.put(TtmlNode.LEFT, view.getLeft());
            jSONObject.put("width", view.getWidth());
            jSONObject.put("height", view.getHeight());
            jSONObject.put("scrollx", view.getScrollX());
            jSONObject.put("scrolly", view.getScrollY());
            jSONObject.put("visibility", view.getVisibility());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.GROUP_ID})
    public static View.OnClickListener e(View view) {
        Field declaredField;
        try {
            Field declaredField2 = Class.forName(ButterKnifeProcessor.VIEW_TYPE).getDeclaredField("mListenerInfo");
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            Object obj = declaredField2.get(view);
            if (obj == null || (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener")) == null) {
                return null;
            }
            declaredField.setAccessible(true);
            return (View.OnClickListener) declaredField.get(obj);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
            return null;
        }
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.GROUP_ID})
    public static View.OnTouchListener f(View view) {
        Field declaredField;
        try {
            Field declaredField2 = Class.forName(ButterKnifeProcessor.VIEW_TYPE).getDeclaredField("mListenerInfo");
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            Object obj = declaredField2.get(view);
            if (obj == null || (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnTouchListener")) == null) {
                return null;
            }
            declaredField.setAccessible(true);
            return (View.OnTouchListener) declaredField.get(obj);
        } catch (ClassNotFoundException unused) {
            HashSet<uv1> hashSet = c.a;
            return null;
        } catch (IllegalAccessException unused2) {
            HashSet<uv1> hashSet2 = c.a;
            return null;
        } catch (NoSuchFieldException unused3) {
            HashSet<uv1> hashSet3 = c.a;
            return null;
        }
    }

    @RestrictTo({RestrictTo.Scope.GROUP_ID})
    public static String g(View view) {
        CharSequence hint = view instanceof EditText ? ((EditText) view).getHint() : view instanceof TextView ? ((TextView) view).getHint() : null;
        return hint == null ? "" : hint.toString();
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.GROUP_ID})
    public static ViewGroup h(View view) {
        if (view == null) {
            return null;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            return (ViewGroup) parent;
        }
        return null;
    }

    @RestrictTo({RestrictTo.Scope.GROUP_ID})
    public static String i(View view) {
        String text;
        Object selectedItem;
        CharSequence charSequenceValueOf = null;
        if (view instanceof TextView) {
            charSequenceValueOf = ((TextView) view).getText();
            if (view instanceof Switch) {
                text = ((Switch) view).isChecked() ? "1" : "0";
                charSequenceValueOf = text;
                break;
            }
        } else if (view instanceof Spinner) {
            Spinner spinner = (Spinner) view;
            if (spinner.getCount() > 0 && (selectedItem = spinner.getSelectedItem()) != null) {
                charSequenceValueOf = selectedItem.toString();
            }
        } else {
            if (view instanceof DatePicker) {
                DatePicker datePicker = (DatePicker) view;
                charSequenceValueOf = String.format("%04d-%02d-%02d", Integer.valueOf(datePicker.getYear()), Integer.valueOf(datePicker.getMonth()), Integer.valueOf(datePicker.getDayOfMonth()));
            } else if (view instanceof TimePicker) {
                TimePicker timePicker = (TimePicker) view;
                charSequenceValueOf = String.format("%02d:%02d", Integer.valueOf(timePicker.getCurrentHour().intValue()), Integer.valueOf(timePicker.getCurrentMinute().intValue()));
            } else if (view instanceof RadioGroup) {
                RadioGroup radioGroup = (RadioGroup) view;
                int checkedRadioButtonId = radioGroup.getCheckedRadioButtonId();
                int childCount = radioGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = radioGroup.getChildAt(i);
                    if (childAt.getId() == checkedRadioButtonId && (childAt instanceof RadioButton)) {
                        text = ((RadioButton) childAt).getText();
                        charSequenceValueOf = text;
                        break;
                    }
                }
            } else if (view instanceof RatingBar) {
                charSequenceValueOf = String.valueOf(((RatingBar) view).getRating());
            }
        }
        return charSequenceValueOf == null ? "" : charSequenceValueOf.toString();
    }

    @RestrictTo({RestrictTo.Scope.GROUP_ID})
    public static boolean j(View view, @Nullable View view2) {
        if (!view.getClass().getName().equals("com.facebook.react.views.view.ReactViewGroup")) {
            return false;
        }
        view.getLocationOnScreen(new int[2]);
        float[] fArr = {r2[0], r2[1]};
        if (b == null) {
            try {
                Method declaredMethod = Class.forName("com.facebook.react.uimanager.TouchTargetHelper").getDeclaredMethod("findTouchTargetView", float[].class, ViewGroup.class);
                b = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (ClassNotFoundException unused) {
                HashSet<uv1> hashSet = c.a;
            } catch (NoSuchMethodException unused2) {
                HashSet<uv1> hashSet2 = c.a;
            }
        }
        Method method = b;
        View view3 = null;
        if (method != null && view2 != null) {
            try {
                View view4 = (View) method.invoke(null, fArr, view2);
                if (view4 != null && view4.getId() > 0) {
                    View view5 = (View) view4.getParent();
                    if (view5 != null) {
                        view3 = view5;
                    }
                }
            } catch (IllegalAccessException unused3) {
                HashSet<uv1> hashSet3 = c.a;
            } catch (InvocationTargetException unused4) {
                HashSet<uv1> hashSet4 = c.a;
            }
        }
        return view3 != null && view3.getId() == view.getId();
    }

    @RestrictTo({RestrictTo.Scope.GROUP_ID})
    public static void k(View view, JSONObject jSONObject, float f) {
        Bitmap bitmap;
        TextView textView;
        Typeface typeface;
        try {
            JSONObject jSONObject2 = new JSONObject();
            if ((view instanceof TextView) && (typeface = (textView = (TextView) view).getTypeface()) != null) {
                jSONObject2.put("font_size", textView.getTextSize());
                jSONObject2.put("is_bold", typeface.isBold());
                jSONObject2.put("is_italic", typeface.isItalic());
                jSONObject.put("text_style", jSONObject2);
            }
            if (view instanceof ImageView) {
                Drawable drawable = ((ImageView) view).getDrawable();
                if (!(drawable instanceof BitmapDrawable) || view.getHeight() / f > 44.0f || view.getWidth() / f > 44.0f || (bitmap = ((BitmapDrawable) drawable).getBitmap()) == null) {
                    return;
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                jSONObject.put("icon_image", Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0));
            }
        } catch (JSONException unused) {
            HashSet<uv1> hashSet = c.a;
        }
    }

    @RestrictTo({RestrictTo.Scope.GROUP_ID})
    public static void l(View view, JSONObject jSONObject) {
        try {
            String strI = i(view);
            String strG = g(view);
            Object tag = view.getTag();
            CharSequence contentDescription = view.getContentDescription();
            jSONObject.put("classname", view.getClass().getCanonicalName());
            jSONObject.put("classtypebitmask", b(view));
            jSONObject.put("id", view.getId());
            if (je0.v(view)) {
                jSONObject.put("text", "");
                jSONObject.put("is_user_input", true);
            } else {
                jSONObject.put("text", us3.e(us3.x(strI)));
            }
            jSONObject.put("hint", us3.e(us3.x(strG)));
            if (tag != null) {
                jSONObject.put(w61.COL_TAG, us3.e(us3.x(tag.toString())));
            }
            if (contentDescription != null) {
                jSONObject.put("description", us3.e(us3.x(contentDescription.toString())));
            }
            jSONObject.put("dimension", d(view));
        } catch (JSONException unused) {
            HashSet<uv1> hashSet = c.a;
        }
    }
}
