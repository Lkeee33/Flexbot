package com.amazon.rabbit.android.presentation.widget.tree;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextItem.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0006\u0010\f\u001a\u00020\u0005R\u0012\u0010\u0004\u001a\u00020\u00058\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/presentation/widget/tree/TextItem;", "Lcom/amazon/rabbit/android/presentation/widget/tree/ItemNode;", "viewType", "Lcom/amazon/rabbit/android/presentation/widget/tree/ItemNode$ViewType;", "text", "", "<init>", "(Lcom/amazon/rabbit/android/presentation/widget/tree/ItemNode$ViewType;Ljava/lang/String;)V", "accept", "", "visitor", "Lcom/amazon/rabbit/android/presentation/widget/tree/ItemNodeVisitor;", "getText", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class TextItem extends ItemNode {
    public static final int $stable = 8;
    protected String text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextItem(ItemNode.ViewType viewType, String text) {
        super(viewType);
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
    }

    @Override // com.amazon.rabbit.android.presentation.widget.tree.ItemNode, com.amazon.rabbit.android.presentation.widget.tree.ItemNodeVisitable
    public void accept(ItemNodeVisitor visitor) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        visitor.visit(this);
    }

    public final String getText() {
        return this.text;
    }
}
