package kotlinx.serialization.descriptors;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: SerialDescriptor.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bg\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "kotlinx-serialization-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SerialDescriptor {
    static List access$getAnnotations$jd(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return CollectionsKt__CollectionsKt.emptyList();
    }

    static /* synthetic */ boolean access$isInline$jd(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return false;
    }

    static /* synthetic */ boolean access$isNullable$jd(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return false;
    }

    default List<Annotation> getAnnotations() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    List<Annotation> getElementAnnotations(int i2);

    SerialDescriptor getElementDescriptor(int i2);

    int getElementIndex(String str);

    String getElementName(int i2);

    int getElementsCount();

    SerialKind getKind();

    String getSerialName();

    boolean isElementOptional(int i2);

    default boolean isInline() {
        return false;
    }

    default boolean isNullable() {
        return false;
    }
}
