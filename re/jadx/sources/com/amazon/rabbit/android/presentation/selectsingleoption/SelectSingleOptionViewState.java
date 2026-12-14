package com.amazon.rabbit.android.presentation.selectsingleoption;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import com.amazon.accesscommontypes.DeviceSetting$Builder$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.uimanager.ViewProps;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectSingleOptionInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionViewState;", "", "<init>", "()V", "Idle", "Setup", "HideAllExcept", "SetupWithOptionSelected", "ClearAllItems", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionViewState$ClearAllItems;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionViewState$HideAllExcept;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionViewState$Idle;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionViewState$Setup;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionViewState$SetupWithOptionSelected;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SelectSingleOptionViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: SelectSingleOptionInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\u000eJ\u000e\u0010\u000f\u001a\u00020\u0006HÀ\u0003¢\u0006\u0002\b\u0010J#\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0006HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionViewState$ClearAllItems;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionViewState;", "allOptions", "", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOption;", "moreOptionsText", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getAllOptions$RabbitAndroidCommon_release", "()Ljava/util/List;", "getMoreOptionsText$RabbitAndroidCommon_release", "()Ljava/lang/String;", "component1", "component1$RabbitAndroidCommon_release", "component2", "component2$RabbitAndroidCommon_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ClearAllItems extends SelectSingleOptionViewState {
        public static final int $stable = 8;
        private final List<SelectSingleOption> allOptions;
        private final String moreOptionsText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ClearAllItems(List<? extends SelectSingleOption> allOptions, String moreOptionsText) {
            super(null);
            Intrinsics.checkNotNullParameter(allOptions, "allOptions");
            Intrinsics.checkNotNullParameter(moreOptionsText, "moreOptionsText");
            this.allOptions = allOptions;
            this.moreOptionsText = moreOptionsText;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ClearAllItems copy$default(ClearAllItems clearAllItems, List list, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = clearAllItems.allOptions;
            }
            if ((i2 & 2) != 0) {
                str = clearAllItems.moreOptionsText;
            }
            return clearAllItems.copy(list, str);
        }

        public final List<SelectSingleOption> component1$RabbitAndroidCommon_release() {
            return this.allOptions;
        }

        /* JADX INFO: renamed from: component2$RabbitAndroidCommon_release, reason: from getter */
        public final String getMoreOptionsText() {
            return this.moreOptionsText;
        }

        public final ClearAllItems copy(List<? extends SelectSingleOption> allOptions, String moreOptionsText) {
            Intrinsics.checkNotNullParameter(allOptions, "allOptions");
            Intrinsics.checkNotNullParameter(moreOptionsText, "moreOptionsText");
            return new ClearAllItems(allOptions, moreOptionsText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClearAllItems)) {
                return false;
            }
            ClearAllItems clearAllItems = (ClearAllItems) other;
            return Intrinsics.areEqual(this.allOptions, clearAllItems.allOptions) && Intrinsics.areEqual(this.moreOptionsText, clearAllItems.moreOptionsText);
        }

        public final List<SelectSingleOption> getAllOptions$RabbitAndroidCommon_release() {
            return this.allOptions;
        }

        public final String getMoreOptionsText$RabbitAndroidCommon_release() {
            return this.moreOptionsText;
        }

        public int hashCode() {
            return this.moreOptionsText.hashCode() + (this.allOptions.hashCode() * 31);
        }

        public String toString() {
            return Fragment$$ExternalSyntheticOutline0.m("ClearAllItems(allOptions=", ", moreOptionsText=", this.moreOptionsText, CrashDetailKeys.CLOSED_PARENTHESIS, this.allOptions);
        }
    }

    /* JADX INFO: compiled from: SelectSingleOptionInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0004HÀ\u0003¢\u0006\u0002\b\u000fJ#\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionViewState$HideAllExcept;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionViewState;", "allOptions", "", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOption;", "visibleOption", "<init>", "(Ljava/util/List;Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOption;)V", "getAllOptions$RabbitAndroidCommon_release", "()Ljava/util/List;", "getVisibleOption$RabbitAndroidCommon_release", "()Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOption;", "component1", "component1$RabbitAndroidCommon_release", "component2", "component2$RabbitAndroidCommon_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class HideAllExcept extends SelectSingleOptionViewState {
        public static final int $stable = 8;
        private final List<SelectSingleOption> allOptions;
        private final SelectSingleOption visibleOption;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public HideAllExcept(List<? extends SelectSingleOption> allOptions, SelectSingleOption visibleOption) {
            super(null);
            Intrinsics.checkNotNullParameter(allOptions, "allOptions");
            Intrinsics.checkNotNullParameter(visibleOption, "visibleOption");
            this.allOptions = allOptions;
            this.visibleOption = visibleOption;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HideAllExcept copy$default(HideAllExcept hideAllExcept, List list, SelectSingleOption selectSingleOption, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = hideAllExcept.allOptions;
            }
            if ((i2 & 2) != 0) {
                selectSingleOption = hideAllExcept.visibleOption;
            }
            return hideAllExcept.copy(list, selectSingleOption);
        }

        public final List<SelectSingleOption> component1$RabbitAndroidCommon_release() {
            return this.allOptions;
        }

        /* JADX INFO: renamed from: component2$RabbitAndroidCommon_release, reason: from getter */
        public final SelectSingleOption getVisibleOption() {
            return this.visibleOption;
        }

        public final HideAllExcept copy(List<? extends SelectSingleOption> allOptions, SelectSingleOption visibleOption) {
            Intrinsics.checkNotNullParameter(allOptions, "allOptions");
            Intrinsics.checkNotNullParameter(visibleOption, "visibleOption");
            return new HideAllExcept(allOptions, visibleOption);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HideAllExcept)) {
                return false;
            }
            HideAllExcept hideAllExcept = (HideAllExcept) other;
            return Intrinsics.areEqual(this.allOptions, hideAllExcept.allOptions) && Intrinsics.areEqual(this.visibleOption, hideAllExcept.visibleOption);
        }

        public final List<SelectSingleOption> getAllOptions$RabbitAndroidCommon_release() {
            return this.allOptions;
        }

        public final SelectSingleOption getVisibleOption$RabbitAndroidCommon_release() {
            return this.visibleOption;
        }

        public int hashCode() {
            return this.visibleOption.hashCode() + (this.allOptions.hashCode() * 31);
        }

        public String toString() {
            return "HideAllExcept(allOptions=" + this.allOptions + ", visibleOption=" + this.visibleOption + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: SelectSingleOptionInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionViewState$Idle;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionViewState;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Idle extends SelectSingleOptionViewState {
        public static final int $stable = 0;
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SelectSingleOptionInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\u000eJ\u000e\u0010\u000f\u001a\u00020\u0006HÀ\u0003¢\u0006\u0002\b\u0010J#\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0006HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionViewState$Setup;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionViewState;", "options", "", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOption;", "moreOptionsText", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getOptions$RabbitAndroidCommon_release", "()Ljava/util/List;", "getMoreOptionsText$RabbitAndroidCommon_release", "()Ljava/lang/String;", "component1", "component1$RabbitAndroidCommon_release", "component2", "component2$RabbitAndroidCommon_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends SelectSingleOptionViewState {
        public static final int $stable = 8;
        private final String moreOptionsText;
        private final List<SelectSingleOption> options;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Setup(List<? extends SelectSingleOption> options, String moreOptionsText) {
            super(null);
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(moreOptionsText, "moreOptionsText");
            this.options = options;
            this.moreOptionsText = moreOptionsText;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Setup copy$default(Setup setup, List list, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = setup.options;
            }
            if ((i2 & 2) != 0) {
                str = setup.moreOptionsText;
            }
            return setup.copy(list, str);
        }

        public final List<SelectSingleOption> component1$RabbitAndroidCommon_release() {
            return this.options;
        }

        /* JADX INFO: renamed from: component2$RabbitAndroidCommon_release, reason: from getter */
        public final String getMoreOptionsText() {
            return this.moreOptionsText;
        }

        public final Setup copy(List<? extends SelectSingleOption> options, String moreOptionsText) {
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(moreOptionsText, "moreOptionsText");
            return new Setup(options, moreOptionsText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Setup)) {
                return false;
            }
            Setup setup = (Setup) other;
            return Intrinsics.areEqual(this.options, setup.options) && Intrinsics.areEqual(this.moreOptionsText, setup.moreOptionsText);
        }

        public final String getMoreOptionsText$RabbitAndroidCommon_release() {
            return this.moreOptionsText;
        }

        public final List<SelectSingleOption> getOptions$RabbitAndroidCommon_release() {
            return this.options;
        }

        public int hashCode() {
            return this.moreOptionsText.hashCode() + (this.options.hashCode() * 31);
        }

        public String toString() {
            return Fragment$$ExternalSyntheticOutline0.m("Setup(options=", ", moreOptionsText=", this.moreOptionsText, CrashDetailKeys.CLOSED_PARENTHESIS, this.options);
        }
    }

    /* JADX INFO: compiled from: SelectSingleOptionInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\u0012J\u000e\u0010\u0013\u001a\u00020\u0006HÀ\u0003¢\u0006\u0002\b\u0014J\u000e\u0010\u0015\u001a\u00020\bHÀ\u0003¢\u0006\u0002\b\u0016J-\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0006HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionViewState$SetupWithOptionSelected;", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOptionViewState;", "options", "", "Lcom/amazon/rabbit/android/presentation/selectsingleoption/SelectSingleOption;", "moreOptionsText", "", ViewProps.POSITION, "", "<init>", "(Ljava/util/List;Ljava/lang/String;I)V", "getOptions$RabbitAndroidCommon_release", "()Ljava/util/List;", "getMoreOptionsText$RabbitAndroidCommon_release", "()Ljava/lang/String;", "getPosition$RabbitAndroidCommon_release", "()I", "component1", "component1$RabbitAndroidCommon_release", "component2", "component2$RabbitAndroidCommon_release", "component3", "component3$RabbitAndroidCommon_release", "copy", "equals", "", "other", "", "hashCode", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SetupWithOptionSelected extends SelectSingleOptionViewState {
        public static final int $stable = 8;
        private final String moreOptionsText;
        private final List<SelectSingleOption> options;
        private final int position;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SetupWithOptionSelected(List<? extends SelectSingleOption> options, String moreOptionsText, int i2) {
            super(null);
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(moreOptionsText, "moreOptionsText");
            this.options = options;
            this.moreOptionsText = moreOptionsText;
            this.position = i2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SetupWithOptionSelected copy$default(SetupWithOptionSelected setupWithOptionSelected, List list, String str, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                list = setupWithOptionSelected.options;
            }
            if ((i3 & 2) != 0) {
                str = setupWithOptionSelected.moreOptionsText;
            }
            if ((i3 & 4) != 0) {
                i2 = setupWithOptionSelected.position;
            }
            return setupWithOptionSelected.copy(list, str, i2);
        }

        public final List<SelectSingleOption> component1$RabbitAndroidCommon_release() {
            return this.options;
        }

        /* JADX INFO: renamed from: component2$RabbitAndroidCommon_release, reason: from getter */
        public final String getMoreOptionsText() {
            return this.moreOptionsText;
        }

        /* JADX INFO: renamed from: component3$RabbitAndroidCommon_release, reason: from getter */
        public final int getPosition() {
            return this.position;
        }

        public final SetupWithOptionSelected copy(List<? extends SelectSingleOption> options, String moreOptionsText, int position) {
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(moreOptionsText, "moreOptionsText");
            return new SetupWithOptionSelected(options, moreOptionsText, position);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetupWithOptionSelected)) {
                return false;
            }
            SetupWithOptionSelected setupWithOptionSelected = (SetupWithOptionSelected) other;
            return Intrinsics.areEqual(this.options, setupWithOptionSelected.options) && Intrinsics.areEqual(this.moreOptionsText, setupWithOptionSelected.moreOptionsText) && this.position == setupWithOptionSelected.position;
        }

        public final String getMoreOptionsText$RabbitAndroidCommon_release() {
            return this.moreOptionsText;
        }

        public final List<SelectSingleOption> getOptions$RabbitAndroidCommon_release() {
            return this.options;
        }

        public final int getPosition$RabbitAndroidCommon_release() {
            return this.position;
        }

        public int hashCode() {
            return Integer.hashCode(this.position) + c$$ExternalSyntheticOutline0.m(this.options.hashCode() * 31, 31, this.moreOptionsText);
        }

        public String toString() {
            List<SelectSingleOption> list = this.options;
            return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.position, DeviceSetting$Builder$$ExternalSyntheticOutline0.m("SetupWithOptionSelected(options=", ", moreOptionsText=", this.moreOptionsText, ", position=", list));
        }
    }

    private SelectSingleOptionViewState() {
    }

    public /* synthetic */ SelectSingleOptionViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
