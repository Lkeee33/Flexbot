package com.google.inject;

import com.google.common.base.Preconditions;
import com.google.inject.internal.Annotations;
import com.google.inject.internal.MoreTypes;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes15.dex */
public class Key<T> {
    public final AnnotationStrategy annotationStrategy;
    public final int hashCode;
    public String toString;
    public final TypeLiteral<T> typeLiteral;

    public static class AnnotationInstanceStrategy implements AnnotationStrategy {
        public final Annotation annotation;

        public AnnotationInstanceStrategy(Annotation annotation) {
            this.annotation = (Annotation) Preconditions.checkNotNull(annotation, "annotation");
        }

        public final boolean equals(Object obj) {
            if (obj instanceof AnnotationInstanceStrategy) {
                return this.annotation.equals(((AnnotationInstanceStrategy) obj).annotation);
            }
            return false;
        }

        @Override // com.google.inject.Key.AnnotationStrategy
        public final Annotation getAnnotation() {
            return this.annotation;
        }

        @Override // com.google.inject.Key.AnnotationStrategy
        public final Class<? extends Annotation> getAnnotationType() {
            return this.annotation.annotationType();
        }

        public final int hashCode() {
            return this.annotation.hashCode();
        }

        public final String toString() {
            return this.annotation.toString();
        }
    }

    public interface AnnotationStrategy {
        Annotation getAnnotation();

        Class<? extends Annotation> getAnnotationType();
    }

    public static class AnnotationTypeStrategy implements AnnotationStrategy {
        public final Annotation annotation;
        public final Class<? extends Annotation> annotationType;

        public AnnotationTypeStrategy(Class<? extends Annotation> cls, Annotation annotation) {
            this.annotationType = (Class) Preconditions.checkNotNull(cls, "annotation type");
            this.annotation = annotation;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof AnnotationTypeStrategy) {
                return this.annotationType.equals(((AnnotationTypeStrategy) obj).annotationType);
            }
            return false;
        }

        @Override // com.google.inject.Key.AnnotationStrategy
        public final Annotation getAnnotation() {
            return this.annotation;
        }

        @Override // com.google.inject.Key.AnnotationStrategy
        public final Class<? extends Annotation> getAnnotationType() {
            return this.annotationType;
        }

        public final int hashCode() {
            return this.annotationType.hashCode();
        }

