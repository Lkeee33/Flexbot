package com.amazon.rabbit.android.onroad.presentation.notifypackagesrelocated;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotifyPackagesRelocatedInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/notifypackagesrelocated/NotifyPackagesRelocatedEvent;", "", "<init>", "()V", "CreateListItems", "PrimaryButtonPressed", "Lcom/amazon/rabbit/android/onroad/presentation/notifypackagesrelocated/NotifyPackagesRelocatedEvent$CreateListItems;", "Lcom/amazon/rabbit/android/onroad/presentation/notifypackagesrelocated/NotifyPackagesRelocatedEvent$PrimaryButtonPressed;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NotifyPackagesRelocatedEvent {

    /* JADX INFO: compiled from: NotifyPackagesRelocatedInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/notifypackagesrelocated/NotifyPackagesRelocatedEvent$CreateListItems;", "Lcom/amazon/rabbit/android/onroad/presentation/notifypackagesrelocated/NotifyPackagesRelocatedEvent;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CreateListItems extends NotifyPackagesRelocatedEvent {
        public static final CreateListItems INSTANCE = new CreateListItems();

        private CreateListItems() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NotifyPackagesRelocatedInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\nJ\u0019\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0004HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/notifypackagesrelocated/NotifyPackagesRelocatedEvent$PrimaryButtonPressed;", "Lcom/amazon/rabbit/android/onroad/presentation/notifypackagesrelocated/NotifyPackagesRelocatedEvent;", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "", "", "<init>", "(Ljava/util/List;)V", "getScannableIds$RabbitAndroidOnRoad_release", "()Ljava/util/List;", "component1", "component1$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PrimaryButtonPressed extends NotifyPackagesRelocatedEvent {
        private final List<String> scannableIds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PrimaryButtonPressed(List<String> scannableIds) {
            super(null);
            Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
            this.scannableIds = scannableIds;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PrimaryButtonPressed copy$default(PrimaryButtonPressed primaryButtonPressed, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = primaryButtonPressed.scannableIds;
            }
            return primaryButtonPressed.copy(list);
        }

        public final List<String> component1$RabbitAndroidOnRoad_release() {
            return this.scannableIds;
        }

        public final PrimaryButtonPressed copy(List<String> scannableIds) {
            Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
            return new PrimaryButtonPressed(scannableIds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PrimaryButtonPressed) && Intrinsics.areEqual(this.scannableIds, ((PrimaryButtonPressed) other).scannableIds);
        }

        public final List<String> getScannableIds$RabbitAndroidOnRoad_release() {
            return this.scannableIds;
        }

        public int hashCode() {
            return this.scannableIds.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("PrimaryButtonPressed(scannableIds=", CrashDetailKeys.CLOSED_PARENTHESIS, this.scannableIds);
        }
    }

    private NotifyPackagesRelocatedEvent() {
    }

    public /* synthetic */ NotifyPackagesRelocatedEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
