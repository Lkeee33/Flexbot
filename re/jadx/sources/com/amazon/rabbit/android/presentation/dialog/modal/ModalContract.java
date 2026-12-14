package com.amazon.rabbit.android.presentation.dialog.modal;

import a.B$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.annotation.ColorRes;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.compose.runtime.CompositionImpl$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.LinearGradient$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.dialog.ModalRow;
import com.facebook.react.uimanager.ViewProps;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModalContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0003\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J\t\u0010\"\u001a\u00020\u000eHÆ\u0003Jo\u0010#\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0003\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0014\u0010$\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010'\u001a\u00020\bHÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0018R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0018R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006("}, d2 = {"Lcom/amazon/rabbit/android/presentation/dialog/modal/ModalContract;", "", "topRows", "", "Lcom/amazon/rabbit/android/presentation/dialog/ModalRow;", "rows", "bottomRows", "modalType", "", "dismissible", "", "isFullScreen", "isCentral", ViewProps.BACKGROUND_COLOR, "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZZI)V", "getTopRows", "()Ljava/util/List;", "getRows", "getBottomRows", "getModalType", "()Ljava/lang/String;", "getDismissible", "()Z", "getBackgroundColor", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ModalContract {
    public static final int $stable = 8;
    private final int backgroundColor;
    private final List<ModalRow> bottomRows;
    private final boolean dismissible;
    private final boolean isCentral;
    private final boolean isFullScreen;
    private final String modalType;
    private final List<ModalRow> rows;
    private final List<ModalRow> topRows;

    /* JADX WARN: Multi-variable type inference failed */
    public ModalContract(List<? extends ModalRow> list, List<? extends ModalRow> rows, List<? extends ModalRow> list2, String modalType, boolean z2, boolean z3, boolean z4, @ColorRes int i2) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(modalType, "modalType");
        this.topRows = list;
        this.rows = rows;
        this.bottomRows = list2;
        this.modalType = modalType;
        this.dismissible = z2;
        this.isFullScreen = z3;
        this.isCentral = z4;
        this.backgroundColor = i2;
    }

    public /* synthetic */ ModalContract(List list, List list2, List list3, String str, boolean z2, boolean z3, boolean z4, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : list, list2, (i3 & 4) != 0 ? null : list3, str, (i3 & 16) != 0 ? true : z2, (i3 & 32) != 0 ? false : z3, (i3 & 64) != 0 ? false : z4, (i3 & 128) != 0 ? 0 : i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModalContract copy$default(ModalContract modalContract, List list, List list2, List list3, String str, boolean z2, boolean z3, boolean z4, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = modalContract.topRows;
        }
        if ((i3 & 2) != 0) {
            list2 = modalContract.rows;
        }
        if ((i3 & 4) != 0) {
            list3 = modalContract.bottomRows;
        }
        if ((i3 & 8) != 0) {
            str = modalContract.modalType;
        }
        if ((i3 & 16) != 0) {
            z2 = modalContract.dismissible;
        }
        if ((i3 & 32) != 0) {
            z3 = modalContract.isFullScreen;
        }
        if ((i3 & 64) != 0) {
            z4 = modalContract.isCentral;
        }
        if ((i3 & 128) != 0) {
            i2 = modalContract.backgroundColor;
        }
        boolean z5 = z4;
        int i4 = i2;
        boolean z6 = z2;
        boolean z7 = z3;
        return modalContract.copy(list, list2, list3, str, z6, z7, z5, i4);
    }

    public final List<ModalRow> component1() {
        return this.topRows;
    }

    public final List<ModalRow> component2() {
        return this.rows;
    }

    public final List<ModalRow> component3() {
        return this.bottomRows;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getModalType() {
        return this.modalType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getDismissible() {
        return this.dismissible;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsFullScreen() {
        return this.isFullScreen;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsCentral() {
        return this.isCentral;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    public final ModalContract copy(List<? extends ModalRow> topRows, List<? extends ModalRow> rows, List<? extends ModalRow> bottomRows, String modalType, boolean dismissible, boolean isFullScreen, boolean isCentral, @ColorRes int backgroundColor) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(modalType, "modalType");
        return new ModalContract(topRows, rows, bottomRows, modalType, dismissible, isFullScreen, isCentral, backgroundColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModalContract)) {
            return false;
        }
        ModalContract modalContract = (ModalContract) other;
        return Intrinsics.areEqual(this.topRows, modalContract.topRows) && Intrinsics.areEqual(this.rows, modalContract.rows) && Intrinsics.areEqual(this.bottomRows, modalContract.bottomRows) && Intrinsics.areEqual(this.modalType, modalContract.modalType) && this.dismissible == modalContract.dismissible && this.isFullScreen == modalContract.isFullScreen && this.isCentral == modalContract.isCentral && this.backgroundColor == modalContract.backgroundColor;
    }

    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    public final List<ModalRow> getBottomRows() {
        return this.bottomRows;
    }

    public final boolean getDismissible() {
        return this.dismissible;
    }

    public final String getModalType() {
        return this.modalType;
    }

    public final List<ModalRow> getRows() {
        return this.rows;
    }

    public final List<ModalRow> getTopRows() {
        return this.topRows;
    }

    public int hashCode() {
        List<ModalRow> list = this.topRows;
        int iM = B$$ExternalSyntheticOutline0.m((list == null ? 0 : list.hashCode()) * 31, 31, this.rows);
        List<ModalRow> list2 = this.bottomRows;
        return Integer.hashCode(this.backgroundColor) + J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((iM + (list2 != null ? list2.hashCode() : 0)) * 31, 31, this.modalType), 31, this.dismissible), 31, this.isFullScreen), 31, this.isCentral);
    }

    public final boolean isCentral() {
        return this.isCentral;
    }

    public final boolean isFullScreen() {
        return this.isFullScreen;
    }

    public String toString() {
        List<ModalRow> list = this.topRows;
        List<ModalRow> list2 = this.rows;
        List<ModalRow> list3 = this.bottomRows;
        String str = this.modalType;
        boolean z2 = this.dismissible;
        boolean z3 = this.isFullScreen;
        boolean z4 = this.isCentral;
        int i2 = this.backgroundColor;
        StringBuilder sbM = CompositionImpl$$ExternalSyntheticOutline0.m("ModalContract(topRows=", ", rows=", ", bottomRows=", list, list2);
        LinearGradient$$ExternalSyntheticOutline0.m(", modalType=", str, ", dismissible=", sbM, list3);
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z2, ", isFullScreen=", z3, ", isCentral=");
        sbM.append(z4);
        sbM.append(", backgroundColor=");
        sbM.append(i2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
