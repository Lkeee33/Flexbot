package com.amazon.rabbit.android.keyforbusiness.lockbox.metrics;

import com.amazon.rabbit.android.keyforbusiness.lockbox.genericdialog.GenericDialogInteractor;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: LockboxUiElement.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/metrics/LockboxUiElement;", "", "elementName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getElementName", "()Ljava/lang/String;", "PRIMARY_BUTTON", "SECONDARY_BUTTON", "UNLOCK_BACK_BUTTON", "UNLOCK_ERROR_VIEW_INSTRUCTIONS", "UNLOCK_ERROR_CONTACT_STORE_OWNER", "UNLOCK_FAILURE_BACK_BUTTON", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum LockboxUiElement {
    PRIMARY_BUTTON(GenericDialogInteractor.UI_ELEMENT_PRIMARY_BUTTON),
    SECONDARY_BUTTON(GenericDialogInteractor.UI_ELEMENT_SECONDARY_BUTTON),
    UNLOCK_BACK_BUTTON("back_button"),
    UNLOCK_ERROR_VIEW_INSTRUCTIONS("view_instructions"),
    UNLOCK_ERROR_CONTACT_STORE_OWNER("contact_store_owner"),
    UNLOCK_FAILURE_BACK_BUTTON("failure_back_button");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String elementName;

    LockboxUiElement(String str) {
        this.elementName = str;
    }

    public static EnumEntries<LockboxUiElement> getEntries() {
        return $ENTRIES;
    }

    public final String getElementName() {
        return this.elementName;
    }
}
