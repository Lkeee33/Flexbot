package com.amazon.flex.scheduling.unified.endofroute;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.vegas.presentation.VegasViewEvent;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EndOfRouteViewEvent.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/unified/endofroute/EndOfRouteViewEvent;", "Lcom/amazon/flex/scheduling/vegas/presentation/VegasViewEvent;", "LoadStationInfo", "ObserveIO", "Lcom/amazon/flex/scheduling/unified/endofroute/EndOfRouteViewEvent$LoadStationInfo;", "Lcom/amazon/flex/scheduling/unified/endofroute/EndOfRouteViewEvent$ObserveIO;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EndOfRouteViewEvent extends VegasViewEvent {

    /* JADX INFO: compiled from: EndOfRouteViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/unified/endofroute/EndOfRouteViewEvent$LoadStationInfo;", "Lcom/amazon/flex/scheduling/unified/endofroute/EndOfRouteViewEvent;", "lastBlockServiceArea", "", "<init>", "(Ljava/lang/String;)V", "getLastBlockServiceArea", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LoadStationInfo implements EndOfRouteViewEvent {
        public static final int $stable = 0;
        private final String lastBlockServiceArea;

        public LoadStationInfo(String lastBlockServiceArea) {
            Intrinsics.checkNotNullParameter(lastBlockServiceArea, "lastBlockServiceArea");
            this.lastBlockServiceArea = lastBlockServiceArea;
        }

        public static /* synthetic */ LoadStationInfo copy$default(LoadStationInfo loadStationInfo, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = loadStationInfo.lastBlockServiceArea;
            }
            return loadStationInfo.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLastBlockServiceArea() {
            return this.lastBlockServiceArea;
        }

        public final LoadStationInfo copy(String lastBlockServiceArea) {
            Intrinsics.checkNotNullParameter(lastBlockServiceArea, "lastBlockServiceArea");
            return new LoadStationInfo(lastBlockServiceArea);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadStationInfo) && Intrinsics.areEqual(this.lastBlockServiceArea, ((LoadStationInfo) other).lastBlockServiceArea);
        }

        public final String getLastBlockServiceArea() {
            return this.lastBlockServiceArea;
        }

        public int hashCode() {
            return this.lastBlockServiceArea.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("LoadStationInfo(lastBlockServiceArea=", this.lastBlockServiceArea, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: EndOfRouteViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/unified/endofroute/EndOfRouteViewEvent$ObserveIO;", "Lcom/amazon/flex/scheduling/unified/endofroute/EndOfRouteViewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ObserveIO implements EndOfRouteViewEvent {
        public static final int $stable = 0;
        public static final ObserveIO INSTANCE = new ObserveIO();

        private ObserveIO() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ObserveIO);
        }

        public int hashCode() {
            return 135528217;
        }

        public String toString() {
            return "ObserveIO";
        }
    }
}
