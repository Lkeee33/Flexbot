package com.scandit.datacapture.core.area;

import com.scandit.datacapture.core.common.geometry.FloatWithUnit;
import com.scandit.datacapture.core.common.geometry.SizeWithUnit;
import com.scandit.datacapture.core.internal.sdk.area.NativeLocationSelection;
import com.scandit.datacapture.core.internal.sdk.area.NativeRectangularLocationSelection;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class RectangularLocationSelection implements LocationSelection {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RectangularLocationSelectionProxyAdapter f5808a;

    public static final class Companion {
    }

    public RectangularLocationSelection(NativeRectangularLocationSelection impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.f5808a = new RectangularLocationSelectionProxyAdapter(impl);
    }

    @JvmStatic
    public static final RectangularLocationSelection withHeightAndAspectRatio(FloatWithUnit height, float f2) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(height, "height");
        NativeRectangularLocationSelection nativeRectangularLocationSelectionCreate = NativeRectangularLocationSelection.create();
        nativeRectangularLocationSelectionCreate.setHeightAndAspectRatio(height, f2);
        Intrinsics.checkNotNull(nativeRectangularLocationSelectionCreate);
        return new RectangularLocationSelection(nativeRectangularLocationSelectionCreate);
    }

    @JvmStatic
    public static final RectangularLocationSelection withSize(SizeWithUnit size) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(size, "size");
        NativeRectangularLocationSelection nativeRectangularLocationSelectionCreate = NativeRectangularLocationSelection.create();
        nativeRectangularLocationSelectionCreate.setWidthAndHeight(size.getWidth(), size.getHeight());
        Intrinsics.checkNotNull(nativeRectangularLocationSelectionCreate);
        return new RectangularLocationSelection(nativeRectangularLocationSelectionCreate);
    }

    @JvmStatic
    public static final RectangularLocationSelection withWidthAndAspectRatio(FloatWithUnit width, float f2) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(width, "width");
        NativeRectangularLocationSelection nativeRectangularLocationSelectionCreate = NativeRectangularLocationSelection.create();
        nativeRectangularLocationSelectionCreate.setWidthAndAspectRatio(width, f2);
        Intrinsics.checkNotNull(nativeRectangularLocationSelectionCreate);
        return new RectangularLocationSelection(nativeRectangularLocationSelectionCreate);
    }

    @Override // com.scandit.datacapture.core.area.LocationSelection
    public final NativeLocationSelection _locationSelectionImpl() {
        return this.f5808a.f5810c;
    }
}
