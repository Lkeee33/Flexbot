package com.amazon.flex.scheduling.vegas.presentation;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.mvi.ViewEvent;
import com.amazon.flex.scheduling.vegas.presentation.models.VegasRow;
import com.amazon.flex.scheduling.vegas.presentation.views.model.FilterButtonType;
import com.amazon.flex.scheduling.vegas.presentation.views.model.NavigationDestination;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VegasViewEvent.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001:\t\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/VegasViewEvent;", "Lcom/amazon/flex/scheduling/mvi/ViewEvent;", "ExpanderClick", "FAQLinkClick", "LargeVehicleInfoClick", "FilterButtonClick", "GoBackButtonClick", "HandleCardClick", "NavigationButtonClick", "OnActionResponse", "OnIOMapResponse", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface VegasViewEvent extends ViewEvent {

    /* JADX INFO: compiled from: VegasViewEvent.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/VegasViewEvent$ExpanderClick;", "Lcom/amazon/flex/scheduling/vegas/presentation/VegasViewEvent;", "isOpen", "", "expanderContent", "", "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", "<init>", "(ZLjava/util/List;)V", "()Z", "getExpanderContent", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ExpanderClick implements VegasViewEvent {
        public static final int $stable = 8;
        private final List<VegasRow> expanderContent;
        private final boolean isOpen;

        /* JADX WARN: Multi-variable type inference failed */
        public ExpanderClick(boolean z2, List<? extends VegasRow> expanderContent) {
            Intrinsics.checkNotNullParameter(expanderContent, "expanderContent");
            this.isOpen = z2;
            this.expanderContent = expanderContent;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ExpanderClick copy$default(ExpanderClick expanderClick, boolean z2, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = expanderClick.isOpen;
            }
            if ((i2 & 2) != 0) {
                list = expanderClick.expanderContent;
            }
            return expanderClick.copy(z2, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsOpen() {
            return this.isOpen;
        }

        public final List<VegasRow> component2() {
            return this.expanderContent;
        }

        public final ExpanderClick copy(boolean isOpen, List<? extends VegasRow> expanderContent) {
            Intrinsics.checkNotNullParameter(expanderContent, "expanderContent");
            return new ExpanderClick(isOpen, expanderContent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExpanderClick)) {
                return false;
            }
            ExpanderClick expanderClick = (ExpanderClick) other;
            return this.isOpen == expanderClick.isOpen && Intrinsics.areEqual(this.expanderContent, expanderClick.expanderContent);
        }

        public final List<VegasRow> getExpanderContent() {
            return this.expanderContent;
        }

        public int hashCode() {
            return this.expanderContent.hashCode() + (Boolean.hashCode(this.isOpen) * 31);
        }

        public final boolean isOpen() {
            return this.isOpen;
        }

        public String toString() {
            return "ExpanderClick(isOpen=" + this.isOpen + ", expanderContent=" + this.expanderContent + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: VegasViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/VegasViewEvent$FAQLinkClick;", "Lcom/amazon/flex/scheduling/vegas/presentation/VegasViewEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FAQLinkClick implements VegasViewEvent {
        public static final int $stable = 0;
        public static final FAQLinkClick INSTANCE = new FAQLinkClick();

        private FAQLinkClick() {
        }
    }

    /* JADX INFO: compiled from: VegasViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/VegasViewEvent$FilterButtonClick;", "Lcom/amazon/flex/scheduling/vegas/presentation/VegasViewEvent;", "actionType", "Lcom/amazon/flex/scheduling/vegas/presentation/views/model/FilterButtonType;", "<init>", "(Lcom/amazon/flex/scheduling/vegas/presentation/views/model/FilterButtonType;)V", "getActionType", "()Lcom/amazon/flex/scheduling/vegas/presentation/views/model/FilterButtonType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FilterButtonClick implements VegasViewEvent {
        public static final int $stable = 0;
        private final FilterButtonType actionType;

        public FilterButtonClick(FilterButtonType actionType) {
            Intrinsics.checkNotNullParameter(actionType, "actionType");
            this.actionType = actionType;
        }

        public static /* synthetic */ FilterButtonClick copy$default(FilterButtonClick filterButtonClick, FilterButtonType filterButtonType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                filterButtonType = filterButtonClick.actionType;
            }
            return filterButtonClick.copy(filterButtonType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FilterButtonType getActionType() {
            return this.actionType;
        }

        public final FilterButtonClick copy(FilterButtonType actionType) {
            Intrinsics.checkNotNullParameter(actionType, "actionType");
            return new FilterButtonClick(actionType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FilterButtonClick) && this.actionType == ((FilterButtonClick) other).actionType;
        }

        public final FilterButtonType getActionType() {
            return this.actionType;
        }

        public int hashCode() {
            return this.actionType.hashCode();
        }

        public String toString() {
            return "FilterButtonClick(actionType=" + this.actionType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: VegasViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/VegasViewEvent$GoBackButtonClick;", "Lcom/amazon/flex/scheduling/vegas/presentation/VegasViewEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GoBackButtonClick implements VegasViewEvent {
        public static final int $stable = 0;
        public static final GoBackButtonClick INSTANCE = new GoBackButtonClick();

        private GoBackButtonClick() {
        }
    }

    /* JADX INFO: compiled from: VegasViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/VegasViewEvent$HandleCardClick;", "Lcom/amazon/flex/scheduling/vegas/presentation/VegasViewEvent;", "key", "", "<init>", "(Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class HandleCardClick implements VegasViewEvent {
        public static final int $stable = 0;
        private final String key;

        public HandleCardClick(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.key = key;
        }

        public static /* synthetic */ HandleCardClick copy$default(HandleCardClick handleCardClick, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = handleCardClick.key;
            }
            return handleCardClick.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        public final HandleCardClick copy(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return new HandleCardClick(key);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HandleCardClick) && Intrinsics.areEqual(this.key, ((HandleCardClick) other).key);
        }

        public final String getKey() {
            return this.key;
        }

        public int hashCode() {
            return this.key.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("HandleCardClick(key=", this.key, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: VegasViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/VegasViewEvent$LargeVehicleInfoClick;", "Lcom/amazon/flex/scheduling/vegas/presentation/VegasViewEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LargeVehicleInfoClick implements VegasViewEvent {
        public static final int $stable = 0;
        public static final LargeVehicleInfoClick INSTANCE = new LargeVehicleInfoClick();

        private LargeVehicleInfoClick() {
        }
    }

    /* JADX INFO: compiled from: VegasViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/VegasViewEvent$NavigationButtonClick;", "Lcom/amazon/flex/scheduling/vegas/presentation/VegasViewEvent;", "destination", "Lcom/amazon/flex/scheduling/vegas/presentation/views/model/NavigationDestination;", "<init>", "(Lcom/amazon/flex/scheduling/vegas/presentation/views/model/NavigationDestination;)V", "getDestination", "()Lcom/amazon/flex/scheduling/vegas/presentation/views/model/NavigationDestination;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NavigationButtonClick implements VegasViewEvent {
        public static final int $stable = 0;
        private final NavigationDestination destination;

        public NavigationButtonClick(NavigationDestination destination) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            this.destination = destination;
        }

        public static /* synthetic */ NavigationButtonClick copy$default(NavigationButtonClick navigationButtonClick, NavigationDestination navigationDestination, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                navigationDestination = navigationButtonClick.destination;
            }
            return navigationButtonClick.copy(navigationDestination);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NavigationDestination getDestination() {
            return this.destination;
        }

        public final NavigationButtonClick copy(NavigationDestination destination) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            return new NavigationButtonClick(destination);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigationButtonClick) && this.destination == ((NavigationButtonClick) other).destination;
        }

        public final NavigationDestination getDestination() {
            return this.destination;
        }

        public int hashCode() {
            return this.destination.hashCode();
        }

        public String toString() {
            return "NavigationButtonClick(destination=" + this.destination + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: VegasViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/VegasViewEvent$OnActionResponse;", "Lcom/amazon/flex/scheduling/vegas/presentation/VegasViewEvent;", "refreshNeeded", "", "<init>", "(Z)V", "getRefreshNeeded", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnActionResponse implements VegasViewEvent {
        public static final int $stable = 0;
        private final boolean refreshNeeded;

        public OnActionResponse(boolean z2) {
            this.refreshNeeded = z2;
        }

        public static /* synthetic */ OnActionResponse copy$default(OnActionResponse onActionResponse, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = onActionResponse.refreshNeeded;
            }
            return onActionResponse.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getRefreshNeeded() {
            return this.refreshNeeded;
        }

        public final OnActionResponse copy(boolean refreshNeeded) {
            return new OnActionResponse(refreshNeeded);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnActionResponse) && this.refreshNeeded == ((OnActionResponse) other).refreshNeeded;
        }

        public final boolean getRefreshNeeded() {
            return this.refreshNeeded;
        }

        public int hashCode() {
            return Boolean.hashCode(this.refreshNeeded);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("OnActionResponse(refreshNeeded=", CrashDetailKeys.CLOSED_PARENTHESIS, this.refreshNeeded);
        }
    }

    /* JADX INFO: compiled from: VegasViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/VegasViewEvent$OnIOMapResponse;", "Lcom/amazon/flex/scheduling/vegas/presentation/VegasViewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnIOMapResponse implements VegasViewEvent {
        public static final int $stable = 0;
        public static final OnIOMapResponse INSTANCE = new OnIOMapResponse();

        private OnIOMapResponse() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OnIOMapResponse);
        }

        public int hashCode() {
            return 1337043235;
        }

        public String toString() {
            return "OnIOMapResponse";
        }
    }
}
