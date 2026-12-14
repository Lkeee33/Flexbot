package com.amazon.rabbit.android.presentation.pvd;

import com.amazon.rabbit.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PinVerificationFailureEnhancedExperienceFragment.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pvd/PinVerificationFailureEnhancedExperienceFragmentButton;", "", "tag", "", "resourceId", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "CONFIRM", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PinVerificationFailureEnhancedExperienceFragmentButton {
    CONFIRM("Acknowledge", R.string.acknowledgement_dialog_button);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public final int resourceId;
    public final String tag;

    PinVerificationFailureEnhancedExperienceFragmentButton(String str, int i2) {
        this.tag = str;
        this.resourceId = i2;
    }

    public static EnumEntries<PinVerificationFailureEnhancedExperienceFragmentButton> getEntries() {
        return $ENTRIES;
    }
}