        public final String toString() {
            return "@".concat(this.annotationType.getName());
        }
    }

    public enum NullAnnotationStrategy implements AnnotationStrategy {
        INSTANCE;

        @Override // com.google.inject.Key.AnnotationStrategy
        public Annotation getAnnotation() {
            return null;
        }

        @Override // com.google.inject.Key.AnnotationStrategy
        public Class<? extends Annotation> getAnnotationType() {
            return null;
        }

        public boolean hasAttributes() {
            return false;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "[none]";
        }

        public AnnotationStrategy withoutAttributes() {
            throw new UnsupportedOperationException("Key already has no attributes.");
        }
    }

    public Key() {
        NullAnnotationStrategy nullAnnotationStrategy = NullAnnotationStrategy.INSTANCE;
        this.annotationStrategy = nullAnnotationStrategy;
        TypeLiteral<T> typeLiteralCanonicalizeForKey = MoreTypes.canonicalizeForKey(TypeLiteral.fromSuperclassTypeParameter(getClass()));
        this.typeLiteral = typeLiteralCanonicalizeForKey;
        this.hashCode = nullAnnotationStrategy.hashCode() + (typeLiteralCanonicalizeForKey.hashCode * 31);
    }

    public Key(TypeLiteral<T> typeLiteral, AnnotationStrategy annotationStrategy) {
        this.annotationStrategy = annotationStrategy;
        TypeLiteral<T> typeLiteralCanonicalizeForKey = MoreTypes.canonicalizeForKey(typeLiteral);
        this.typeLiteral = typeLiteralCanonicalizeForKey;
        this.hashCode = annotationStrategy.hashCode() + (typeLiteralCanonicalizeForKey.hashCode * 31);
    }

    public Key(Type type, AnnotationStrategy annotationStrategy) {
        this.annotationStrategy = annotationStrategy;
        TypeLiteral<T> typeLiteralCanonicalizeForKey = MoreTypes.canonicalizeForKey(TypeLiteral.get(type));
        this.typeLiteral = typeLiteralCanonicalizeForKey;
        this.hashCode = annotationStrategy.hashCode() + (typeLiteralCanonicalizeForKey.hashCode * 31);
    }

    private static void ensureIsBindingAnnotation(Class<? extends Annotation> cls) {
        Preconditions.checkArgument(Annotations.isBindingAnnotation(cls), "%s is not a binding annotation. Please annotate it with @BindingAnnotation.", cls.getName());
    }

    private static void ensureRetainedAtRuntime(Class<? extends Annotation> cls) {
        Preconditions.checkArgument(Annotations.isRetainedAtRuntime(cls), "%s is not retained at runtime. Please annotate it with @Retention(RUNTIME).", cls.getName());
    }

    public static <T> Key<T> get(TypeLiteral<T> typeLiteral) {
        return new Key<>(typeLiteral, NullAnnotationStrategy.INSTANCE);
    }

    public static <T> Key<T> get(TypeLiteral<T> typeLiteral, Class<? extends Annotation> cls) {
        return new Key<>(typeLiteral, strategyFor(cls));
    }

    public static <T> Key<T> get(TypeLiteral<T> typeLiteral, Annotation annotation) {
        return new Key<>(typeLiteral, strategyFor(annotation));
    }

    public static <T> Key<T> get(Class<T> cls) {
        return new Key<>(cls, NullAnnotationStrategy.INSTANCE);
    }

    public static <T> Key<T> get(Class<T> cls, AnnotationStrategy annotationStrategy) {
        return new Key<>(cls, annotationStrategy);
    }

    public static <T> Key<T> get(Class<T> cls, Class<? extends Annotation> cls2) {
        return new Key<>(cls, strategyFor(cls2));
    }

    public static <T> Key<T> get(Class<T> cls, Annotation annotation) {
        return new Key<>(cls, strategyFor(annotation));
    }

    public static Key<?> get(Type type) {
        return new Key<>(type, NullAnnotationStrategy.INSTANCE);
    }

    public static Key<?> get(Type type, Class<? extends Annotation> cls) {
        return new Key<>(type, strategyFor(cls));
    }

    public static Key<?> get(Type type, Annotation annotation) {
        return new Key<>(type, strategyFor(annotation));
    }

    public static AnnotationStrategy strategyFor(Class<? extends Annotation> cls) {
        Class<? extends Annotation> clsCanonicalizeIfNamed = Annotations.canonicalizeIfNamed(cls);
        if (Annotations.isAllDefaultMethods(clsCanonicalizeIfNamed)) {
            return strategyFor(Annotations.generateAnnotation(clsCanonicalizeIfNamed));
        }
        Preconditions.checkNotNull(clsCanonicalizeIfNamed, "annotation type");
        ensureRetainedAtRuntime(clsCanonicalizeIfNamed);
        ensureIsBindingAnnotation(clsCanonicalizeIfNamed);
        return new AnnotationTypeStrategy(clsCanonicalizeIfNamed, null);
    }

    public static AnnotationStrategy strategyFor(Annotation annotation) {
        Preconditions.checkNotNull(annotation, "annotation");
        Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
        ensureRetainedAtRuntime(clsAnnotationType);
        ensureIsBindingAnnotation(clsAnnotationType);
        return Annotations.isMarker(clsAnnotationType) ? new AnnotationTypeStrategy(clsAnnotationType, annotation) : new AnnotationInstanceStrategy(Annotations.canonicalizeIfNamed(annotation));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Key)) {
            return false;
        }
        Key key = (Key) obj;
        return this.annotationStrategy.equals(key.annotationStrategy) && this.typeLiteral.equals(key.typeLiteral);
    }

    public final int hashCode() {
        return this.hashCode;
    }

    public final String toString() {
        String str = this.toString;
        if (str != null) {
            return str;
        }
        String str2 = "Key[type=" + this.typeLiteral + ", annotation=" + this.annotationStrategy + AbstractJsonLexerKt.END_LIST;
        this.toString = str2;
        return str2;
    }
}
