package com.amazon.flex.scheduling.ui.refresh;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rds.loader.RDSFullScreenLoader;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RDSFullScreenLoaderRefreshWidget.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/ui/refresh/RDSFullScreenLoaderRefreshWidget;", "Lcom/amazon/flex/scheduling/ui/refresh/RefreshWidget;", "loader", "Lcom/amazon/rds/loader/RDSFullScreenLoader;", "<init>", "(Lcom/amazon/rds/loader/RDSFullScreenLoader;)V", "getLoader", "()Lcom/amazon/rds/loader/RDSFullScreenLoader;", "setRefreshState", "", "refreshState", "Lcom/amazon/flex/scheduling/ui/refresh/RefreshWidget$State;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RDSFullScreenLoaderRefreshWidget implements RefreshWidget {
    public static final int $stable = 8;
    private final RDSFullScreenLoader loader;

    /* JADX INFO: compiled from: RDSFullScreenLoaderRefreshWidget.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RefreshWidget.State.values().length];
            try {
                iArr[RefreshWidget.State.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RefreshWidget.State.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RefreshWidget.State.DISABLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RefreshWidget.State.REFRESHING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RDSFullScreenLoaderRefreshWidget(RDSFullScreenLoader loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        this.loader = loader;
        loader.setVisibility(8);
    }

    public final RDSFullScreenLoader getLoader() {
        return this.loader;
    }

    @Override // com.amazon.flex.scheduling.ui.refresh.RefreshWidget
    public /* bridge */ void setOnRefreshListener(Function0<Unit> function0) {
        super.setOnRefreshListener(function0);
    }

    @Override // com.amazon.flex.scheduling.ui.refresh.RefreshWidget
    public void setRefreshState(RefreshWidget.State refreshState) {
        int i2;
        Intrinsics.checkNotNullParameter(refreshState, "refreshState");
        RDSFullScreenLoader rDSFullScreenLoader = this.loader;
        int i3 = WhenMappings.$EnumSwitchMapping$0[refreshState.ordinal()];
        if (i3 == 1) {
            i2 = 0;
        } else {
            if (i3 != 2 && i3 != 3 && i3 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = 8;
        }
        rDSFullScreenLoader.setVisibility(i2);
    }
}
