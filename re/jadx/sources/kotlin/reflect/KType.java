package kotlin.reflect;

import java.util.List;

/* JADX INFO: compiled from: KType.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface KType extends KAnnotatedElement {
    List<KTypeProjection> getArguments();

    KClassifier getClassifier();

    boolean isMarkedNullable();
}
