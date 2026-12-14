package com.amazon.rabbit.android.business.visitors;

import androidx.annotation.NonNull;
import com.amazon.rabbit.android.presentation.widget.tree.ItemNode;
import com.amazon.rabbit.android.presentation.widget.tree.ScanItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class GetNodesPreOrder extends AbstractItemNodeBaseVisitor {
    private static final GetNodesPreOrder INSTANCE = new GetNodesPreOrder();
    private final List<ItemNode> items = new ArrayList();

    public static List<ItemNode> collect(@NonNull ItemNode itemNode) {
        if (itemNode == null) {
            throw new NullPointerException("root is marked non-null but is null");
        }
        GetNodesPreOrder getNodesPreOrder = INSTANCE;
        getNodesPreOrder.items.clear();
        itemNode.accept(getNodesPreOrder);
        return getNodesPreOrder.getItems();
    }

    public List<ItemNode> getItems() {
        return this.items;
    }

    @Override // com.amazon.rabbit.android.business.visitors.AbstractItemNodeBaseVisitor, com.amazon.rabbit.android.presentation.widget.tree.ItemNodeVisitor
    public void visit(ItemNode itemNode) {
        this.items.add(itemNode);
        Iterator<ItemNode> it = itemNode.getChildren().iterator();
        while (it.hasNext()) {
            it.next().accept(this);
        }
    }

    @Override // com.amazon.rabbit.android.business.visitors.AbstractItemNodeBaseVisitor, com.amazon.rabbit.android.presentation.widget.tree.ItemNodeVisitor
    public void visit(ScanItem scanItem) {
        visit((ItemNode) scanItem);
    }
}
