package kotlin.reflect.jvm.internal;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: ReflectKParameter.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/reflect/jvm/internal/ReflectKParameter;", "Lkotlin/reflect/KParameter;", "<init>", "()V", "kotlin-reflection"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReflectKParameter implements KParameter {
    public final Lazy annotations$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new ReflectKParameter$$Lambda$0(this, 0));

    /* JADX INFO: Access modifiers changed from: private */
    public static final List annotations_delegate$lambda$0(ReflectKParameter reflectKParameter) {
        List listEmptyList;
        JavaParameter javaParameter = ReflectKParameterKt.getJavaParameter(reflectKParameter);
        Executable executable = javaParameter != null ? javaParameter.callable : null;
        if (executable instanceof Method) {
            Annotation[] annotationArr = ((Method) executable).getParameterAnnotations()[javaParameter.index];
            Intrinsics.checkNotNullExpressionValue(annotationArr, "get(...)");
            listEmptyList = ArraysKt___ArraysKt.toList(annotationArr);
        } else if (executable instanceof Constructor) {
            Annotation[] annotationArr2 = ((Constructor) executable).getParameterAnnotations()[javaParameter.index];
            Intrinsics.checkNotNullExpressionValue(annotationArr2, "get(...)");
            listEmptyList = ArraysKt___ArraysKt.toList(annotationArr2);
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return UtilKt.unwrapKotlinRepeatableAnnotations(listEmptyList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ReflectKParameter)) {
            return false;
        }
        ReflectKParameter reflectKParameter = (ReflectKParameter) obj;
        return Intrinsics.areEqual(getCallable(), reflectKParameter.getCallable()) && getIndex() == reflectKParameter.getIndex();
    }

    @Override // kotlin.reflect.KAnnotatedElement
    public List<Annotation> getAnnotations() {
        return (List) this.annotations$delegate.getValue();
    }

    public abstract ReflectKCallable<?> getCallable();

    public abstract boolean getDeclaresDefaultValue();

    public final int hashCode() {
        return Integer.hashCode(getIndex()) + (getCallable().hashCode() * 31);
    }

    public final String toString() {
        String strRenderFunction;
        ReflectionObjectRenderer.INSTANCE.getClass();
        Intrinsics.checkNotNullParameter(this, "parameter");
        StringBuilder sb = new StringBuilder();
        int i2 = ReflectionObjectRenderer.WhenMappings.$EnumSwitchMapping$0[getKind().ordinal()];
        if (i2 == 1) {
            sb.append("instance parameter");
        } else if (i2 == 2) {
            sb.append("context parameter " + getName());
        } else if (i2 == 3) {
            sb.append("extension receiver parameter");
        } else {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            sb.append("parameter #" + getIndex() + ' ' + getName());
        }
        sb.append(" of ");
        ReflectKCallable<?> callable = getCallable();
        if (callable instanceof KProperty) {
            strRenderFunction = ReflectionObjectRenderer.renderProperty((KProperty) callable);
        } else {
            if (!(callable instanceof KFunction)) {
                throw new IllegalStateException(("Illegal callable: " + callable).toString());
            }
            strRenderFunction = ReflectionObjectRenderer.renderFunction((KFunction) callable);
        }
        sb.append(strRenderFunction);
        return sb.toString();
    }
}
