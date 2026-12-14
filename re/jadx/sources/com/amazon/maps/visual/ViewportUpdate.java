package com.amazon.maps.visual;

import com.amazon.maps.visual.internal.IViewportUpdateDelegate;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewportUpdate.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/maps/visual/ViewportUpdate;", "", "update", "Lcom/amazon/maps/visual/internal/IViewportUpdateDelegate;", "<init>", "(Lcom/amazon/maps/visual/internal/IViewportUpdateDelegate;)V", "getUpdate", "()Lcom/amazon/maps/visual/internal/IViewportUpdateDelegate;", "id", "", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ViewportUpdate {
    private final String id;
    private final IViewportUpdateDelegate update;

    public ViewportUpdate(IViewportUpdateDelegate update) {
        Intrinsics.checkNotNullParameter(update, "update");
        this.update = update;
        this.id = update.getId();
    }

    public static /* synthetic */ ViewportUpdate copy$default(ViewportUpdate viewportUpdate, IViewportUpdateDelegate iViewportUpdateDelegate, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            iViewportUpdateDelegate = viewportUpdate.update;
        }
        return viewportUpdate.copy(iViewportUpdateDelegate);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IViewportUpdateDelegate getUpdate() {
        return this.update;
    }

    public final ViewportUpdate copy(IViewportUpdateDelegate update) {
        Intrinsics.checkNotNullParameter(update, "update");
        return new ViewportUpdate(update);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ViewportUpdate) && Intrinsics.areEqual(this.update, ((ViewportUpdate) other).update);
    }

    public final String getId() {
        return this.id;
    }

    public final IViewportUpdateDelegate getUpdate() {
        return this.update;
    }

    public int hashCode() {
        return this.update.hashCode();
    }

    public String toString() {
        return "ViewportUpdate(update=" + this.update + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
