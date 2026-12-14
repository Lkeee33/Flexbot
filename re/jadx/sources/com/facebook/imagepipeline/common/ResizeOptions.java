package com.facebook.imagepipeline.common;

import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.facebook.common.util.HashCodeUtil;
import kotlin.Metadata;
import kotlin.collections.unsigned.UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline2;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: ResizeOptions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B-\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u0003H\u0016J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/facebook/imagepipeline/common/ResizeOptions;", "", "width", "", "height", "maxBitmapDimension", "", "roundUpFraction", "<init>", "(IIFF)V", "hashCode", "equals", "", "other", "toString", "", "Companion", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ResizeOptions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final float DEFAULT_ROUNDUP_FRACTION = 0.6666667f;
    public final int height;
    public final float maxBitmapDimension;
    public final float roundUpFraction;
    public final int width;

    /* JADX INFO: compiled from: ResizeOptions.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0007J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/facebook/imagepipeline/common/ResizeOptions$Companion;", "", "<init>", "()V", "DEFAULT_ROUNDUP_FRACTION", "", "forDimensions", "Lcom/facebook/imagepipeline/common/ResizeOptions;", "width", "", "height", "forSquareSize", MetricsConfigurationConstants.SIZE_KEY, "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final ResizeOptions forDimensions(int width, int height) {
            if (width <= 0 || height <= 0) {
                return null;
            }
            return new ResizeOptions(width, height, 0.0f, 0.0f, 12, null);
        }

        @JvmStatic
        public final ResizeOptions forSquareSize(int size) {
            if (size <= 0) {
                return null;
            }
            return new ResizeOptions(size, size, 0.0f, 0.0f, 12, null);
        }
    }

    public ResizeOptions(int i2, int i3) {
        this(i2, i3, 0.0f, 0.0f, 12, null);
    }

    public ResizeOptions(int i2, int i3, float f2) {
        this(i2, i3, f2, 0.0f, 8, null);
    }

    public ResizeOptions(int i2, int i3, float f2, float f3) {
        this.width = i2;
        this.height = i3;
        this.maxBitmapDimension = f2;
        this.roundUpFraction = f3;
        if (i2 <= 0) {
            throw new IllegalStateException("Check failed.");
        }
        if (i3 <= 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public /* synthetic */ ResizeOptions(int i2, int i3, float f2, float f3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, i3, (i4 & 4) != 0 ? 2048.0f : f2, (i4 & 8) != 0 ? 0.6666667f : f3);
    }

    @JvmStatic
    public static final ResizeOptions forDimensions(int i2, int i3) {
        return INSTANCE.forDimensions(i2, i3);
    }

    @JvmStatic
    public static final ResizeOptions forSquareSize(int i2) {
        return INSTANCE.forSquareSize(i2);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof ResizeOptions)) {
            return false;
        }
        ResizeOptions resizeOptions = (ResizeOptions) other;
        return this.width == resizeOptions.width && this.height == resizeOptions.height;
    }

    public int hashCode() {
        return HashCodeUtil.hashCode(this.width, this.height);
    }

    public String toString() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        return UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline2.m(new Object[]{Integer.valueOf(this.width), Integer.valueOf(this.height)}, 2, null, "%dx%d", "format(...)");
    }
}
