package com.amazon.rabbit.android.presentation.acknowledgement;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AcknowledgeItemRow.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "<init>", "()V", "SpooPackage", "Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemRow$SpooPackage;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AcknowledgeItemRow implements TreeNodeValue {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: AcknowledgeItemRow.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemRow$SpooPackage;", "Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemRow;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "isSameItemAs", "", "other", "", "component1", "copy", "equals", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SpooPackage extends AcknowledgeItemRow {
        public static final int $stable = 0;
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SpooPackage(String id) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        public static /* synthetic */ SpooPackage copy$default(SpooPackage spooPackage, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = spooPackage.id;
            }
            return spooPackage.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final SpooPackage copy(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new SpooPackage(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SpooPackage) && Intrinsics.areEqual(this.id, ((SpooPackage) other).id);
        }

        public final String getId() {
            return this.id;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        @Override // com.amazon.treeadapter.TreeNodeValue
        public boolean isSameItemAs(Object other) {
            Intrinsics.checkNotNullParameter(other, "other");
            String str = this.id;
            SpooPackage spooPackage = other instanceof SpooPackage ? (SpooPackage) other : null;
            return Intrinsics.areEqual(str, spooPackage != null ? spooPackage.id : null);
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("SpooPackage(id=", this.id, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private AcknowledgeItemRow() {
    }

    public /* synthetic */ AcknowledgeItemRow(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
