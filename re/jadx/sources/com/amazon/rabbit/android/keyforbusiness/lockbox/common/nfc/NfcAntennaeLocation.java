package com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.keyforbusiness.lockbox.R;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.ui.NewUnlockingUxExtensionsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'UPPER_CENTER' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: NfcAntennaeLocationDetector.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0019B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation;", "", "value", "", "roughLocationGuidance", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation$RoughLocationGuidance;", "<init>", "(Ljava/lang/String;IILcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation$RoughLocationGuidance;)V", "getValue", "()I", "getRoughLocationGuidance", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation$RoughLocationGuidance;", "TOP_RIGHT", "TOP_CENTER", "TOP_LEFT", "UPPER_RIGHT", "UPPER_CENTER", "UPPER_LEFT", "CENTER_RIGHT", "CENTER", "CENTER_LEFT", "BOTTOM_RIGHT", "BOTTOM_CENTER", "BOTTOM_LEFT", "UNKNOWN", "RoughLocationGuidance", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NfcAntennaeLocation {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NfcAntennaeLocation[] $VALUES;
    public static final NfcAntennaeLocation BOTTOM_CENTER;
    public static final NfcAntennaeLocation BOTTOM_LEFT;
    public static final NfcAntennaeLocation BOTTOM_RIGHT;
    public static final NfcAntennaeLocation CENTER;
    public static final NfcAntennaeLocation CENTER_LEFT;
    public static final NfcAntennaeLocation CENTER_RIGHT;
    public static final NfcAntennaeLocation UNKNOWN;
    public static final NfcAntennaeLocation UPPER_CENTER;
    public static final NfcAntennaeLocation UPPER_LEFT;
    private final RoughLocationGuidance roughLocationGuidance;
    private final int value;
    public static final NfcAntennaeLocation TOP_RIGHT = new NfcAntennaeLocation("TOP_RIGHT", 0, 1, RoughLocationGuidance.TOP_RIGHT);
    public static final NfcAntennaeLocation TOP_CENTER = new NfcAntennaeLocation("TOP_CENTER", 1, 2, RoughLocationGuidance.TOP_CENTER);
    public static final NfcAntennaeLocation TOP_LEFT = new NfcAntennaeLocation("TOP_LEFT", 2, 3, RoughLocationGuidance.TOP_LEFT);
    public static final NfcAntennaeLocation UPPER_RIGHT = new NfcAntennaeLocation("UPPER_RIGHT", 3, 4, RoughLocationGuidance.UPPER_RIGHT);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: NfcAntennaeLocationDetector.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aH'R\u0014\u0010\u000e\u001a\u00020\u000f8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u000f8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0011R\u0014\u0010\u001b\u001a\u00020\u000f8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0011j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation$RoughLocationGuidance;", "", "<init>", "(Ljava/lang/String;I)V", "TOP_RIGHT", "TOP_CENTER", "TOP_LEFT", "UPPER_RIGHT", "UPPER_CENTER", "UPPER_LEFT", "CENTER_RIGHT", "CENTER", "CENTER_LEFT", "BOTTOM", "unlockInformationScreenGuidance", "", "getUnlockInformationScreenGuidance", "()I", "unlockInformationScreenStep1", "getUnlockInformationScreenStep1", "unlockInformationScreenStep2", "getUnlockInformationScreenStep2", "unlockPromptScreenGuidance", "getUnlockPromptScreenGuidance", "getUnlockPromptScreenStep1", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "unlockErrorScreenPhonePositionStep", "getUnlockErrorScreenPhonePositionStep", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class RoughLocationGuidance {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RoughLocationGuidance[] $VALUES;
        public static final RoughLocationGuidance TOP_RIGHT = new TOP_RIGHT("TOP_RIGHT", 0);
        public static final RoughLocationGuidance TOP_CENTER = new TOP_CENTER("TOP_CENTER", 1);
        public static final RoughLocationGuidance TOP_LEFT = new TOP_LEFT("TOP_LEFT", 2);
        public static final RoughLocationGuidance UPPER_RIGHT = new UPPER_RIGHT("UPPER_RIGHT", 3);
        public static final RoughLocationGuidance UPPER_CENTER = new UPPER_CENTER("UPPER_CENTER", 4);
        public static final RoughLocationGuidance UPPER_LEFT = new UPPER_LEFT("UPPER_LEFT", 5);
        public static final RoughLocationGuidance CENTER_RIGHT = new CENTER_RIGHT("CENTER_RIGHT", 6);
        public static final RoughLocationGuidance CENTER = new CENTER("CENTER", 7);
        public static final RoughLocationGuidance CENTER_LEFT = new CENTER_LEFT("CENTER_LEFT", 8);
        public static final RoughLocationGuidance BOTTOM = new BOTTOM("BOTTOM", 9);

        /* JADX INFO: compiled from: NfcAntennaeLocationDetector.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0005¨\u0006\u0011"}, d2 = {"com/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation.RoughLocationGuidance.BOTTOM", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation$RoughLocationGuidance;", "unlockInformationScreenGuidance", "", "getUnlockInformationScreenGuidance", "()I", "unlockInformationScreenStep1", "getUnlockInformationScreenStep1", "unlockInformationScreenStep2", "getUnlockInformationScreenStep2", "unlockPromptScreenGuidance", "getUnlockPromptScreenGuidance", "unlockErrorScreenPhonePositionStep", "getUnlockErrorScreenPhonePositionStep", "getUnlockPromptScreenStep1", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class BOTTOM extends RoughLocationGuidance {
            private final int unlockErrorScreenPhonePositionStep;
            private final int unlockInformationScreenGuidance;
            private final int unlockInformationScreenStep1;
            private final int unlockInformationScreenStep2;
            private final int unlockPromptScreenGuidance;

            public BOTTOM(String str, int i2) {
                super(str, i2, null);
                this.unlockInformationScreenGuidance = R.drawable.lockbox_unlock_information_middle_animated;
                this.unlockInformationScreenStep1 = R.string.amazon_lockbox_access_unlock_guidance_step_1_bottom_center_android;
                this.unlockInformationScreenStep2 = R.string.amazon_lockbox_access_unlock_guidance_step_2_bottom_center_android;
                this.unlockPromptScreenGuidance = R.drawable.lockbox_unlock_prompt_middle_animated;
                this.unlockErrorScreenPhonePositionStep = R.string.amazon_lockbox_access_unlock_error_phone_position_bottom_center_android;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockErrorScreenPhonePositionStep() {
                return this.unlockErrorScreenPhonePositionStep;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenGuidance() {
                return this.unlockInformationScreenGuidance;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenStep1() {
                return this.unlockInformationScreenStep1;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenStep2() {
                return this.unlockInformationScreenStep2;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockPromptScreenGuidance() {
                return this.unlockPromptScreenGuidance;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockPromptScreenStep1(WeblabManager weblabManager) {
                Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
                return NewUnlockingUxExtensionsKt.isNewUnlockingUxEnabled(weblabManager) ? R.string.amazon_lockbox_access_unlocking_guidance_step_1_bottom_center_android_new_ux : R.string.amazon_lockbox_access_unlocking_guidance_step_1_bottom_center_android;
            }
        }

        /* JADX INFO: compiled from: NfcAntennaeLocationDetector.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0005¨\u0006\u0011"}, d2 = {"com/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation.RoughLocationGuidance.CENTER", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation$RoughLocationGuidance;", "unlockInformationScreenGuidance", "", "getUnlockInformationScreenGuidance", "()I", "unlockInformationScreenStep1", "getUnlockInformationScreenStep1", "unlockInformationScreenStep2", "getUnlockInformationScreenStep2", "unlockPromptScreenGuidance", "getUnlockPromptScreenGuidance", "unlockErrorScreenPhonePositionStep", "getUnlockErrorScreenPhonePositionStep", "getUnlockPromptScreenStep1", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class CENTER extends RoughLocationGuidance {
            private final int unlockErrorScreenPhonePositionStep;
            private final int unlockInformationScreenGuidance;
            private final int unlockInformationScreenStep1;
            private final int unlockInformationScreenStep2;
            private final int unlockPromptScreenGuidance;

            public CENTER(String str, int i2) {
                super(str, i2, null);
                this.unlockInformationScreenGuidance = R.drawable.lockbox_unlock_information_middle_animated;
                this.unlockInformationScreenStep1 = R.string.amazon_lockbox_access_unlock_guidance_step_1_android;
                this.unlockInformationScreenStep2 = R.string.amazon_lockbox_access_unlock_guidance_step_2_android;
                this.unlockPromptScreenGuidance = R.drawable.lockbox_unlock_prompt_middle_animated;
                this.unlockErrorScreenPhonePositionStep = R.string.amazon_lockbox_access_unlock_error_phone_position_android;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockErrorScreenPhonePositionStep() {
                return this.unlockErrorScreenPhonePositionStep;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenGuidance() {
                return this.unlockInformationScreenGuidance;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenStep1() {
                return this.unlockInformationScreenStep1;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenStep2() {
                return this.unlockInformationScreenStep2;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockPromptScreenGuidance() {
                return this.unlockPromptScreenGuidance;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockPromptScreenStep1(WeblabManager weblabManager) {
                Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
                return NewUnlockingUxExtensionsKt.isNewUnlockingUxEnabled(weblabManager) ? R.string.amazon_lockbox_access_unlocking_guidance_step_1_android_new_ux : R.string.amazon_lockbox_access_unlocking_guidance_step_1_android;
            }
        }

        /* JADX INFO: compiled from: NfcAntennaeLocationDetector.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0005¨\u0006\u0011"}, d2 = {"com/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation.RoughLocationGuidance.CENTER_LEFT", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation$RoughLocationGuidance;", "unlockInformationScreenGuidance", "", "getUnlockInformationScreenGuidance", "()I", "unlockInformationScreenStep1", "getUnlockInformationScreenStep1", "unlockInformationScreenStep2", "getUnlockInformationScreenStep2", "unlockPromptScreenGuidance", "getUnlockPromptScreenGuidance", "unlockErrorScreenPhonePositionStep", "getUnlockErrorScreenPhonePositionStep", "getUnlockPromptScreenStep1", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class CENTER_LEFT extends RoughLocationGuidance {
            private final int unlockErrorScreenPhonePositionStep;
            private final int unlockInformationScreenGuidance;
            private final int unlockInformationScreenStep1;
            private final int unlockInformationScreenStep2;
            private final int unlockPromptScreenGuidance;

            public CENTER_LEFT(String str, int i2) {
                super(str, i2, null);
                this.unlockInformationScreenGuidance = R.drawable.lockbox_unlock_information_middle_animated;
                this.unlockInformationScreenStep1 = R.string.amazon_lockbox_access_unlock_guidance_step_1_center_left_android;
                this.unlockInformationScreenStep2 = R.string.amazon_lockbox_access_unlock_guidance_step_2_center_left_android;
                this.unlockPromptScreenGuidance = R.drawable.lockbox_unlock_prompt_middle_animated;
                this.unlockErrorScreenPhonePositionStep = R.string.amazon_lockbox_access_unlock_error_phone_position_center_left_android;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockErrorScreenPhonePositionStep() {
                return this.unlockErrorScreenPhonePositionStep;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenGuidance() {
                return this.unlockInformationScreenGuidance;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenStep1() {
                return this.unlockInformationScreenStep1;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenStep2() {
                return this.unlockInformationScreenStep2;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockPromptScreenGuidance() {
                return this.unlockPromptScreenGuidance;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockPromptScreenStep1(WeblabManager weblabManager) {
                Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
                return NewUnlockingUxExtensionsKt.isNewUnlockingUxEnabled(weblabManager) ? R.string.amazon_lockbox_access_unlocking_guidance_step_1_center_left_android_new_ux : R.string.amazon_lockbox_access_unlocking_guidance_step_1_center_left_android;
            }
        }

        /* JADX INFO: compiled from: NfcAntennaeLocationDetector.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0005¨\u0006\u0011"}, d2 = {"com/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation.RoughLocationGuidance.CENTER_RIGHT", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation$RoughLocationGuidance;", "unlockInformationScreenGuidance", "", "getUnlockInformationScreenGuidance", "()I", "unlockInformationScreenStep1", "getUnlockInformationScreenStep1", "unlockInformationScreenStep2", "getUnlockInformationScreenStep2", "unlockPromptScreenGuidance", "getUnlockPromptScreenGuidance", "unlockErrorScreenPhonePositionStep", "getUnlockErrorScreenPhonePositionStep", "getUnlockPromptScreenStep1", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class CENTER_RIGHT extends RoughLocationGuidance {
            private final int unlockErrorScreenPhonePositionStep;
            private final int unlockInformationScreenGuidance;
            private final int unlockInformationScreenStep1;
            private final int unlockInformationScreenStep2;
            private final int unlockPromptScreenGuidance;

            public CENTER_RIGHT(String str, int i2) {
                super(str, i2, null);
                this.unlockInformationScreenGuidance = R.drawable.lockbox_unlock_information_middle_animated;
                this.unlockInformationScreenStep1 = R.string.amazon_lockbox_access_unlock_guidance_step_1_center_right_android;
                this.unlockInformationScreenStep2 = R.string.amazon_lockbox_access_unlock_guidance_step_2_center_right_android;
                this.unlockPromptScreenGuidance = R.drawable.lockbox_unlock_prompt_middle_animated;
                this.unlockErrorScreenPhonePositionStep = R.string.amazon_lockbox_access_unlock_error_phone_position_center_right_android;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockErrorScreenPhonePositionStep() {
                return this.unlockErrorScreenPhonePositionStep;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenGuidance() {
                return this.unlockInformationScreenGuidance;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenStep1() {
                return this.unlockInformationScreenStep1;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenStep2() {
                return this.unlockInformationScreenStep2;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockPromptScreenGuidance() {
                return this.unlockPromptScreenGuidance;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockPromptScreenStep1(WeblabManager weblabManager) {
                Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
                return NewUnlockingUxExtensionsKt.isNewUnlockingUxEnabled(weblabManager) ? R.string.amazon_lockbox_access_unlocking_guidance_step_1_center_right_android_new_ux : R.string.amazon_lockbox_access_unlocking_guidance_step_1_center_right_android;
            }
        }

        /* JADX INFO: compiled from: NfcAntennaeLocationDetector.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0005¨\u0006\u0011"}, d2 = {"com/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation.RoughLocationGuidance.TOP_CENTER", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation$RoughLocationGuidance;", "unlockInformationScreenGuidance", "", "getUnlockInformationScreenGuidance", "()I", "unlockInformationScreenStep1", "getUnlockInformationScreenStep1", "unlockInformationScreenStep2", "getUnlockInformationScreenStep2", "unlockPromptScreenGuidance", "getUnlockPromptScreenGuidance", "unlockErrorScreenPhonePositionStep", "getUnlockErrorScreenPhonePositionStep", "getUnlockPromptScreenStep1", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class TOP_CENTER extends RoughLocationGuidance {
            private final int unlockErrorScreenPhonePositionStep;
            private final int unlockInformationScreenGuidance;
            private final int unlockInformationScreenStep1;
            private final int unlockInformationScreenStep2;
            private final int unlockPromptScreenGuidance;

            public TOP_CENTER(String str, int i2) {
                super(str, i2, null);
                this.unlockInformationScreenGuidance = R.drawable.lockbox_unlock_information_top_left_animated;
                this.unlockInformationScreenStep1 = R.string.amazon_lockbox_access_unlock_guidance_step_1_top_center_android;
                this.unlockInformationScreenStep2 = R.string.amazon_lockbox_access_unlock_guidance_step_2_top_center_android;
                this.unlockPromptScreenGuidance = R.drawable.lockbox_unlock_prompt_top_left_animated;
                this.unlockErrorScreenPhonePositionStep = R.string.amazon_lockbox_access_unlock_error_phone_position_top_center_android;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockErrorScreenPhonePositionStep() {
                return this.unlockErrorScreenPhonePositionStep;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenGuidance() {
                return this.unlockInformationScreenGuidance;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenStep1() {
                return this.unlockInformationScreenStep1;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenStep2() {
                return this.unlockInformationScreenStep2;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockPromptScreenGuidance() {
                return this.unlockPromptScreenGuidance;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockPromptScreenStep1(WeblabManager weblabManager) {
                Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
                return NewUnlockingUxExtensionsKt.isNewUnlockingUxEnabled(weblabManager) ? R.string.amazon_lockbox_access_unlocking_guidance_step_1_top_center_android_new_ux : R.string.amazon_lockbox_access_unlocking_guidance_step_1_top_center_android;
            }
        }

        /* JADX INFO: compiled from: NfcAntennaeLocationDetector.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0005¨\u0006\u0011"}, d2 = {"com/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation.RoughLocationGuidance.TOP_LEFT", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation$RoughLocationGuidance;", "unlockInformationScreenGuidance", "", "getUnlockInformationScreenGuidance", "()I", "unlockInformationScreenStep1", "getUnlockInformationScreenStep1", "unlockInformationScreenStep2", "getUnlockInformationScreenStep2", "unlockPromptScreenGuidance", "getUnlockPromptScreenGuidance", "unlockErrorScreenPhonePositionStep", "getUnlockErrorScreenPhonePositionStep", "getUnlockPromptScreenStep1", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class TOP_LEFT extends RoughLocationGuidance {
            private final int unlockErrorScreenPhonePositionStep;
            private final int unlockInformationScreenGuidance;
            private final int unlockInformationScreenStep1;
            private final int unlockInformationScreenStep2;
            private final int unlockPromptScreenGuidance;

            public TOP_LEFT(String str, int i2) {
                super(str, i2, null);
                this.unlockInformationScreenGuidance = R.drawable.lockbox_unlock_information_top_left_animated;
                this.unlockInformationScreenStep1 = R.string.amazon_lockbox_access_unlock_guidance_step_1_top_left_android;
                this.unlockInformationScreenStep2 = R.string.amazon_lockbox_access_unlock_guidance_step_2_top_left_android;
                this.unlockPromptScreenGuidance = R.drawable.lockbox_unlock_prompt_top_left_animated;
                this.unlockErrorScreenPhonePositionStep = R.string.amazon_lockbox_access_unlock_error_phone_position_top_left_android;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockErrorScreenPhonePositionStep() {
                return this.unlockErrorScreenPhonePositionStep;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenGuidance() {
                return this.unlockInformationScreenGuidance;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenStep1() {
                return this.unlockInformationScreenStep1;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenStep2() {
                return this.unlockInformationScreenStep2;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockPromptScreenGuidance() {
                return this.unlockPromptScreenGuidance;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockPromptScreenStep1(WeblabManager weblabManager) {
                Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
                return NewUnlockingUxExtensionsKt.isNewUnlockingUxEnabled(weblabManager) ? R.string.amazon_lockbox_access_unlocking_guidance_step_1_top_left_android_new_ux : R.string.amazon_lockbox_access_unlocking_guidance_step_1_top_left_android;
            }
        }

        /* JADX INFO: compiled from: NfcAntennaeLocationDetector.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0005¨\u0006\u0011"}, d2 = {"com/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation.RoughLocationGuidance.TOP_RIGHT", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation$RoughLocationGuidance;", "unlockInformationScreenGuidance", "", "getUnlockInformationScreenGuidance", "()I", "unlockInformationScreenStep1", "getUnlockInformationScreenStep1", "unlockInformationScreenStep2", "getUnlockInformationScreenStep2", "unlockPromptScreenGuidance", "getUnlockPromptScreenGuidance", "unlockErrorScreenPhonePositionStep", "getUnlockErrorScreenPhonePositionStep", "getUnlockPromptScreenStep1", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class TOP_RIGHT extends RoughLocationGuidance {
            private final int unlockErrorScreenPhonePositionStep;
            private final int unlockInformationScreenGuidance;
            private final int unlockInformationScreenStep1;
            private final int unlockInformationScreenStep2;
            private final int unlockPromptScreenGuidance;

            public TOP_RIGHT(String str, int i2) {
                super(str, i2, null);
                this.unlockInformationScreenGuidance = R.drawable.lockbox_unlock_information_top_left_animated;
                this.unlockInformationScreenStep1 = R.string.amazon_lockbox_access_unlock_guidance_step_1_top_right_android;
                this.unlockInformationScreenStep2 = R.string.amazon_lockbox_access_unlock_guidance_step_2_top_right_android;
                this.unlockPromptScreenGuidance = R.drawable.lockbox_unlock_prompt_top_left_animated;
                this.unlockErrorScreenPhonePositionStep = R.string.amazon_lockbox_access_unlock_error_phone_position_top_right_android;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockErrorScreenPhonePositionStep() {
                return this.unlockErrorScreenPhonePositionStep;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenGuidance() {
                return this.unlockInformationScreenGuidance;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenStep1() {
                return this.unlockInformationScreenStep1;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenStep2() {
                return this.unlockInformationScreenStep2;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockPromptScreenGuidance() {
                return this.unlockPromptScreenGuidance;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockPromptScreenStep1(WeblabManager weblabManager) {
                Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
                return NewUnlockingUxExtensionsKt.isNewUnlockingUxEnabled(weblabManager) ? R.string.amazon_lockbox_access_unlocking_guidance_step_1_top_right_android_new_ux : R.string.amazon_lockbox_access_unlocking_guidance_step_1_top_right_android;
            }
        }

        /* JADX INFO: compiled from: NfcAntennaeLocationDetector.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0005¨\u0006\u0011"}, d2 = {"com/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation.RoughLocationGuidance.UPPER_CENTER", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation$RoughLocationGuidance;", "unlockInformationScreenGuidance", "", "getUnlockInformationScreenGuidance", "()I", "unlockInformationScreenStep1", "getUnlockInformationScreenStep1", "unlockInformationScreenStep2", "getUnlockInformationScreenStep2", "unlockPromptScreenGuidance", "getUnlockPromptScreenGuidance", "unlockErrorScreenPhonePositionStep", "getUnlockErrorScreenPhonePositionStep", "getUnlockPromptScreenStep1", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class UPPER_CENTER extends RoughLocationGuidance {
            private final int unlockErrorScreenPhonePositionStep;
            private final int unlockInformationScreenGuidance;
            private final int unlockInformationScreenStep1;
            private final int unlockInformationScreenStep2;
            private final int unlockPromptScreenGuidance;

            public UPPER_CENTER(String str, int i2) {
                super(str, i2, null);
                this.unlockInformationScreenGuidance = R.drawable.lockbox_unlock_information_upper_animated;
                this.unlockInformationScreenStep1 = R.string.amazon_lockbox_access_unlock_guidance_step_1_upper_android;
                this.unlockInformationScreenStep2 = R.string.amazon_lockbox_access_unlock_guidance_step_2_upper_android;
                this.unlockPromptScreenGuidance = R.drawable.lockbox_unlock_prompt_upper_animated;
                this.unlockErrorScreenPhonePositionStep = R.string.amazon_lockbox_access_unlock_error_phone_position_upper_android;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockErrorScreenPhonePositionStep() {
                return this.unlockErrorScreenPhonePositionStep;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenGuidance() {
                return this.unlockInformationScreenGuidance;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenStep1() {
                return this.unlockInformationScreenStep1;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenStep2() {
                return this.unlockInformationScreenStep2;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockPromptScreenGuidance() {
                return this.unlockPromptScreenGuidance;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockPromptScreenStep1(WeblabManager weblabManager) {
                Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
                return NewUnlockingUxExtensionsKt.isNewUnlockingUxEnabled(weblabManager) ? R.string.amazon_lockbox_access_unlocking_guidance_step_1_upper_android_new_ux : R.string.amazon_lockbox_access_unlocking_guidance_step_1_upper_android;
            }
        }

        /* JADX INFO: compiled from: NfcAntennaeLocationDetector.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0005¨\u0006\u0011"}, d2 = {"com/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation.RoughLocationGuidance.UPPER_LEFT", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation$RoughLocationGuidance;", "unlockInformationScreenGuidance", "", "getUnlockInformationScreenGuidance", "()I", "unlockInformationScreenStep1", "getUnlockInformationScreenStep1", "unlockInformationScreenStep2", "getUnlockInformationScreenStep2", "unlockPromptScreenGuidance", "getUnlockPromptScreenGuidance", "unlockErrorScreenPhonePositionStep", "getUnlockErrorScreenPhonePositionStep", "getUnlockPromptScreenStep1", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class UPPER_LEFT extends RoughLocationGuidance {
            private final int unlockErrorScreenPhonePositionStep;
            private final int unlockInformationScreenGuidance;
            private final int unlockInformationScreenStep1;
            private final int unlockInformationScreenStep2;
            private final int unlockPromptScreenGuidance;

            public UPPER_LEFT(String str, int i2) {
                super(str, i2, null);
                this.unlockInformationScreenGuidance = R.drawable.lockbox_unlock_information_upper_animated;
                this.unlockInformationScreenStep1 = R.string.amazon_lockbox_access_unlock_guidance_step_1_upper_left_android;
                this.unlockInformationScreenStep2 = R.string.amazon_lockbox_access_unlock_guidance_step_2_upper_left_android;
                this.unlockPromptScreenGuidance = R.drawable.lockbox_unlock_prompt_upper_animated;
                this.unlockErrorScreenPhonePositionStep = R.string.amazon_lockbox_access_unlock_error_phone_position_upper_left_android;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockErrorScreenPhonePositionStep() {
                return this.unlockErrorScreenPhonePositionStep;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenGuidance() {
                return this.unlockInformationScreenGuidance;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenStep1() {
                return this.unlockInformationScreenStep1;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenStep2() {
                return this.unlockInformationScreenStep2;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockPromptScreenGuidance() {
                return this.unlockPromptScreenGuidance;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockPromptScreenStep1(WeblabManager weblabManager) {
                Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
                return NewUnlockingUxExtensionsKt.isNewUnlockingUxEnabled(weblabManager) ? R.string.amazon_lockbox_access_unlocking_guidance_step_1_upper_left_android_new_ux : R.string.amazon_lockbox_access_unlocking_guidance_step_1_upper_left_android;
            }
        }

        /* JADX INFO: compiled from: NfcAntennaeLocationDetector.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0005¨\u0006\u0011"}, d2 = {"com/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation.RoughLocationGuidance.UPPER_RIGHT", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAntennaeLocation$RoughLocationGuidance;", "unlockInformationScreenGuidance", "", "getUnlockInformationScreenGuidance", "()I", "unlockInformationScreenStep1", "getUnlockInformationScreenStep1", "unlockInformationScreenStep2", "getUnlockInformationScreenStep2", "unlockPromptScreenGuidance", "getUnlockPromptScreenGuidance", "unlockErrorScreenPhonePositionStep", "getUnlockErrorScreenPhonePositionStep", "getUnlockPromptScreenStep1", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class UPPER_RIGHT extends RoughLocationGuidance {
            private final int unlockErrorScreenPhonePositionStep;
            private final int unlockInformationScreenGuidance;
            private final int unlockInformationScreenStep1;
            private final int unlockInformationScreenStep2;
            private final int unlockPromptScreenGuidance;

            public UPPER_RIGHT(String str, int i2) {
                super(str, i2, null);
                this.unlockInformationScreenGuidance = R.drawable.lockbox_unlock_information_upper_animated;
                this.unlockInformationScreenStep1 = R.string.amazon_lockbox_access_unlock_guidance_step_1_upper_right_android;
                this.unlockInformationScreenStep2 = R.string.amazon_lockbox_access_unlock_guidance_step_2_upper_right_android;
                this.unlockPromptScreenGuidance = R.drawable.lockbox_unlock_prompt_upper_animated;
                this.unlockErrorScreenPhonePositionStep = R.string.amazon_lockbox_access_unlock_error_phone_position_upper_right_android;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockErrorScreenPhonePositionStep() {
                return this.unlockErrorScreenPhonePositionStep;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenGuidance() {
                return this.unlockInformationScreenGuidance;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenStep1() {
                return this.unlockInformationScreenStep1;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockInformationScreenStep2() {
                return this.unlockInformationScreenStep2;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockPromptScreenGuidance() {
                return this.unlockPromptScreenGuidance;
            }

            @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAntennaeLocation.RoughLocationGuidance
            public int getUnlockPromptScreenStep1(WeblabManager weblabManager) {
                Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
                return NewUnlockingUxExtensionsKt.isNewUnlockingUxEnabled(weblabManager) ? R.string.amazon_lockbox_access_unlocking_guidance_step_1_upper_right_android_new_ux : R.string.amazon_lockbox_access_unlocking_guidance_step_1_upper_right_android;
            }
        }

        private static final /* synthetic */ RoughLocationGuidance[] $values() {
            return new RoughLocationGuidance[]{TOP_RIGHT, TOP_CENTER, TOP_LEFT, UPPER_RIGHT, UPPER_CENTER, UPPER_LEFT, CENTER_RIGHT, CENTER, CENTER_LEFT, BOTTOM};
        }

        static {
            RoughLocationGuidance[] roughLocationGuidanceArr$values = $values();
            $VALUES = roughLocationGuidanceArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(roughLocationGuidanceArr$values);
        }

        private RoughLocationGuidance(String str, int i2) {
            super(str, i2);
        }

        public /* synthetic */ RoughLocationGuidance(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i2);
        }

        public static EnumEntries<RoughLocationGuidance> getEntries() {
            return $ENTRIES;
        }

        public static RoughLocationGuidance valueOf(String str) {
            return (RoughLocationGuidance) Enum.valueOf(RoughLocationGuidance.class, str);
        }

        public static RoughLocationGuidance[] values() {
            return (RoughLocationGuidance[]) $VALUES.clone();
        }

        @StringRes
        public abstract int getUnlockErrorScreenPhonePositionStep();

        @DrawableRes
        public abstract int getUnlockInformationScreenGuidance();

        @StringRes
        public abstract int getUnlockInformationScreenStep1();

        @StringRes
        public abstract int getUnlockInformationScreenStep2();

        @DrawableRes
        public abstract int getUnlockPromptScreenGuidance();

        @StringRes
        public abstract int getUnlockPromptScreenStep1(WeblabManager weblabManager);
    }

    private static final /* synthetic */ NfcAntennaeLocation[] $values() {
        return new NfcAntennaeLocation[]{TOP_RIGHT, TOP_CENTER, TOP_LEFT, UPPER_RIGHT, UPPER_CENTER, UPPER_LEFT, CENTER_RIGHT, CENTER, CENTER_LEFT, BOTTOM_RIGHT, BOTTOM_CENTER, BOTTOM_LEFT, UNKNOWN};
    }

    static {
        RoughLocationGuidance roughLocationGuidance = RoughLocationGuidance.UPPER_CENTER;
        UPPER_CENTER = new NfcAntennaeLocation("UPPER_CENTER", 4, 5, roughLocationGuidance);
        UPPER_LEFT = new NfcAntennaeLocation("UPPER_LEFT", 5, 6, RoughLocationGuidance.UPPER_LEFT);
        CENTER_RIGHT = new NfcAntennaeLocation("CENTER_RIGHT", 6, 7, RoughLocationGuidance.CENTER_RIGHT);
        CENTER = new NfcAntennaeLocation("CENTER", 7, 8, RoughLocationGuidance.CENTER);
        CENTER_LEFT = new NfcAntennaeLocation("CENTER_LEFT", 8, 9, RoughLocationGuidance.CENTER_LEFT);
        RoughLocationGuidance roughLocationGuidance2 = RoughLocationGuidance.BOTTOM;
        BOTTOM_RIGHT = new NfcAntennaeLocation("BOTTOM_RIGHT", 9, 10, roughLocationGuidance2);
        BOTTOM_CENTER = new NfcAntennaeLocation("BOTTOM_CENTER", 10, 11, roughLocationGuidance2);
        BOTTOM_LEFT = new NfcAntennaeLocation("BOTTOM_LEFT", 11, 12, roughLocationGuidance2);
        UNKNOWN = new NfcAntennaeLocation("UNKNOWN", 12, -1, roughLocationGuidance);
        NfcAntennaeLocation[] nfcAntennaeLocationArr$values = $values();
        $VALUES = nfcAntennaeLocationArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(nfcAntennaeLocationArr$values);
    }

    private NfcAntennaeLocation(String str, int i2, int i3, RoughLocationGuidance roughLocationGuidance) {
        super(str, i2);
        this.value = i3;
        this.roughLocationGuidance = roughLocationGuidance;
    }

    public static EnumEntries<NfcAntennaeLocation> getEntries() {
        return $ENTRIES;
    }

    public static NfcAntennaeLocation valueOf(String str) {
        return (NfcAntennaeLocation) Enum.valueOf(NfcAntennaeLocation.class, str);
    }

    public static NfcAntennaeLocation[] values() {
        return (NfcAntennaeLocation[]) $VALUES.clone();
    }

    public final RoughLocationGuidance getRoughLocationGuidance() {
        return this.roughLocationGuidance;
    }

    public final int getValue() {
        return this.value;
    }
}
