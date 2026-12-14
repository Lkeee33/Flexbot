package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility;

import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UdsTreeRows.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u0012\u0010\u0002\u001a\u00020\u0001X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/utility/UdsRowWrapper;", "Lcom/amazon/treeadapter/TreeNodeValue;", "udsRowContent", "getUdsRowContent", "()Lcom/amazon/treeadapter/TreeNodeValue;", "isSameItemAs", "", "other", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UdsRowWrapper extends TreeNodeValue {

    /* JADX INFO: compiled from: UdsTreeRows.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean isSameItemAs(UdsRowWrapper udsRowWrapper, Object other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return UdsRowWrapper.super.isSameItemAs(other);
        }
    }

    TreeNodeValue getUdsRowContent();

    @Override // com.amazon.treeadapter.TreeNodeValue
    default boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof UdsRowWrapper ? getUdsRowContent().isSameItemAs(((UdsRowWrapper) other).getUdsRowContent()) : getUdsRowContent().isSameItemAs(other);
    }
}
