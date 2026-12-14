package com.amazon.rabbit.android.presentation.wayfinding.overview;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.geospatial.offline.styles.OfflineStyleProviderImpl;
import com.amazon.rabbit.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WayfindingOverviewInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\u00020\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/presentation/wayfinding/overview/EditStopDisabledDialogType;", "", "<init>", "()V", "headerResId", "", "getHeaderResId", "()I", "setHeaderResId", "(I)V", "bodyResId", "getBodyResId", OfflineStyleProviderImpl.OFFLINE_STATUS, "EditPending", "Lcom/amazon/rabbit/android/presentation/wayfinding/overview/EditStopDisabledDialogType$EditPending;", "Lcom/amazon/rabbit/android/presentation/wayfinding/overview/EditStopDisabledDialogType$Offline;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class EditStopDisabledDialogType {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: WayfindingOverviewInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/wayfinding/overview/EditStopDisabledDialogType$EditPending;", "Lcom/amazon/rabbit/android/presentation/wayfinding/overview/EditStopDisabledDialogType;", "<init>", "()V", "headerResId", "", "getHeaderResId", "()I", "setHeaderResId", "(I)V", "bodyResId", "getBodyResId", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EditPending extends EditStopDisabledDialogType {
        public static final int $stable = 8;
        private final int bodyResId;
        private int headerResId;

        public EditPending() {
            super(null);
            this.headerResId = R.string.wayfinding_overview_edit_stop_update_pending_alert_title;
            this.bodyResId = R.string.wayfinding_overview_edit_stop_update_pending_alert_body;
        }

        @Override // com.amazon.rabbit.android.presentation.wayfinding.overview.EditStopDisabledDialogType
        public int getBodyResId() {
            return this.bodyResId;
        }

        @Override // com.amazon.rabbit.android.presentation.wayfinding.overview.EditStopDisabledDialogType
        public int getHeaderResId() {
            return this.headerResId;
        }

        @Override // com.amazon.rabbit.android.presentation.wayfinding.overview.EditStopDisabledDialogType
        public void setHeaderResId(int i2) {
            this.headerResId = i2;
        }
    }

    /* JADX INFO: compiled from: WayfindingOverviewInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/wayfinding/overview/EditStopDisabledDialogType$Offline;", "Lcom/amazon/rabbit/android/presentation/wayfinding/overview/EditStopDisabledDialogType;", "<init>", "()V", "headerResId", "", "getHeaderResId", "()I", "setHeaderResId", "(I)V", "bodyResId", "getBodyResId", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Offline extends EditStopDisabledDialogType {
        public static final int $stable = 8;
        private final int bodyResId;
        private int headerResId;

        public Offline() {
            super(null);
            this.headerResId = R.string.wayfinding_overview_edit_stop_offline_alert_title;
            this.bodyResId = R.string.wayfinding_overview_edit_stop_offline_alert_body;
        }

        @Override // com.amazon.rabbit.android.presentation.wayfinding.overview.EditStopDisabledDialogType
        public int getBodyResId() {
            return this.bodyResId;
        }

        @Override // com.amazon.rabbit.android.presentation.wayfinding.overview.EditStopDisabledDialogType
        public int getHeaderResId() {
            return this.headerResId;
        }

        @Override // com.amazon.rabbit.android.presentation.wayfinding.overview.EditStopDisabledDialogType
        public void setHeaderResId(int i2) {
            this.headerResId = i2;
        }
    }

    private EditStopDisabledDialogType() {
    }

    public /* synthetic */ EditStopDisabledDialogType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract int getBodyResId();

    public abstract int getHeaderResId();

    public abstract void setHeaderResId(int i2);
}
