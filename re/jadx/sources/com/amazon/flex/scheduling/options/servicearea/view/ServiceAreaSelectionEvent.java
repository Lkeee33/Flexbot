package com.amazon.flex.scheduling.options.servicearea.view;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.mvi.ViewEvent;
import com.amazon.rabbit.android.business.swa.containers.controllers.ShipperContainerMessagePayload;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServiceAreaSelectionEvent.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionEvent;", "Lcom/amazon/flex/scheduling/mvi/ViewEvent;", "<init>", "()V", "LoadServiceAreas", "SelectPrimaryServiceArea", "EmailSupportAction", "LogOutAction", "Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionEvent$EmailSupportAction;", "Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionEvent$LoadServiceAreas;", "Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionEvent$LogOutAction;", "Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionEvent$SelectPrimaryServiceArea;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ServiceAreaSelectionEvent implements ViewEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ServiceAreaSelectionEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionEvent$EmailSupportAction;", "Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EmailSupportAction extends ServiceAreaSelectionEvent {
        public static final int $stable = 0;
        public static final EmailSupportAction INSTANCE = new EmailSupportAction();

        private EmailSupportAction() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ServiceAreaSelectionEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionEvent$LoadServiceAreas;", "Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LoadServiceAreas extends ServiceAreaSelectionEvent {
        public static final int $stable = 0;
        public static final LoadServiceAreas INSTANCE = new LoadServiceAreas();

        private LoadServiceAreas() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ServiceAreaSelectionEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionEvent$LogOutAction;", "Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionEvent;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LogOutAction extends ServiceAreaSelectionEvent {
        public static final int $stable = 0;
        public static final LogOutAction INSTANCE = new LogOutAction();

        private LogOutAction() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ServiceAreaSelectionEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionEvent$SelectPrimaryServiceArea;", "Lcom/amazon/flex/scheduling/options/servicearea/view/ServiceAreaSelectionEvent;", ShipperContainerMessagePayload.SERVICE_AREA_ID, "", "<init>", "(Ljava/lang/String;)V", "getServiceAreaId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SelectPrimaryServiceArea extends ServiceAreaSelectionEvent {
        public static final int $stable = 0;
        private final String serviceAreaId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectPrimaryServiceArea(String serviceAreaId) {
            super(null);
            Intrinsics.checkNotNullParameter(serviceAreaId, "serviceAreaId");
            this.serviceAreaId = serviceAreaId;
        }

        public static /* synthetic */ SelectPrimaryServiceArea copy$default(SelectPrimaryServiceArea selectPrimaryServiceArea, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = selectPrimaryServiceArea.serviceAreaId;
            }
            return selectPrimaryServiceArea.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getServiceAreaId() {
            return this.serviceAreaId;
        }

        public final SelectPrimaryServiceArea copy(String serviceAreaId) {
            Intrinsics.checkNotNullParameter(serviceAreaId, "serviceAreaId");
            return new SelectPrimaryServiceArea(serviceAreaId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SelectPrimaryServiceArea) && Intrinsics.areEqual(this.serviceAreaId, ((SelectPrimaryServiceArea) other).serviceAreaId);
        }

        public final String getServiceAreaId() {
            return this.serviceAreaId;
        }

        public int hashCode() {
            return this.serviceAreaId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("SelectPrimaryServiceArea(serviceAreaId=", this.serviceAreaId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ServiceAreaSelectionEvent() {
    }

    public /* synthetic */ ServiceAreaSelectionEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
