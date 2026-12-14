package com.amazon.rabbit.android.presentation.dialog;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Modal.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0007H\u0016¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dialog/ModalCallbacks;", "", "onModalButtonClicked", "", "modal", "Lcom/amazon/rabbit/android/presentation/dialog/Modal;", "buttonTag", "", "onModalRadioToggled", "selectedButtonId", "", "onModalCanceled", "onModalBodyTextClicked", "textTag", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ModalCallbacks {

    /* JADX INFO: compiled from: Modal.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onModalBodyTextClicked(ModalCallbacks modalCallbacks, Modal modal, String textTag) {
            Intrinsics.checkNotNullParameter(modal, "modal");
            Intrinsics.checkNotNullParameter(textTag, "textTag");
            ModalCallbacks.super.onModalBodyTextClicked(modal, textTag);
        }

        @Deprecated
        public static void onModalCanceled(ModalCallbacks modalCallbacks, Modal modal) {
            Intrinsics.checkNotNullParameter(modal, "modal");
            ModalCallbacks.super.onModalCanceled(modal);
        }

        @Deprecated
        public static void onModalRadioToggled(ModalCallbacks modalCallbacks, Modal modal, int i2) {
            Intrinsics.checkNotNullParameter(modal, "modal");
            ModalCallbacks.super.onModalRadioToggled(modal, i2);
        }
    }

    default void onModalBodyTextClicked(Modal modal, String textTag) {
        Intrinsics.checkNotNullParameter(modal, "modal");
        Intrinsics.checkNotNullParameter(textTag, "textTag");
    }

    void onModalButtonClicked(Modal modal, String buttonTag);

    default void onModalCanceled(Modal modal) {
        Intrinsics.checkNotNullParameter(modal, "modal");
    }

    default void onModalRadioToggled(Modal modal, int selectedButtonId) {
        Intrinsics.checkNotNullParameter(modal, "modal");
    }
}
