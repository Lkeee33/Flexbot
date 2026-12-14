package com.amazon.rabbit.android.presentation.widget.tree;

import com.google.common.base.Optional;
import java.util.Iterator;

/* JADX INFO: loaded from: classes27.dex */
public class ScanItem extends ItemNode {
    protected boolean isCartScanPickupEnabled;
    protected boolean isForHighVolumeStop;
    protected boolean isScanned;
    Optional<String> scannableId;

    public ScanItem(String str, ItemNode.ViewType viewType) {
        super(viewType);
        this.scannableId = Optional.fromNullable(str);
    }

    @Override // com.amazon.rabbit.android.presentation.widget.tree.ItemNode, com.amazon.rabbit.android.presentation.widget.tree.ItemNodeVisitable
    public void accept(ItemNodeVisitor itemNodeVisitor) {
        itemNodeVisitor.visit(this);
    }

    public int getScannableChildrenCount() {
        Iterator<ItemNode> it = this.children.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (it.next() instanceof ScanItem) {
                i2++;
            }
        }
        return i2;
    }

    public Optional<String> getScannableId() {
        return this.scannableId;
    }

    public int getScannedChildrenCount() {
        int i2 = 0;
        for (ItemNode itemNode : this.children) {
            if ((itemNode instanceof ScanItem) && ((ScanItem) itemNode).isScanned) {
                i2++;
            }
        }
        return i2;
    }

    public boolean isCartScanPickupEnabled() {
        return this.isCartScanPickupEnabled;
    }

    public boolean isForHighVolumeStop() {
        return this.isForHighVolumeStop;
    }

    public boolean isScanned() {
        return this.isScanned;
    }

    public void setCartScanPickupEnabled(boolean z2) {
        this.isCartScanPickupEnabled = z2;
    }

    public void setForHighVolumeStop(boolean z2) {
        this.isForHighVolumeStop = z2;
    }

    public void setScanned(boolean z2) {
        this.isScanned = z2;
    }
}
