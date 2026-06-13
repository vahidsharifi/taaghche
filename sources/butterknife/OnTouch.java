package butterknife;

import butterknife.internal.ButterKnifeProcessor;
import butterknife.internal.ListenerClass;
import butterknife.internal.ListenerMethod;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.CLASS)
@ListenerClass(method = {@ListenerMethod(defaultReturn = "false", name = "onTouch", parameters = {ButterKnifeProcessor.VIEW_TYPE, "android.view.MotionEvent"}, returnType = "boolean")}, setter = "setOnTouchListener", targetType = ButterKnifeProcessor.VIEW_TYPE, type = "android.view.View.OnTouchListener")
public @interface OnTouch {
    int[] value();
}
