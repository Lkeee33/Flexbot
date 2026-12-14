package com.amazon.rabbit.android.presentation.displaylocalimage;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.uimanager.ViewProps;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayLocalImageViewState.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/presentation/displaylocalimage/DisplayLocalImageViewState;", "", "<init>", "()V", "SetImage", "Lcom/amazon/rabbit/android/presentation/displaylocalimage/DisplayLocalImageViewState$SetImage;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DisplayLocalImageViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: DisplayLocalImageViewState.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0011\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0012J\u000e\u0010\u0013\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0014J\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÀ\u0003¢\u0006\u0002\b\u0016J-\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/displaylocalimage/DisplayLocalImageViewState$SetImage;", "Lcom/amazon/rabbit/android/presentation/displaylocalimage/DisplayLocalImageViewState;", "resourceIdentifier", "", MetricsConfigurationConstants.SIZE_KEY, "Lcom/amazon/rabbit/android/presentation/displaylocalimage/DisplayLocalImageSize;", ViewProps.PADDING, "", "Lcom/amazon/rabbit/android/presentation/displaylocalimage/DisplayLocalImagePadding;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/presentation/displaylocalimage/DisplayLocalImageSize;Ljava/util/Set;)V", "getResourceIdentifier$RabbitAndroidCommon_release", "()Ljava/lang/String;", "getSize$RabbitAndroidCommon_release", "()Lcom/amazon/rabbit/android/presentation/displaylocalimage/DisplayLocalImageSize;", "getPadding$RabbitAndroidCommon_release", "()Ljava/util/Set;", "component1", "component1$RabbitAndroidCommon_release", "component2", "component2$RabbitAndroidCommon_release", "component3", "component3$RabbitAndroidCommon_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SetImage extends DisplayLocalImageViewState {
        public static final int $stable = 8;
        private final Set<DisplayLocalImagePadding> padding;
        private final String resourceIdentifier;
        private final DisplayLocalImageSize size;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SetImage(String resourceIdentifier, DisplayLocalImageSize size, Set<? extends DisplayLocalImagePadding> padding) {
            super(null);
            Intrinsics.checkNotNullParameter(resourceIdentifier, "resourceIdentifier");
            Intrinsics.checkNotNullParameter(size, "size");
            Intrinsics.checkNotNullParameter(padding, "padding");
            this.resourceIdentifier = resourceIdentifier;
            this.size = size;
            this.padding = padding;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SetImage copy$default(SetImage setImage, String str, DisplayLocalImageSize displayLocalImageSize, Set set, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = setImage.resourceIdentifier;
            }
            if ((i2 & 2) != 0) {
                displayLocalImageSize = setImage.size;
            }
            if ((i2 & 4) != 0) {
                set = setImage.padding;
            }
            return setImage.copy(str, displayLocalImageSize, set);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidCommon_release, reason: from getter */
        public final String getResourceIdentifier() {
            return this.resourceIdentifier;
        }

        /* JADX INFO: renamed from: component2$RabbitAndroidCommon_release, reason: from getter */
        public final DisplayLocalImageSize getSize() {
            return this.size;
        }

        public final Set<DisplayLocalImagePadding> component3$RabbitAndroidCommon_release() {
            return this.padding;
        }

        public final SetImage copy(String resourceIdentifier, DisplayLocalImageSize size, Set<? extends DisplayLocalImagePadding> padding) {
            Intrinsics.checkNotNullParameter(resourceIdentifier, "resourceIdentifier");
            Intrinsics.checkNotNullParameter(size, "size");
            Intrinsics.checkNotNullParameter(padding, "padding");
            return new SetImage(resourceIdentifier, size, padding);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetImage)) {
                return false;
            }
            SetImage setImage = (SetImage) other;
            return Intrinsics.areEqual(this.resourceIdentifier, setImage.resourceIdentifier) && this.size == setImage.size && Intrinsics.areEqual(this.padding, setImage.padding);
        }

        public final Set<DisplayLocalImagePadding> getPadding$RabbitAndroidCommon_release() {
            return this.padding;
        }

        public final String getResourceIdentifier$RabbitAndroidCommon_release() {
            return this.resourceIdentifier;
        }

        public final DisplayLocalImageSize getSize$RabbitAndroidCommon_release() {
            return this.size;
        }

        public int hashCode() {
            return this.padding.hashCode() + ((this.size.hashCode() + (this.resourceIdentifier.hashCode() * 31)) * 31);
        }

        public String toString() {
            String str = this.resourceIdentifier;
            DisplayLocalImageSize displayLocalImageSize = this.size;
            Set<DisplayLocalImagePadding> set = this.padding;
            StringBuilder sb = new StringBuilder("SetImage(resourceIdentifier=");
            sb.append(str);
            sb.append(", size=");
            sb.append(displayLocalImageSize);
            sb.append(", padding=");
            return FtsTableInfo$$ExternalSyntheticOutline1.m(sb, set, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private DisplayLocalImageViewState() {
    }

    public /* synthetic */ DisplayLocalImageViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
