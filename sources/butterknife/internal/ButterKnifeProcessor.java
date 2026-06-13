package butterknife.internal;

import butterknife.InjectView;
import butterknife.InjectViews;
import butterknife.OnCheckedChanged;
import butterknife.OnClick;
import butterknife.OnEditorAction;
import butterknife.OnFocusChange;
import butterknife.OnItemClick;
import butterknife.OnItemLongClick;
import butterknife.OnItemSelected;
import butterknife.OnLongClick;
import butterknife.OnPageChange;
import butterknife.OnTextChanged;
import butterknife.OnTouch;
import butterknife.Optional;
import butterknife.internal.ListenerClass;
import defpackage.c50;
import defpackage.h0;
import defpackage.ku3;
import defpackage.lu3;
import defpackage.p12;
import defpackage.se2;
import defpackage.th3;
import defpackage.v1;
import defpackage.wt3;
import defpackage.yt1;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.AbstractProcessor;
import javax.annotation.processing.Filer;
import javax.annotation.processing.ProcessingEnvironment;
import javax.annotation.processing.RoundEnvironment;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.TypeElement;
import javax.lang.model.element.VariableElement;
import javax.lang.model.type.ArrayType;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.TypeKind;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.type.TypeVariable;
import javax.lang.model.util.Elements;
import javax.lang.model.util.Types;
import javax.tools.Diagnostic;

/* JADX INFO: loaded from: classes.dex */
public final class ButterKnifeProcessor extends AbstractProcessor {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String ANDROID_PREFIX = "android.";
    public static final String JAVA_PREFIX = "java.";
    public static final String SUFFIX = "$$ViewInjector";
    public static final String VIEW_TYPE = "android.view.View";
    private Elements elementUtils;
    private Filer filer;
    private Types typeUtils;
    private static final String LIST_TYPE = List.class.getCanonicalName();
    private static final List<Class<? extends Annotation>> LISTENERS = Arrays.asList(OnCheckedChanged.class, OnClick.class, OnEditorAction.class, OnFocusChange.class, OnItemClick.class, OnItemLongClick.class, OnItemSelected.class, OnLongClick.class, OnPageChange.class, OnTextChanged.class, OnTouch.class);

    private String doubleErasure(TypeMirror typeMirror) {
        String string = this.typeUtils.erasure(typeMirror).toString();
        int iIndexOf = string.indexOf(60);
        return iIndexOf != -1 ? string.substring(0, iIndexOf) : string;
    }

    private void error(Element element, String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        this.processingEnv.getMessager().printMessage(Diagnostic.Kind.ERROR, str, element);
    }

    private void findAndParseListener(RoundEnvironment roundEnvironment, Class<? extends Annotation> cls, Map<TypeElement, lu3> map, Set<String> set) {
        for (Element element : roundEnvironment.getElementsAnnotatedWith(cls)) {
            try {
                parseListenerAnnotation(cls, element, map, set);
            } catch (Exception e) {
                StringWriter stringWriter = new StringWriter();
                e.printStackTrace(new PrintWriter(stringWriter));
                error(element, "Unable to generate view injector for @%s.\n\n%s", cls.getSimpleName(), stringWriter.toString());
            }
        }
    }

