package com.amazon.rabbit.android.presentation.widget.tree;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SectionalHeaderItem.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eB\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/widget/tree/SectionalHeaderItem;", "Lcom/amazon/rabbit/android/presentation/widget/tree/ItemNode;", "viewType", "Lcom/amazon/rabbit/android/presentation/widget/tree/ItemNode$ViewType;", "headerType", "Lcom/amazon/rabbit/android/presentation/widget/tree/SectionalHeaderItem$HeaderType;", "<init>", "(Lcom/amazon/rabbit/android/presentation/widget/tree/ItemNode$ViewType;Lcom/amazon/rabbit/android/presentation/widget/tree/SectionalHeaderItem$HeaderType;)V", "getHeaderType", "()Lcom/amazon/rabbit/android/presentation/widget/tree/SectionalHeaderItem$HeaderType;", "accept", "", "visitor", "Lcom/amazon/rabbit/android/presentation/widget/tree/ItemNodeVisitor;", "HeaderType", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SectionalHeaderItem extends ItemNode {
    public static final int $stable = 8;
    private final HeaderType headerType;

    /* JADX INFO: compiled from: SectionalHeaderItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/presentation/widget/tree/SectionalHeaderItem$HeaderType;", "", "<init>", "(Ljava/lang/String;I)V", "HIGH_VOLUME_STOP", "OTHER_STOPS", "OVERFLOW_STOPS", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum HeaderType {
        HIGH_VOLUME_STOP,
        OTHER_STOPS,
        OVERFLOW_STOPS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<HeaderType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SectionalHeaderItem(ItemNode.ViewType viewType, HeaderType headerType) {
        super(viewType);
        Intrinsics.checkNotNullParameter(headerType, "headerType");
        this.headerType = headerType;
    }

    @Override // com.amazon.rabbit.android.presentation.widget.tree.ItemNode, com.amazon.rabbit.android.presentation.widget.tree.ItemNodeVisitable
    public void accept(ItemNodeVisitor visitor) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        visitor.visit(this);
    }

    public final HeaderType getHeaderType() {
        return this.headerType;
    }
}
