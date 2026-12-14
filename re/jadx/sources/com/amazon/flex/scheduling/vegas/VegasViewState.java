package com.amazon.flex.scheduling.vegas;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.muxer.MuxerUtil$$ExternalSyntheticOutline0;
import com.amazon.flex.scheduling.mvi.ViewState;
import com.amazon.flex.scheduling.vegas.presentation.models.VegasRow;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.breaks.business.BreaksMetricsHelper;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VegasViewState.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001:\n\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/VegasViewState;", "Lcom/amazon/flex/scheduling/mvi/ViewState;", "DisplayErrorScreen", "DisplayLoadingScreen", "DisplayVegasList", "DisplayToastBanner", "GoBack", "FAQLink", "OpenCardDetails", "OpenFilterDetails", "SetListRefreshRate", "ShowHideExpanderViewContent", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface VegasViewState extends ViewState {

    /* JADX INFO: compiled from: VegasViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/VegasViewState$DisplayErrorScreen;", "Lcom/amazon/flex/scheduling/vegas/VegasViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayErrorScreen implements VegasViewState {
        public static final int $stable = 0;
        public static final DisplayErrorScreen INSTANCE = new DisplayErrorScreen();

        private DisplayErrorScreen() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DisplayErrorScreen);
        }

        public int hashCode() {
            return 652952664;
        }

        public String toString() {
            return "DisplayErrorScreen";
        }
    }

    /* JADX INFO: compiled from: VegasViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/VegasViewState$DisplayLoadingScreen;", "Lcom/amazon/flex/scheduling/vegas/VegasViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayLoadingScreen implements VegasViewState {
        public static final int $stable = 0;
        public static final DisplayLoadingScreen INSTANCE = new DisplayLoadingScreen();

        private DisplayLoadingScreen() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DisplayLoadingScreen);
        }

        public int hashCode() {
            return -2109195380;
        }

        public String toString() {
            return "DisplayLoadingScreen";
        }
    }

    /* JADX INFO: compiled from: VegasViewState.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/VegasViewState$DisplayToastBanner;", "Lcom/amazon/flex/scheduling/vegas/VegasViewState;", BreaksMetricsHelper.TOAST_METRIC_TAG, "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", "<init>", "(Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;)V", "getToast", "()Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayToastBanner implements VegasViewState {
        public static final int $stable = 8;
        private final VegasRow toast;

        public DisplayToastBanner(VegasRow toast) {
            Intrinsics.checkNotNullParameter(toast, "toast");
            this.toast = toast;
        }

        public static /* synthetic */ DisplayToastBanner copy$default(DisplayToastBanner displayToastBanner, VegasRow vegasRow, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                vegasRow = displayToastBanner.toast;
            }
            return displayToastBanner.copy(vegasRow);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VegasRow getToast() {
            return this.toast;
        }

        public final DisplayToastBanner copy(VegasRow toast) {
            Intrinsics.checkNotNullParameter(toast, "toast");
            return new DisplayToastBanner(toast);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayToastBanner) && Intrinsics.areEqual(this.toast, ((DisplayToastBanner) other).toast);
        }

        public final VegasRow getToast() {
            return this.toast;
        }

        public int hashCode() {
            return this.toast.hashCode();
        }

        public String toString() {
            return "DisplayToastBanner(toast=" + this.toast + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: VegasViewState.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/VegasViewState$DisplayVegasList;", "Lcom/amazon/flex/scheduling/vegas/VegasViewState;", "rows", "", "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", "<init>", "(Ljava/util/List;)V", "getRows", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayVegasList implements VegasViewState {
        public static final int $stable = 8;
        private final List<VegasRow> rows;

        /* JADX WARN: Multi-variable type inference failed */
        public DisplayVegasList(List<? extends VegasRow> rows) {
            Intrinsics.checkNotNullParameter(rows, "rows");
            this.rows = rows;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DisplayVegasList copy$default(DisplayVegasList displayVegasList, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = displayVegasList.rows;
            }
            return displayVegasList.copy(list);
        }

        public final List<VegasRow> component1() {
            return this.rows;
        }

        public final DisplayVegasList copy(List<? extends VegasRow> rows) {
            Intrinsics.checkNotNullParameter(rows, "rows");
            return new DisplayVegasList(rows);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayVegasList) && Intrinsics.areEqual(this.rows, ((DisplayVegasList) other).rows);
        }

        public final List<VegasRow> getRows() {
            return this.rows;
        }

        public int hashCode() {
            return this.rows.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("DisplayVegasList(rows=", CrashDetailKeys.CLOSED_PARENTHESIS, this.rows);
        }
    }

    /* JADX INFO: compiled from: VegasViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/VegasViewState$FAQLink;", "Lcom/amazon/flex/scheduling/vegas/VegasViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FAQLink implements VegasViewState {
        public static final int $stable = 0;
        public static final FAQLink INSTANCE = new FAQLink();

        private FAQLink() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof FAQLink);
        }

        public int hashCode() {
            return -144123382;
        }

        public String toString() {
            return "FAQLink";
        }
    }

    /* JADX INFO: compiled from: VegasViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/VegasViewState$GoBack;", "Lcom/amazon/flex/scheduling/vegas/VegasViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GoBack implements VegasViewState {
        public static final int $stable = 0;
        public static final GoBack INSTANCE = new GoBack();

        private GoBack() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof GoBack);
        }

        public int hashCode() {
            return 2005697749;
        }

        public String toString() {
            return "GoBack";
        }
    }

    /* JADX INFO: compiled from: VegasViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/VegasViewState$OpenCardDetails;", "Lcom/amazon/flex/scheduling/vegas/VegasViewState;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OpenCardDetails implements VegasViewState {
        public static final int $stable = 0;
        private final String id;

        public OpenCardDetails(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        public static /* synthetic */ OpenCardDetails copy$default(OpenCardDetails openCardDetails, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = openCardDetails.id;
            }
            return openCardDetails.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final OpenCardDetails copy(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new OpenCardDetails(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OpenCardDetails) && Intrinsics.areEqual(this.id, ((OpenCardDetails) other).id);
        }

        public final String getId() {
            return this.id;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("OpenCardDetails(id=", this.id, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: VegasViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/VegasViewState$OpenFilterDetails;", "Lcom/amazon/flex/scheduling/vegas/VegasViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OpenFilterDetails implements VegasViewState {
        public static final int $stable = 0;
        public static final OpenFilterDetails INSTANCE = new OpenFilterDetails();

        private OpenFilterDetails() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OpenFilterDetails);
        }

        public int hashCode() {
            return -1341515046;
        }

        public String toString() {
            return "OpenFilterDetails";
        }
    }

    /* JADX INFO: compiled from: VegasViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/VegasViewState$SetListRefreshRate;", "Lcom/amazon/flex/scheduling/vegas/VegasViewState;", "rate", "", "<init>", "(J)V", "getRate", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SetListRefreshRate implements VegasViewState {
        public static final int $stable = 0;
        private final long rate;

        public SetListRefreshRate(long j2) {
            this.rate = j2;
        }

        public static /* synthetic */ SetListRefreshRate copy$default(SetListRefreshRate setListRefreshRate, long j2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j2 = setListRefreshRate.rate;
            }
            return setListRefreshRate.copy(j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getRate() {
            return this.rate;
        }

        public final SetListRefreshRate copy(long rate) {
            return new SetListRefreshRate(rate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SetListRefreshRate) && this.rate == ((SetListRefreshRate) other).rate;
        }

        public final long getRate() {
            return this.rate;
        }

        public int hashCode() {
            return Long.hashCode(this.rate);
        }

        public String toString() {
            return MuxerUtil$$ExternalSyntheticOutline0.m(this.rate, "SetListRefreshRate(rate=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: VegasViewState.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/VegasViewState$ShowHideExpanderViewContent;", "Lcom/amazon/flex/scheduling/vegas/VegasViewState;", "isOpen", "", "rows", "", "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", "<init>", "(ZLjava/util/List;)V", "()Z", "getRows", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowHideExpanderViewContent implements VegasViewState {
        public static final int $stable = 8;
        private final boolean isOpen;
        private final List<VegasRow> rows;

        /* JADX WARN: Multi-variable type inference failed */
        public ShowHideExpanderViewContent(boolean z2, List<? extends VegasRow> rows) {
            Intrinsics.checkNotNullParameter(rows, "rows");
            this.isOpen = z2;
            this.rows = rows;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ShowHideExpanderViewContent copy$default(ShowHideExpanderViewContent showHideExpanderViewContent, boolean z2, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = showHideExpanderViewContent.isOpen;
            }
            if ((i2 & 2) != 0) {
                list = showHideExpanderViewContent.rows;
            }
            return showHideExpanderViewContent.copy(z2, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsOpen() {
            return this.isOpen;
        }

        public final List<VegasRow> component2() {
            return this.rows;
        }

        public final ShowHideExpanderViewContent copy(boolean isOpen, List<? extends VegasRow> rows) {
            Intrinsics.checkNotNullParameter(rows, "rows");
            return new ShowHideExpanderViewContent(isOpen, rows);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowHideExpanderViewContent)) {
                return false;
            }
            ShowHideExpanderViewContent showHideExpanderViewContent = (ShowHideExpanderViewContent) other;
            return this.isOpen == showHideExpanderViewContent.isOpen && Intrinsics.areEqual(this.rows, showHideExpanderViewContent.rows);
        }

        public final List<VegasRow> getRows() {
            return this.rows;
        }

        public int hashCode() {
            return this.rows.hashCode() + (Boolean.hashCode(this.isOpen) * 31);
        }

        public final boolean isOpen() {
            return this.isOpen;
        }

        public String toString() {
            return "ShowHideExpanderViewContent(isOpen=" + this.isOpen + ", rows=" + this.rows + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }
}
