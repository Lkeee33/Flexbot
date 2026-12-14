package com.amazon.identity.mobi.common.ui;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes24.dex */
public enum UIType {
    TIV_APPROVAL(1),
    ATB_CONSENT_APPROVAL(0);

    private final int mPriority;
    private final int mUiPendingQueueCapacity = 1;

    public static class UITypeComparator implements Comparator<UIType>, Serializable {
        @Override // java.util.Comparator
        public int compare(UIType uIType, UIType uIType2) {
            if (uIType.getPriority() < uIType2.getPriority()) {
                return -1;
            }
            return uIType.getPriority() > uIType2.getPriority() ? 1 : 0;
        }
    }

    UIType(int i2) {
        this.mPriority = i2;
    }

    public final int getPriority() {
        return this.mPriority;
    }

    public final int getUiPendingQueueCapacity() {
        return this.mUiPendingQueueCapacity;
    }
}
