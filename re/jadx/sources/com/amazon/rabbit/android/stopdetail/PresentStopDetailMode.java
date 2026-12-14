package com.amazon.rabbit.android.stopdetail;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentStopDetailMode.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/PresentStopDetailMode;", "Ljava/io/Serializable;", "<init>", "()V", "StopOverview", "SubstopSelection", "Scan", "GatherPackageMode", "Lcom/amazon/rabbit/android/stopdetail/PresentStopDetailMode$GatherPackageMode;", "Lcom/amazon/rabbit/android/stopdetail/PresentStopDetailMode$Scan;", "Lcom/amazon/rabbit/android/stopdetail/PresentStopDetailMode$StopOverview;", "Lcom/amazon/rabbit/android/stopdetail/PresentStopDetailMode$SubstopSelection;", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PresentStopDetailMode implements Serializable {

    /* JADX INFO: compiled from: PresentStopDetailMode.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/PresentStopDetailMode$GatherPackageMode;", "Lcom/amazon/rabbit/android/stopdetail/PresentStopDetailMode;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GatherPackageMode extends PresentStopDetailMode {
        public static final GatherPackageMode INSTANCE = new GatherPackageMode();

        private GatherPackageMode() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof GatherPackageMode);
        }

        public int hashCode() {
            return 1349977708;
        }

        public String toString() {
            return "GatherPackageMode";
        }
    }

    /* JADX INFO: compiled from: PresentStopDetailMode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/PresentStopDetailMode$Scan;", "Lcom/amazon/rabbit/android/stopdetail/PresentStopDetailMode;", "<init>", "()V", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Scan extends PresentStopDetailMode {
        public static final Scan INSTANCE = new Scan();

        private Scan() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PresentStopDetailMode.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/PresentStopDetailMode$StopOverview;", "Lcom/amazon/rabbit/android/stopdetail/PresentStopDetailMode;", "showPhotoAttributes", "", "scope", "Lcom/amazon/rabbit/android/stopdetail/PresentStopDetailScope;", "<init>", "(ZLcom/amazon/rabbit/android/stopdetail/PresentStopDetailScope;)V", "getShowPhotoAttributes", "()Z", "getScope", "()Lcom/amazon/rabbit/android/stopdetail/PresentStopDetailScope;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StopOverview extends PresentStopDetailMode {
        private final PresentStopDetailScope scope;
        private final boolean showPhotoAttributes;

        /* JADX WARN: Multi-variable type inference failed */
        public StopOverview() {
            this(false, null, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StopOverview(boolean z2, PresentStopDetailScope scope) {
            super(null);
            Intrinsics.checkNotNullParameter(scope, "scope");
            this.showPhotoAttributes = z2;
            this.scope = scope;
        }

        public /* synthetic */ StopOverview(boolean z2, PresentStopDetailScope presentStopDetailScope, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? PresentStopDetailScope.IGNORE : presentStopDetailScope);
        }

        public static /* synthetic */ StopOverview copy$default(StopOverview stopOverview, boolean z2, PresentStopDetailScope presentStopDetailScope, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = stopOverview.showPhotoAttributes;
            }
            if ((i2 & 2) != 0) {
                presentStopDetailScope = stopOverview.scope;
            }
            return stopOverview.copy(z2, presentStopDetailScope);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getShowPhotoAttributes() {
            return this.showPhotoAttributes;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PresentStopDetailScope getScope() {
            return this.scope;
        }

        public final StopOverview copy(boolean showPhotoAttributes, PresentStopDetailScope scope) {
            Intrinsics.checkNotNullParameter(scope, "scope");
            return new StopOverview(showPhotoAttributes, scope);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StopOverview)) {
                return false;
            }
            StopOverview stopOverview = (StopOverview) other;
            return this.showPhotoAttributes == stopOverview.showPhotoAttributes && this.scope == stopOverview.scope;
        }

        public final PresentStopDetailScope getScope() {
            return this.scope;
        }

        public final boolean getShowPhotoAttributes() {
            return this.showPhotoAttributes;
        }

        public int hashCode() {
            return this.scope.hashCode() + (Boolean.hashCode(this.showPhotoAttributes) * 31);
        }

        public String toString() {
            return "StopOverview(showPhotoAttributes=" + this.showPhotoAttributes + ", scope=" + this.scope + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: PresentStopDetailMode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/PresentStopDetailMode$SubstopSelection;", "Lcom/amazon/rabbit/android/stopdetail/PresentStopDetailMode;", "<init>", "()V", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SubstopSelection extends PresentStopDetailMode {
        public static final SubstopSelection INSTANCE = new SubstopSelection();

        private SubstopSelection() {
            super(null);
        }
    }

    private PresentStopDetailMode() {
    }

    public /* synthetic */ PresentStopDetailMode(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
