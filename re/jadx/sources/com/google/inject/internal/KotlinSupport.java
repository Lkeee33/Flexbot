package com.google.inject.internal;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes15.dex */
public final class KotlinSupport {

    public static class KotlinSupportHolder {
        static final KotlinSupportInterface INSTANCE = KotlinSupport.loadKotlinSupport();

        private KotlinSupportHolder() {
        }
    }

    public static class KotlinUnsupported implements KotlinSupportInterface {
        static final Annotation[] NO_ANNOTATIONS = new Annotation[0];
        static final Predicate<Integer> FALSE_PREDICATE = new KotlinSupport$KotlinUnsupported$$ExternalSyntheticLambda0();

        private KotlinUnsupported() {
        }

        public /* synthetic */ KotlinUnsupported(int i2) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$static$0(Integer num) {
            return false;
        }

        @Override // com.google.inject.internal.KotlinSupportInterface
        public final Annotation[] getAnnotations() {
            return NO_ANNOTATIONS;
        }

        @Override // com.google.inject.internal.KotlinSupportInterface
        public final Predicate getIsParameterKotlinNullablePredicate() {
            return FALSE_PREDICATE;
        }

        @Override // com.google.inject.internal.KotlinSupportInterface
        public final Predicate getIsParameterKotlinNullablePredicate$1() {
            return FALSE_PREDICATE;
        }
    }

    private KotlinSupport() {
    }

    public static KotlinSupportInterface getInstance() {
        return KotlinSupportHolder.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static KotlinSupportInterface loadKotlinSupport() {
        try {
            Field field = Class.forName("com.google.inject.kotlin.KotlinSupportImpl").getField("INSTANCE");
            field.setAccessible(true);
            return (KotlinSupportInterface) field.get(null);
        } catch (ReflectiveOperationException unused) {
            return new KotlinUnsupported(0);
        }
    }
}
