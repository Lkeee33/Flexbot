package com.amazon.lastmile.mobile.weblab;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Weblab.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/lastmile/mobile/weblab/Weblab;", "", "weblab", "", "defaultTreatment", "Lcom/amazon/lastmile/mobile/weblab/Treatment;", "<init>", "(Ljava/lang/String;Lcom/amazon/lastmile/mobile/weblab/Treatment;)V", "getWeblab", "()Ljava/lang/String;", "getDefaultTreatment", "()Lcom/amazon/lastmile/mobile/weblab/Treatment;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Weblab {
    private final Treatment defaultTreatment;
    private final String weblab;

    public Weblab(String weblab, Treatment defaultTreatment) {
        Intrinsics.checkNotNullParameter(weblab, "weblab");
        Intrinsics.checkNotNullParameter(defaultTreatment, "defaultTreatment");
        this.weblab = weblab;
        this.defaultTreatment = defaultTreatment;
    }

    public static /* synthetic */ Weblab copy$default(Weblab weblab, String str, Treatment treatment, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = weblab.weblab;
        }
        if ((i2 & 2) != 0) {
            treatment = weblab.defaultTreatment;
        }
        return weblab.copy(str, treatment);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWeblab() {
        return this.weblab;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Treatment getDefaultTreatment() {
        return this.defaultTreatment;
    }

    public final Weblab copy(String weblab, Treatment defaultTreatment) {
        Intrinsics.checkNotNullParameter(weblab, "weblab");
        Intrinsics.checkNotNullParameter(defaultTreatment, "defaultTreatment");
        return new Weblab(weblab, defaultTreatment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Weblab)) {
            return false;
        }
        Weblab weblab = (Weblab) other;
        return Intrinsics.areEqual(this.weblab, weblab.weblab) && this.defaultTreatment == weblab.defaultTreatment;
    }

    public final Treatment getDefaultTreatment() {
        return this.defaultTreatment;
    }

    public final String getWeblab() {
        return this.weblab;
    }

    public int hashCode() {
        return this.defaultTreatment.hashCode() + (this.weblab.hashCode() * 31);
    }

    public String toString() {
        return "Weblab(weblab=" + this.weblab + ", defaultTreatment=" + this.defaultTreatment + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
