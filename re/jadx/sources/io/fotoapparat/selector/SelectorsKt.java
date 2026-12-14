package io.fotoapparat.selector;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;

/* JADX INFO: compiled from: Selectors.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class SelectorsKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: io.fotoapparat.selector.SelectorsKt$highest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Selectors.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "", "p1", "", "invoke", "(Ljava/lang/Iterable;)Ljava/lang/Comparable;"}, k = 3, mv = {1, 1, 13})
    public static final class C34381<T> extends FunctionReference implements Function1<Iterable<? extends T>, T> {
        public static final C34381 INSTANCE = new C34381();

        public C34381() {
            super(1);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "max";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinPackage(CollectionsKt.class, "fotoapparat_release");
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "max(Ljava/lang/Iterable;)Ljava/lang/Comparable;";
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Iterable p1 = (Iterable) obj;
            Intrinsics.checkParameterIsNotNull(p1, "p1");
            return CollectionsKt___CollectionsJvmKt.max(p1);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: io.fotoapparat.selector.SelectorsKt$lowest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Selectors.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "", "p1", "", "invoke", "(Ljava/lang/Iterable;)Ljava/lang/Comparable;"}, k = 3, mv = {1, 1, 13})
    public static final class C34391<T> extends FunctionReference implements Function1<Iterable<? extends T>, T> {
        public static final C34391 INSTANCE = new C34391();

        public C34391() {
            super(1);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "min";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinPackage(CollectionsKt.class, "fotoapparat_release");
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "min(Ljava/lang/Iterable;)Ljava/lang/Comparable;";
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Iterable p1 = (Iterable) obj;
            Intrinsics.checkParameterIsNotNull(p1, "p1");
            return CollectionsKt___CollectionsJvmKt.min(p1);
        }
    }

    public static final <T> Function1<Iterable<? extends T>, T> filtered(final Function1<? super Iterable<? extends T>, ? extends T> selector, final Function1<? super T, Boolean> predicate) {
        Intrinsics.checkParameterIsNotNull(selector, "selector");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        return new Function1<Iterable<? extends T>, T>() { // from class: io.fotoapparat.selector.SelectorsKt.filtered.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Iterable receiver$0 = (Iterable) obj;
                Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
                ArrayList arrayList = new ArrayList();
                for (T t2 : receiver$0) {
                    if (((Boolean) predicate.invoke(t2)).booleanValue()) {
                        arrayList.add(t2);
                    }
                }
                return selector.invoke(arrayList);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T, R> R findNonNull(T[] tArr, Function1<? super T, ? extends R> function1) {
        for (T t2 : tArr) {
            R rInvoke = function1.invoke(t2);
            if (rInvoke != null) {
                return rInvoke;
            }
        }
        return null;
    }

    @SafeVarargs
    public static final <Input, Output> Function1<Input, Output> firstAvailable(final Function1<? super Input, ? extends Output>... functions) {
        Intrinsics.checkParameterIsNotNull(functions, "functions");
        return new Function1<Input, Output>() { // from class: io.fotoapparat.selector.SelectorsKt.firstAvailable.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Output invoke(final Input input) {
                return (Output) SelectorsKt.findNonNull(functions, new Function1<Function1<? super Input, ? extends Output>, Output>() { // from class: io.fotoapparat.selector.SelectorsKt.firstAvailable.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Function1 it = (Function1) obj;
                        Intrinsics.checkParameterIsNotNull(it, "it");
                        return it.invoke(input);
                    }
                });
            }
        };
    }

    public static final <T extends Comparable<? super T>> Function1<Iterable<? extends T>, T> highest() {
        return C34381.INSTANCE;
    }

    public static final <T extends Comparable<? super T>> Function1<Iterable<? extends T>, T> lowest() {
        return C34391.INSTANCE;
    }

    public static final <T> Function1<Iterable<? extends T>, T> nothing() {
        return new Function1() { // from class: io.fotoapparat.selector.SelectorsKt.nothing.1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Iterable receiver$0 = (Iterable) obj;
                Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
                return null;
            }
        };
    }

    public static final <T> Function1<Iterable<? extends T>, T> single(final T t2) {
        return new Function1<Iterable<? extends T>, T>() { // from class: io.fotoapparat.selector.SelectorsKt.single.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Iterable receiver$0 = (Iterable) obj;
                Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
                for (T t3 : receiver$0) {
                    if (Intrinsics.areEqual(t3, t2)) {
                        return t3;
                    }
                }
                return null;
            }
        };
    }
}
