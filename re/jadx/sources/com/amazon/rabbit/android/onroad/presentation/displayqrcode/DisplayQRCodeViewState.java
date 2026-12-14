package com.amazon.rabbit.android.onroad.presentation.displayqrcode;

import a.D$$ExternalSyntheticOutline0;
import android.graphics.Bitmap;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.shared.resources.PluralsResourceProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayQRCodeInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeViewState;", "", "<init>", "()V", "resources", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeResources;", "getResources", "()Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeResources;", "Setup", "DisplayingQRCodes", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeViewState$DisplayingQRCodes;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeViewState$Setup;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DisplayQRCodeViewState {

    /* JADX INFO: compiled from: DisplayQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000e\u0010\u0012\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0013J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÀ\u0003¢\u0006\u0002\b\u0015J-\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeViewState$DisplayingQRCodes;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeViewState;", "resources", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeResources;", "pluralsProvider", "Lcom/amazon/rabbit/android/shared/resources/PluralsResourceProvider;", "bitmaps", "", "Landroid/graphics/Bitmap;", "<init>", "(Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeResources;Lcom/amazon/rabbit/android/shared/resources/PluralsResourceProvider;Ljava/util/List;)V", "getResources", "()Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeResources;", "getPluralsProvider$RabbitAndroidOnRoad_release", "()Lcom/amazon/rabbit/android/shared/resources/PluralsResourceProvider;", "getBitmaps$RabbitAndroidOnRoad_release", "()Ljava/util/List;", "component1", "component2", "component2$RabbitAndroidOnRoad_release", "component3", "component3$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayingQRCodes extends DisplayQRCodeViewState {
        private final List<Bitmap> bitmaps;
        private final PluralsResourceProvider pluralsProvider;
        private final DisplayQRCodeResources resources;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayingQRCodes(DisplayQRCodeResources resources, PluralsResourceProvider pluralsProvider, List<Bitmap> bitmaps) {
            super(null);
            Intrinsics.checkNotNullParameter(resources, "resources");
            Intrinsics.checkNotNullParameter(pluralsProvider, "pluralsProvider");
            Intrinsics.checkNotNullParameter(bitmaps, "bitmaps");
            this.resources = resources;
            this.pluralsProvider = pluralsProvider;
            this.bitmaps = bitmaps;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DisplayingQRCodes copy$default(DisplayingQRCodes displayingQRCodes, DisplayQRCodeResources displayQRCodeResources, PluralsResourceProvider pluralsResourceProvider, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                displayQRCodeResources = displayingQRCodes.resources;
            }
            if ((i2 & 2) != 0) {
                pluralsResourceProvider = displayingQRCodes.pluralsProvider;
            }
            if ((i2 & 4) != 0) {
                list = displayingQRCodes.bitmaps;
            }
            return displayingQRCodes.copy(displayQRCodeResources, pluralsResourceProvider, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DisplayQRCodeResources getResources() {
            return this.resources;
        }

        /* JADX INFO: renamed from: component2$RabbitAndroidOnRoad_release, reason: from getter */
        public final PluralsResourceProvider getPluralsProvider() {
            return this.pluralsProvider;
        }

        public final List<Bitmap> component3$RabbitAndroidOnRoad_release() {
            return this.bitmaps;
        }

        public final DisplayingQRCodes copy(DisplayQRCodeResources resources, PluralsResourceProvider pluralsProvider, List<Bitmap> bitmaps) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            Intrinsics.checkNotNullParameter(pluralsProvider, "pluralsProvider");
            Intrinsics.checkNotNullParameter(bitmaps, "bitmaps");
            return new DisplayingQRCodes(resources, pluralsProvider, bitmaps);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayingQRCodes)) {
                return false;
            }
            DisplayingQRCodes displayingQRCodes = (DisplayingQRCodes) other;
            return Intrinsics.areEqual(this.resources, displayingQRCodes.resources) && Intrinsics.areEqual(this.pluralsProvider, displayingQRCodes.pluralsProvider) && Intrinsics.areEqual(this.bitmaps, displayingQRCodes.bitmaps);
        }

        public final List<Bitmap> getBitmaps$RabbitAndroidOnRoad_release() {
            return this.bitmaps;
        }

        public final PluralsResourceProvider getPluralsProvider$RabbitAndroidOnRoad_release() {
            return this.pluralsProvider;
        }

        @Override // com.amazon.rabbit.android.onroad.presentation.displayqrcode.DisplayQRCodeViewState
        public DisplayQRCodeResources getResources() {
            return this.resources;
        }

        public int hashCode() {
            return this.bitmaps.hashCode() + ((this.pluralsProvider.hashCode() + (this.resources.hashCode() * 31)) * 31);
        }

        public String toString() {
            DisplayQRCodeResources displayQRCodeResources = this.resources;
            PluralsResourceProvider pluralsResourceProvider = this.pluralsProvider;
            List<Bitmap> list = this.bitmaps;
            StringBuilder sb = new StringBuilder("DisplayingQRCodes(resources=");
            sb.append(displayQRCodeResources);
            sb.append(", pluralsProvider=");
            sb.append(pluralsResourceProvider);
            sb.append(", bitmaps=");
            return D$$ExternalSyntheticOutline0.m(sb, list, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: DisplayQRCodeInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeViewState$Setup;", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeViewState;", "resources", "Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeResources;", "<init>", "(Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeResources;)V", "getResources", "()Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeResources;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends DisplayQRCodeViewState {
        private final DisplayQRCodeResources resources;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Setup(DisplayQRCodeResources resources) {
            super(null);
            Intrinsics.checkNotNullParameter(resources, "resources");
            this.resources = resources;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, DisplayQRCodeResources displayQRCodeResources, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                displayQRCodeResources = setup.resources;
            }
            return setup.copy(displayQRCodeResources);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DisplayQRCodeResources getResources() {
            return this.resources;
        }

        public final Setup copy(DisplayQRCodeResources resources) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            return new Setup(resources);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Setup) && Intrinsics.areEqual(this.resources, ((Setup) other).resources);
        }

        @Override // com.amazon.rabbit.android.onroad.presentation.displayqrcode.DisplayQRCodeViewState
        public DisplayQRCodeResources getResources() {
            return this.resources;
        }

        public int hashCode() {
            return this.resources.hashCode();
        }

        public String toString() {
            return "Setup(resources=" + this.resources + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private DisplayQRCodeViewState() {
    }

    public /* synthetic */ DisplayQRCodeViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract DisplayQRCodeResources getResources();
}
