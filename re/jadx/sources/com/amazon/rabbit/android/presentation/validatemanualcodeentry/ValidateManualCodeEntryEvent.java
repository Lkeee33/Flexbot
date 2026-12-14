package com.amazon.rabbit.android.presentation.validatemanualcodeentry;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValidateManualCodeEntryInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryEvent;", "", "<init>", "()V", "ValidateCode", "PrimaryButtonClicked", "TertiaryTextClicked", "Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryEvent$TertiaryTextClicked;", "Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryEvent$ValidateCode;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ValidateManualCodeEntryEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ValidateManualCodeEntryInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryEvent;", EzetapConstants.CODE, "", "<init>", "(Ljava/lang/String;)V", "getCode$RabbitAndroidCommon_release", "()Ljava/lang/String;", "component1", "component1$RabbitAndroidCommon_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PrimaryButtonClicked extends ValidateManualCodeEntryEvent {
        public static final int $stable = 0;
        private final String code;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PrimaryButtonClicked(String code) {
            super(null);
            Intrinsics.checkNotNullParameter(code, "code");
            this.code = code;
        }

        public static /* synthetic */ PrimaryButtonClicked copy$default(PrimaryButtonClicked primaryButtonClicked, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = primaryButtonClicked.code;
            }
            return primaryButtonClicked.copy(str);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidCommon_release, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        public final PrimaryButtonClicked copy(String code) {
            Intrinsics.checkNotNullParameter(code, "code");
            return new PrimaryButtonClicked(code);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PrimaryButtonClicked) && Intrinsics.areEqual(this.code, ((PrimaryButtonClicked) other).code);
        }

        public final String getCode$RabbitAndroidCommon_release() {
            return this.code;
        }

        public int hashCode() {
            return this.code.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("PrimaryButtonClicked(code=", this.code, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ValidateManualCodeEntryInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryEvent$TertiaryTextClicked;", "Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryEvent;", EzetapConstants.CODE, "", "<init>", "(Ljava/lang/String;)V", "getCode$RabbitAndroidCommon_release", "()Ljava/lang/String;", "component1", "component1$RabbitAndroidCommon_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TertiaryTextClicked extends ValidateManualCodeEntryEvent {
        public static final int $stable = 0;
        private final String code;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TertiaryTextClicked(String code) {
            super(null);
            Intrinsics.checkNotNullParameter(code, "code");
            this.code = code;
        }

        public static /* synthetic */ TertiaryTextClicked copy$default(TertiaryTextClicked tertiaryTextClicked, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = tertiaryTextClicked.code;
            }
            return tertiaryTextClicked.copy(str);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidCommon_release, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        public final TertiaryTextClicked copy(String code) {
            Intrinsics.checkNotNullParameter(code, "code");
            return new TertiaryTextClicked(code);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TertiaryTextClicked) && Intrinsics.areEqual(this.code, ((TertiaryTextClicked) other).code);
        }

        public final String getCode$RabbitAndroidCommon_release() {
            return this.code;
        }

        public int hashCode() {
            return this.code.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("TertiaryTextClicked(code=", this.code, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ValidateManualCodeEntryInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryEvent$ValidateCode;", "Lcom/amazon/rabbit/android/presentation/validatemanualcodeentry/ValidateManualCodeEntryEvent;", EzetapConstants.CODE, "", "<init>", "(Ljava/lang/String;)V", "getCode$RabbitAndroidCommon_release", "()Ljava/lang/String;", "component1", "component1$RabbitAndroidCommon_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ValidateCode extends ValidateManualCodeEntryEvent {
        public static final int $stable = 0;
        private final String code;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ValidateCode(String code) {
            super(null);
            Intrinsics.checkNotNullParameter(code, "code");
            this.code = code;
        }

        public static /* synthetic */ ValidateCode copy$default(ValidateCode validateCode, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = validateCode.code;
            }
            return validateCode.copy(str);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidCommon_release, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        public final ValidateCode copy(String code) {
            Intrinsics.checkNotNullParameter(code, "code");
            return new ValidateCode(code);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ValidateCode) && Intrinsics.areEqual(this.code, ((ValidateCode) other).code);
        }

        public final String getCode$RabbitAndroidCommon_release() {
            return this.code;
        }

        public int hashCode() {
            return this.code.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ValidateCode(code=", this.code, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ValidateManualCodeEntryEvent() {
    }

    public /* synthetic */ ValidateManualCodeEntryEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
