package dagger.internal;

import androidx.camera.core.impl.utils.ExifAttribute$$ExternalSyntheticOutline0;
import androidx.camera.video.Recorder$RecordingRecord$$ExternalSyntheticOutline0;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import dagger.Lazy;
import dagger.MembersInjector;
import java.lang.annotation.Annotation;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Set;
import javax.inject.Qualifier;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes19.dex */
public final class Keys {
    private static final String PROVIDER_PREFIX = javax.inject.Provider.class.getCanonicalName() + "<";
    private static final String MEMBERS_INJECTOR_PREFIX = MembersInjector.class.getCanonicalName() + "<";
    private static final String LAZY_PREFIX = Lazy.class.getCanonicalName() + "<";
    private static final String SET_PREFIX = Set.class.getCanonicalName() + "<";
    private static final Memoizer<Class<? extends Annotation>, Boolean> IS_QUALIFIER_ANNOTATION = new Memoizer<Class<? extends Annotation>, Boolean>() { // from class: dagger.internal.Keys.1
        @Override // dagger.internal.Memoizer
        public Boolean create(Class<? extends Annotation> cls) {
            return Boolean.valueOf(cls.isAnnotationPresent(Qualifier.class));
        }
    };

    private static Type boxIfPrimitive(Type type) {
        if (type == Byte.TYPE) {
            return Byte.class;
        }
        if (type == Short.TYPE) {
            return Short.class;
        }
        if (type == Integer.TYPE) {
            return Integer.class;
        }
        if (type == Long.TYPE) {
            return Long.class;
        }
        if (type == Character.TYPE) {
            return Character.class;
        }
        if (type == Boolean.TYPE) {
            return Boolean.class;
        }
        if (type == Float.TYPE) {
            return Float.class;
        }
        if (type == Double.TYPE) {
            return Double.class;
        }
        return type == Void.TYPE ? Void.class : type;
    }

    private static String extractKey(String str, int i2, String str2, String str3) {
        StringBuilder sbM = Recorder$RecordingRecord$$ExternalSyntheticOutline0.m(str2);
        sbM.append(str.substring(str3.length() + i2, str.length() - 1));
        return sbM.toString();
    }

    private static Annotation extractQualifier(Annotation[] annotationArr, Object obj) {
        Annotation annotation = null;
        for (Annotation annotation2 : annotationArr) {
            if (IS_QUALIFIER_ANNOTATION.get(annotation2.annotationType()).booleanValue()) {
                if (annotation != null) {
                    throw new IllegalArgumentException(PendingValue$$ExternalSyntheticOutline0.m(obj, "Too many qualifier annotations on "));
                }
                annotation = annotation2;
            }
        }
        return annotation;
    }

    public static String get(Type type) {
        return get(type, null);
    }

    private static String get(Type type, Annotation annotation) {
        Type typeBoxIfPrimitive = boxIfPrimitive(type);
        if (annotation == null && (typeBoxIfPrimitive instanceof Class)) {
            Class cls = (Class) typeBoxIfPrimitive;
            if (!cls.isArray()) {
                return cls.getName();
            }
        }
        StringBuilder sb = new StringBuilder();
        if (annotation != null) {
            sb.append(annotation);
            sb.append("/");
        }
        typeToString(typeBoxIfPrimitive, sb, true);
        return sb.toString();
    }

    public static String get(Type type, Annotation[] annotationArr, Object obj) {
        return get(type, extractQualifier(annotationArr, obj));
    }

    public static String getBuiltInBindingsKey(String str) {
        int iStartOfType = startOfType(str);
        String str2 = PROVIDER_PREFIX;
        if (substringStartsWith(str, iStartOfType, str2)) {
            return extractKey(str, iStartOfType, str.substring(0, iStartOfType), str2);
        }
        String str3 = MEMBERS_INJECTOR_PREFIX;
        if (substringStartsWith(str, iStartOfType, str3)) {
            return extractKey(str, iStartOfType, "members/", str3);
        }
        return null;
    }

    public static String getClassName(String str) {
        int iLastIndexOf = (str.startsWith("@") || str.startsWith("members/")) ? str.lastIndexOf(47) + 1 : 0;
        if (str.indexOf(60, iLastIndexOf) == -1 && str.indexOf(91, iLastIndexOf) == -1) {
            return str.substring(iLastIndexOf);
        }
        return null;
    }

    public static String getLazyKey(String str) {
        int iStartOfType = startOfType(str);
        String str2 = LAZY_PREFIX;
        if (substringStartsWith(str, iStartOfType, str2)) {
            return extractKey(str, iStartOfType, str.substring(0, iStartOfType), str2);
        }
        return null;
    }

    public static String getMembersKey(Class<?> cls) {
        return "members/".concat(cls.getName());
    }

    public static String getSetKey(Type type, Annotation[] annotationArr, Object obj) {
        Annotation annotationExtractQualifier = extractQualifier(annotationArr, obj);
        Type typeBoxIfPrimitive = boxIfPrimitive(type);
        StringBuilder sb = new StringBuilder();
        if (annotationExtractQualifier != null) {
            sb.append(annotationExtractQualifier);
            sb.append("/");
        }
        sb.append(SET_PREFIX);
        typeToString(typeBoxIfPrimitive, sb, true);
        sb.append(">");
        return sb.toString();
    }

    public static boolean isAnnotated(String str) {
        return str.startsWith("@");
    }

    public static boolean isPlatformType(String str) {
        return str.startsWith("java.") || str.startsWith("javax.") || str.startsWith("android.");
    }

    private static int startOfType(String str) {
        if (str.startsWith("@")) {
            return str.lastIndexOf(47) + 1;
        }
        return 0;
    }

    private static boolean substringStartsWith(String str, int i2, String str2) {
        return str.regionMatches(i2, str2, 0, str2.length());
    }

    private static void typeToString(Type type, StringBuilder sb, boolean z2) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (cls.isArray()) {
                typeToString(cls.getComponentType(), sb, false);
                sb.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                return;
            } else if (!cls.isPrimitive()) {
                sb.append(cls.getName());
                return;
            } else {
                if (z2) {
                    throw new UnsupportedOperationException("Uninjectable type ".concat(cls.getName()));
                }
                sb.append(cls.getName());
                return;
            }
        }
        if (!(type instanceof ParameterizedType)) {
            if (!(type instanceof GenericArrayType)) {
                throw new UnsupportedOperationException(ExifAttribute$$ExternalSyntheticOutline0.m("Uninjectable type ", type));
            }
            typeToString(((GenericArrayType) type).getGenericComponentType(), sb, false);
            sb.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        typeToString(parameterizedType.getRawType(), sb, true);
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        sb.append("<");
        for (int i2 = 0; i2 < actualTypeArguments.length; i2++) {
            if (i2 != 0) {
                sb.append(", ");
            }
            typeToString(actualTypeArguments[i2], sb, true);
        }
        sb.append(">");
    }
}