    private Map<TypeElement, lu3> findAndParseTargets(RoundEnvironment roundEnvironment) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<String> linkedHashSet = new LinkedHashSet<>();
        for (Element element : roundEnvironment.getElementsAnnotatedWith(InjectView.class)) {
            try {
                parseInjectView(element, linkedHashMap, linkedHashSet);
            } catch (Exception e) {
                StringWriter stringWriter = new StringWriter();
                e.printStackTrace(new PrintWriter(stringWriter));
                error(element, "Unable to generate view injector for @InjectView.\n\n%s", stringWriter);
            }
        }
        for (Element element2 : roundEnvironment.getElementsAnnotatedWith(InjectViews.class)) {
            try {
                parseInjectViews(element2, linkedHashMap, linkedHashSet);
            } catch (Exception e2) {
                StringWriter stringWriter2 = new StringWriter();
                e2.printStackTrace(new PrintWriter(stringWriter2));
                error(element2, "Unable to generate view injector for @InjectViews.\n\n%s", stringWriter2);
            }
        }
        Iterator<Class<? extends Annotation>> it = LISTENERS.iterator();
        while (it.hasNext()) {
            findAndParseListener(roundEnvironment, it.next(), linkedHashMap, linkedHashSet);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String strFindParentFqcn = findParentFqcn((TypeElement) entry.getKey(), linkedHashSet);
            if (strFindParentFqcn != null) {
                ((lu3) entry.getValue()).f = th3.a(strFindParentFqcn, SUFFIX);
            }
        }
        return linkedHashMap;
    }

    private String findParentFqcn(TypeElement typeElement, Set<String> set) {
        do {
            DeclaredType superclass = typeElement.getSuperclass();
            if (superclass.getKind() == TypeKind.NONE) {
                return null;
            }
            typeElement = (TypeElement) superclass.asElement();
        } while (!set.contains(typeElement.toString()));
        String packageName = getPackageName(typeElement);
        StringBuilder sbE = v1.e(packageName, ".");
        sbE.append(getClassName(typeElement, packageName));
        return sbE.toString();
    }

    private static String getClassName(TypeElement typeElement, String str) {
        return typeElement.getQualifiedName().toString().substring(str.length() + 1).replace('.', '$');
    }

    private lu3 getOrCreateTargetClass(Map<TypeElement, lu3> map, TypeElement typeElement) {
        lu3 lu3Var = map.get(typeElement);
        if (lu3Var != null) {
            return lu3Var;
        }
        String string = typeElement.getQualifiedName().toString();
        String packageName = getPackageName(typeElement);
        lu3 lu3Var2 = new lu3(packageName, h0.a(new StringBuilder(), getClassName(typeElement, packageName), SUFFIX), string);
        map.put(typeElement, lu3Var2);
        return lu3Var2;
    }

    private String getPackageName(TypeElement typeElement) {
        return this.elementUtils.getPackageOf(typeElement).getQualifiedName().toString();
    }

    private boolean isBindingInWrongPackage(Class<? extends Annotation> cls, Element element) {
        String string = element.getEnclosingElement().getQualifiedName().toString();
        if (string.startsWith(ANDROID_PREFIX)) {
            error(element, "@%s-annotated class incorrectly in Android framework package. (%s)", cls.getSimpleName(), string);
            return true;
        }
        if (!string.startsWith(JAVA_PREFIX)) {
            return false;
        }
        error(element, "@%s-annotated class incorrectly in Java framework package. (%s)", cls.getSimpleName(), string);
        return true;
    }

    private boolean isSubtypeOfType(TypeMirror typeMirror, String str) {
        if (str.equals(typeMirror.toString())) {
            return true;
        }
        if (!(typeMirror instanceof DeclaredType)) {
            return false;
        }
        DeclaredType declaredType = (DeclaredType) typeMirror;
        List typeArguments = declaredType.getTypeArguments();
        if (typeArguments.size() > 0) {
            StringBuilder sb = new StringBuilder(declaredType.asElement().toString());
            sb.append('<');
            for (int i = 0; i < typeArguments.size(); i++) {
                if (i > 0) {
                    sb.append(',');
                }
                sb.append('?');
            }
            sb.append('>');
            if (sb.toString().equals(str)) {
                return true;
            }
        }
        TypeElement typeElementAsElement = declaredType.asElement();
        if (!(typeElementAsElement instanceof TypeElement)) {
            return false;
        }
        TypeElement typeElement = typeElementAsElement;
        if (isSubtypeOfType(typeElement.getSuperclass(), str)) {
            return true;
        }
        Iterator it = typeElement.getInterfaces().iterator();
        while (it.hasNext()) {
            if (isSubtypeOfType((TypeMirror) it.next(), str)) {
                return true;
            }
        }
        return false;
    }

    private boolean isValidForGeneratedCode(Class<? extends Annotation> cls, String str, Element element) {
        boolean z;
        TypeElement enclosingElement = element.getEnclosingElement();
        Set modifiers = element.getModifiers();
        if (modifiers.contains(Modifier.PRIVATE) || modifiers.contains(Modifier.STATIC)) {
            error(element, "@%s %s must not be private or static. (%s.%s)", cls.getSimpleName(), str, enclosingElement.getQualifiedName(), element.getSimpleName());
            z = true;
        } else {
            z = false;
        }
        if (enclosingElement.getKind() != ElementKind.CLASS) {
            error(enclosingElement, "@%s %s may only be contained in classes. (%s.%s)", cls.getSimpleName(), str, enclosingElement.getQualifiedName(), element.getSimpleName());
            z = true;
        }
        if (!enclosingElement.getModifiers().contains(Modifier.PRIVATE)) {
            return z;
        }
        error(enclosingElement, "@%s %s may not be contained in private classes. (%s.%s)", cls.getSimpleName(), str, enclosingElement.getQualifiedName(), element.getSimpleName());
        return true;
    }

    private void parseInjectView(Element element, Map<TypeElement, lu3> map, Set<String> set) {
        boolean z;
        TypeElement typeElement = (TypeElement) element.getEnclosingElement();
        TypeMirror typeMirrorAsType = element.asType();
        if (typeMirrorAsType instanceof TypeVariable) {
            typeMirrorAsType = ((TypeVariable) typeMirrorAsType).getUpperBound();
        }
        if (isSubtypeOfType(typeMirrorAsType, VIEW_TYPE)) {
            z = false;
        } else {
            error(element, "@InjectView fields must extend from View. (%s.%s)", typeElement.getQualifiedName(), element.getSimpleName());
            z = true;
        }
        boolean zIsValidForGeneratedCode = z | isValidForGeneratedCode(InjectView.class, "fields", element) | isBindingInWrongPackage(InjectView.class, element);
        if (element.getAnnotation(InjectViews.class) != null) {
            error(element, "Only one of @InjectView and @InjectViews is allowed. (%s.%s)", typeElement.getQualifiedName(), element.getSimpleName());
            zIsValidForGeneratedCode = true;
        }
        if (zIsValidForGeneratedCode) {
            return;
        }
        String string = element.getSimpleName().toString();
        getOrCreateTargetClass(map, typeElement).c(((InjectView) element.getAnnotation(InjectView.class)).value()).b.add(new wt3(string, typeMirrorAsType.toString(), element.getAnnotation(Optional.class) == null));
        set.add(typeElement.toString());
    }

    private void parseInjectViews(Element element, Map<TypeElement, lu3> map, Set<String> set) {
        boolean z;
        int i;
        TypeElement typeElement = (TypeElement) element.getEnclosingElement();
        ArrayType arrayTypeAsType = element.asType();
        String strDoubleErasure = doubleErasure(arrayTypeAsType);
        TypeMirror upperBound = null;
        if (arrayTypeAsType.getKind() == TypeKind.ARRAY) {
            upperBound = arrayTypeAsType.getComponentType();
            z = false;
            i = 1;
        } else if (LIST_TYPE.equals(strDoubleErasure)) {
            List typeArguments = ((DeclaredType) arrayTypeAsType).getTypeArguments();
            if (typeArguments.size() != 1) {
                error(element, "@InjectViews List must have a generic component. (%s.%s)", typeElement.getQualifiedName(), element.getSimpleName());
                z = true;
            } else {
                upperBound = (TypeMirror) typeArguments.get(0);
                z = false;
            }
            i = 2;
        } else {
            error(element, "@InjectViews must be a List or array. (%s.%s)", typeElement.getQualifiedName(), element.getSimpleName());
            z = true;
            i = 0;
        }
        if (upperBound instanceof TypeVariable) {
            upperBound = ((TypeVariable) upperBound).getUpperBound();
        }
        if (upperBound != null && !isSubtypeOfType(upperBound, VIEW_TYPE)) {
            error(element, "@InjectViews type must extend from View. (%s.%s)", typeElement.getQualifiedName(), element.getSimpleName());
            z = true;
        }
        if ((z | isValidForGeneratedCode(InjectViews.class, "fields", element)) || isBindingInWrongPackage(InjectViews.class, element)) {
            return;
        }
        String string = element.getSimpleName().toString();
        int[] iArrValue = ((InjectViews) element.getAnnotation(InjectViews.class)).value();
        if (iArrValue.length == 0) {
            error(element, "@InjectViews must specify at least one ID. (%s.%s)", typeElement.getQualifiedName(), element.getSimpleName());
            return;
        }
        getOrCreateTargetClass(map, typeElement).b.put(new c50(string, upperBound.toString(), i, element.getAnnotation(Optional.class) == null), iArrValue);
        set.add(typeElement.toString());
    }

    /* JADX WARN: Type inference failed for: r10v13, types: [java.util.LinkedHashMap, java.util.Map<butterknife.internal.ListenerClass, java.util.Map<butterknife.internal.ListenerMethod, yt1>>] */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.util.LinkedHashMap, java.util.Map<butterknife.internal.ListenerClass, java.util.Map<butterknife.internal.ListenerMethod, yt1>>] */
    private void parseListenerAnnotation(Class<? extends Annotation> cls, Element element, Map<TypeElement, lu3> map, Set<String> set) throws NoSuchMethodException {
        ListenerMethod listenerMethod;
        ListenerClass listenerClass;
        boolean z;
        if (!(element instanceof ExecutableElement) || element.getKind() != ElementKind.METHOD) {
            throw new IllegalStateException(String.format("@%s annotation must be on a method.", cls.getSimpleName()));
        }
        ExecutableElement executableElement = (ExecutableElement) element;
        TypeElement typeElement = (TypeElement) element.getEnclosingElement();
        Annotation annotation = element.getAnnotation(cls);
        Method declaredMethod = cls.getDeclaredMethod("value", new Class[0]);
        if (declaredMethod.getReturnType() != int[].class) {
            throw new IllegalStateException(String.format("@%s annotation value() type not int[].", cls));
        }
        int[] iArr = (int[]) declaredMethod.invoke(annotation, new Object[0]);
        String string = executableElement.getSimpleName().toString();
        boolean z2 = element.getAnnotation(Optional.class) == null;
        boolean zIsValidForGeneratedCode = isValidForGeneratedCode(cls, "methods", element) | isBindingInWrongPackage(cls, element);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i : iArr) {
            if (!linkedHashSet.add(Integer.valueOf(i))) {
                error(element, "@%s annotation for method contains duplicate ID %d. (%s.%s)", cls.getSimpleName(), Integer.valueOf(i), typeElement.getQualifiedName(), element.getSimpleName());
                zIsValidForGeneratedCode = true;
            }
        }
        ListenerClass listenerClass2 = (ListenerClass) cls.getAnnotation(ListenerClass.class);
        if (listenerClass2 == null) {
            throw new IllegalStateException(String.format("No @%s defined on @%s.", "ListenerClass", cls.getSimpleName()));
        }
        ListenerMethod[] listenerMethodArrMethod = listenerClass2.method();
        if (listenerMethodArrMethod.length > 1) {
            throw new IllegalStateException(String.format("Multiple listener methods specified on @%s.", cls.getSimpleName()));
        }
        if (listenerMethodArrMethod.length != 1) {
            Enum r6 = (Enum) cls.getDeclaredMethod("callback", new Class[0]).invoke(annotation, new Object[0]);
            ListenerMethod listenerMethod2 = (ListenerMethod) r6.getDeclaringClass().getField(r6.name()).getAnnotation(ListenerMethod.class);
            if (listenerMethod2 == null) {
                throw new IllegalStateException(String.format("No @%s defined on @%s's %s.%s.", "ListenerMethod", cls.getSimpleName(), r6.getDeclaringClass().getSimpleName(), r6.name()));
            }
            listenerMethod = listenerMethod2;
        } else {
            if (listenerClass2.callbacks() != ListenerClass.NONE.class) {
                throw new IllegalStateException(String.format("Both method() and callback() defined on @%s.", cls.getSimpleName()));
            }
            listenerMethod = listenerMethodArrMethod[0];
        }
        List parameters = executableElement.getParameters();
        if (parameters.size() > listenerMethod.parameters().length) {
            error(element, "@%s methods can have at most %s parameter(s). (%s.%s)", cls.getSimpleName(), Integer.valueOf(listenerMethod.parameters().length), typeElement.getQualifiedName(), element.getSimpleName());
            zIsValidForGeneratedCode = true;
        }
        TypeMirror returnType = executableElement.getReturnType();
        if (returnType instanceof TypeVariable) {
            returnType = ((TypeVariable) returnType).getUpperBound();
        }
        if (!returnType.toString().equals(listenerMethod.returnType())) {
            error(element, "@%s methods must have a '%s' return type. (%s.%s)", cls.getSimpleName(), listenerMethod.returnType(), typeElement.getQualifiedName(), element.getSimpleName());
            zIsValidForGeneratedCode = true;
        }
        if (zIsValidForGeneratedCode) {
            return;
        }
        se2[] se2VarArr = se2.c;
        if (parameters.isEmpty()) {
            listenerClass = listenerClass2;
        } else {
            int size = parameters.size();
            se2[] se2VarArr2 = new se2[size];
            BitSet bitSet = new BitSet(parameters.size());
            String[] strArrParameters = listenerMethod.parameters();
            int i2 = 0;
            while (i2 < parameters.size()) {
                TypeMirror typeMirrorAsType = ((VariableElement) parameters.get(i2)).asType();
                if (typeMirrorAsType instanceof TypeVariable) {
                    typeMirrorAsType = ((TypeVariable) typeMirrorAsType).getUpperBound();
                }
                int i3 = 0;
                ListenerClass listenerClass3 = listenerClass2;
                while (true) {
                    if (i3 >= strArrParameters.length) {
                        break;
                    }
                    if (!bitSet.get(i3) && isSubtypeOfType(typeMirrorAsType, strArrParameters[i3])) {
                        se2VarArr2[i2] = new se2(i3, typeMirrorAsType.toString());
                        bitSet.set(i3);
                        break;
                    }
                    i3++;
                }
                if (se2VarArr2[i2] == null) {
                    StringBuilder sbA = p12.a("Unable to match @");
                    sbA.append(cls.getSimpleName());
                    sbA.append(" method arguments. (");
                    sbA.append((CharSequence) typeElement.getQualifiedName());
                    sbA.append('.');
                    sbA.append((CharSequence) element.getSimpleName());
                    sbA.append(')');
                    int i4 = 0;
                    while (i4 < size) {
                        se2 se2Var = se2VarArr2[i4];
                        sbA.append("\n\n  Parameter #");
                        int i5 = i4 + 1;
                        sbA.append(i5);
                        sbA.append(": ");
                        sbA.append(((VariableElement) parameters.get(i4)).asType().toString());
                        sbA.append("\n    ");
                        if (se2Var == null) {
                            sbA.append("did not match any listener parameters");
                        } else {
                            sbA.append("matched listener parameter #");
                            sbA.append(se2Var.a + 1);
                            sbA.append(": ");
                            sbA.append(se2Var.b);
                        }
                        i4 = i5;
                    }
                    sbA.append("\n\nMethods may have up to ");
                    sbA.append(listenerMethod.parameters().length);
                    sbA.append(" parameter(s):\n");
                    for (String str : listenerMethod.parameters()) {
                        sbA.append("\n  ");
                        sbA.append(str);
                    }
                    sbA.append("\n\nThese may be listed in any order but will be searched for from top to bottom.");
                    error(executableElement, sbA.toString(), new Object[0]);
                    return;
                }
                i2++;
                listenerClass2 = listenerClass3;
            }
            listenerClass = listenerClass2;
            se2VarArr = se2VarArr2;
        }
        yt1 yt1Var = new yt1(string, Arrays.asList(se2VarArr), z2);
        lu3 orCreateTargetClass = getOrCreateTargetClass(map, typeElement);
        int length = iArr.length;
        int i6 = 0;
        while (i6 < length) {
            int i7 = iArr[i6];
            ku3 ku3VarC = orCreateTargetClass.c(i7);
            ListenerClass listenerClass4 = listenerClass;
            Map map2 = (Map) ku3VarC.c.get(listenerClass4);
            if (map2 != null && map2.containsKey(listenerMethod)) {
                z = false;
            } else {
                Map<ListenerMethod, yt1> linkedHashMap = (Map) ku3VarC.c.get(listenerClass4);
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>();
                    ku3VarC.c.put(listenerClass4, linkedHashMap);
                }
                yt1 yt1Var2 = linkedHashMap.get(listenerMethod);
                if (yt1Var2 != null) {
                    StringBuilder sbA2 = p12.a("View ");
                    sbA2.append(ku3VarC.a);
                    sbA2.append(" already has listener binding for ");
                    sbA2.append(listenerClass4.type());
                    sbA2.append(".");
                    sbA2.append(listenerMethod.name());
                    sbA2.append(" on ");
                    sbA2.append(yt1Var2.getDescription());
                    throw new IllegalStateException(sbA2.toString());
                }
                linkedHashMap.put(listenerMethod, yt1Var);
                z = true;
            }
            if (!z) {
                error(element, "Multiple @%s methods declared for ID %s in %s.", cls.getSimpleName(), Integer.valueOf(i7), typeElement.getQualifiedName());
                return;
            } else {
                i6++;
                listenerClass = listenerClass4;
            }
        }
        set.add(typeElement.toString());
    }

    public Set<String> getSupportedAnnotationTypes() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(InjectView.class.getCanonicalName());
        linkedHashSet.add(InjectViews.class.getCanonicalName());
        Iterator<Class<? extends Annotation>> it = LISTENERS.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(it.next().getCanonicalName());
        }
        return linkedHashSet;
    }

    public SourceVersion getSupportedSourceVersion() {
        return SourceVersion.latestSupported();
    }

    public synchronized void init(ProcessingEnvironment processingEnvironment) {
        super.init(processingEnvironment);
        this.elementUtils = processingEnvironment.getElementUtils();
        this.typeUtils = processingEnvironment.getTypeUtils();
        this.filer = processingEnvironment.getFiler();
    }

    public boolean process(Set<? extends TypeElement> set, RoundEnvironment roundEnvironment) {
        for (Map.Entry<TypeElement, lu3> entry : findAndParseTargets(roundEnvironment).entrySet()) {
            Element element = (TypeElement) entry.getKey();
            lu3 value = entry.getValue();
            try {
                Writer writerOpenWriter = this.filer.createSourceFile(value.c + "." + value.d, new Element[]{element}).openWriter();
                writerOpenWriter.write(value.a());
                writerOpenWriter.flush();
                writerOpenWriter.close();
            } catch (IOException e) {
                error(element, "Unable to write injector for type %s: %s", element, e.getMessage());
            }
        }
        return true;
    }
}
