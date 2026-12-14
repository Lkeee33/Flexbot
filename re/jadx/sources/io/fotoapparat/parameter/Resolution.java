package io.fotoapparat.parameter;

import androidx.annotation.IntRange;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: Resolution.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class Resolution implements Parameter {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Resolution.class), "area", "getArea()I")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Resolution.class), ViewProps.ASPECT_RATIO, "getAspectRatio()F"))};
    public final Lazy area$delegate = LazyKt.lazy(new Function0<Integer>() { // from class: io.fotoapparat.parameter.Resolution$area$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Resolution resolution = this.this$0;
            return Integer.valueOf(resolution.width * resolution.height);
        }
    });
    public final Lazy aspectRatio$delegate = LazyKt.lazy(new Function0<Float>() { // from class: io.fotoapparat.parameter.Resolution$aspectRatio$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            int i2;
            Resolution resolution = this.this$0;
            int i3 = resolution.width;
            float f2 = Float.NaN;
            if (i3 == 0 || (i2 = resolution.height) == 0) {
                FloatCompanionObject.INSTANCE.getClass();
            } else {
                f2 = i3 / i2;
            }
            return Float.valueOf(f2);
        }
    });
    public final int height;
    public final int width;

    public Resolution(@IntRange(from = 0) int i2, @IntRange(from = 0) int i3) {
        this.width = i2;
        this.height = i3;
    }

    public static Resolution copy$default(Resolution resolution, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = resolution.width;
        }
        if ((i4 & 2) != 0) {
            i3 = resolution.height;
        }
        resolution.getClass();
        return new Resolution(i2, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Resolution)) {
            return false;
        }
        Resolution resolution = (Resolution) obj;
        return this.width == resolution.width && this.height == resolution.height;
    }

    public final int getArea() {
        KProperty kProperty = $$delegatedProperties[0];
        return ((Number) this.area$delegate.getValue()).intValue();
    }

    public final float getAspectRatio() {
        KProperty kProperty = $$delegatedProperties[1];
        return ((Number) this.aspectRatio$delegate.getValue()).floatValue();
    }

    public final int hashCode() {
        return (this.width * 31) + this.height;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Resolution(width=");
        sb.append(this.width);
        sb.append(", height=");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.height, sb);
    }
}
