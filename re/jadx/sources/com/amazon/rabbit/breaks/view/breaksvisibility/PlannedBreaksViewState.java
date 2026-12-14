package com.amazon.rabbit.breaks.view.breaksvisibility;

import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rds.list.RDSListItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlannedBreaksInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/breaks/view/breaksvisibility/PlannedBreaksViewState;", "", "<init>", "()V", "Idle", "InitializeView", "Lcom/amazon/rabbit/breaks/view/breaksvisibility/PlannedBreaksViewState$Idle;", "Lcom/amazon/rabbit/breaks/view/breaksvisibility/PlannedBreaksViewState$InitializeView;", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PlannedBreaksViewState {

    /* JADX INFO: compiled from: PlannedBreaksInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/breaks/view/breaksvisibility/PlannedBreaksViewState$Idle;", "Lcom/amazon/rabbit/breaks/view/breaksvisibility/PlannedBreaksViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Idle extends PlannedBreaksViewState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Idle);
        }

        public int hashCode() {
            return -206733204;
        }

        public String toString() {
            return "Idle";
        }
    }

    /* JADX INFO: compiled from: PlannedBreaksInteractor.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0006HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/breaks/view/breaksvisibility/PlannedBreaksViewState$InitializeView;", "Lcom/amazon/rabbit/breaks/view/breaksvisibility/PlannedBreaksViewState;", "rdsListItems", "", "Lcom/amazon/rds/list/RDSListItem;", "scheduleSubtitle", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getRdsListItems", "()Ljava/util/List;", "getScheduleSubtitle", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InitializeView extends PlannedBreaksViewState {
        private final List<RDSListItem> rdsListItems;
        private final String scheduleSubtitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public InitializeView(List<? extends RDSListItem> rdsListItems, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(rdsListItems, "rdsListItems");
            this.rdsListItems = rdsListItems;
            this.scheduleSubtitle = str;
        }

        public /* synthetic */ InitializeView(List list, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i2 & 2) != 0 ? null : str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InitializeView copy$default(InitializeView initializeView, List list, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = initializeView.rdsListItems;
            }
            if ((i2 & 2) != 0) {
                str = initializeView.scheduleSubtitle;
            }
            return initializeView.copy(list, str);
        }

        public final List<RDSListItem> component1() {
            return this.rdsListItems;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getScheduleSubtitle() {
            return this.scheduleSubtitle;
        }

        public final InitializeView copy(List<? extends RDSListItem> rdsListItems, String scheduleSubtitle) {
            Intrinsics.checkNotNullParameter(rdsListItems, "rdsListItems");
            return new InitializeView(rdsListItems, scheduleSubtitle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InitializeView)) {
                return false;
            }
            InitializeView initializeView = (InitializeView) other;
            return Intrinsics.areEqual(this.rdsListItems, initializeView.rdsListItems) && Intrinsics.areEqual(this.scheduleSubtitle, initializeView.scheduleSubtitle);
        }

        public final List<RDSListItem> getRdsListItems() {
            return this.rdsListItems;
        }

        public final String getScheduleSubtitle() {
            return this.scheduleSubtitle;
        }

        public int hashCode() {
            int iHashCode = this.rdsListItems.hashCode() * 31;
            String str = this.scheduleSubtitle;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return Fragment$$ExternalSyntheticOutline0.m("InitializeView(rdsListItems=", ", scheduleSubtitle=", this.scheduleSubtitle, CrashDetailKeys.CLOSED_PARENTHESIS, this.rdsListItems);
        }
    }

    private PlannedBreaksViewState() {
    }

    public /* synthetic */ PlannedBreaksViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
