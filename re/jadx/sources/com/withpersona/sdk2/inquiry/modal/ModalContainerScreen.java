package com.withpersona.sdk2.inquiry.modal;

import com.squareup.workflow1.ui.Compatible;
import com.squareup.workflow1.ui.backstack.BackStackScreen;
import com.squareup.workflow1.ui.modal.HasModals;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModalContainerScreen.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ModalContainerScreen<B, T> implements HasModals<B, BackStackScreen<T>>, Compatible {
    public final B baseScreen;
    public final B beneathModals;
    public final String compatibilityKey;
    public final List<BackStackScreen<T>> modals;

    /* JADX WARN: Multi-variable type inference failed */
    public ModalContainerScreen(String compatibilityKey, Object baseScreen, List modals) {
        Intrinsics.checkNotNullParameter(baseScreen, "baseScreen");
        Intrinsics.checkNotNullParameter(modals, "modals");
        Intrinsics.checkNotNullParameter(compatibilityKey, "compatibilityKey");
        this.baseScreen = baseScreen;
        this.modals = modals;
        this.compatibilityKey = compatibilityKey;
        this.beneathModals = baseScreen;
    }

    @Override // com.squareup.workflow1.ui.modal.HasModals
    public final B getBeneathModals() {
        return this.beneathModals;
    }

    @Override // com.squareup.workflow1.ui.Compatible
    public final String getCompatibilityKey() {
        return this.compatibilityKey;
    }

    @Override // com.squareup.workflow1.ui.modal.HasModals
    public final List<BackStackScreen<T>> getModals() {
        return this.modals;
    }
}
