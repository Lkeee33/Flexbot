package com.amazon.rabbit.android.securedelivery.performproximitycheck;

import a.F$$ExternalSyntheticOutline0;
import android.graphics.Bitmap;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformProximityCheckInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckViewState;", "", "<init>", "()V", "Display", "Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckViewState$Display;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PerformProximityCheckViewState {

    /* JADX INFO: compiled from: PerformProximityCheckInteractor.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003JG\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0016¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckViewState$Display;", "Lcom/amazon/rabbit/android/securedelivery/performproximitycheck/PerformProximityCheckViewState;", "title", "", "customerImage", "Landroid/graphics/Bitmap;", "defaultImage", "", "operationTitle", "operationMessage", "isSuccess", "", "<init>", "(Ljava/lang/String;Landroid/graphics/Bitmap;IIIZ)V", "getTitle", "()Ljava/lang/String;", "getCustomerImage", "()Landroid/graphics/Bitmap;", "getDefaultImage", "()I", "getOperationTitle", "getOperationMessage", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Display extends PerformProximityCheckViewState {
        private final Bitmap customerImage;
        private final int defaultImage;
        private final boolean isSuccess;
        private final int operationMessage;
        private final int operationTitle;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Display(String title, Bitmap bitmap, @DrawableRes int i2, @StringRes int i3, @StringRes int i4, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
            this.customerImage = bitmap;
            this.defaultImage = i2;
            this.operationTitle = i3;
            this.operationMessage = i4;
            this.isSuccess = z2;
        }

        public static /* synthetic */ Display copy$default(Display display, String str, Bitmap bitmap, int i2, int i3, int i4, boolean z2, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                str = display.title;
            }
            if ((i5 & 2) != 0) {
                bitmap = display.customerImage;
            }
            if ((i5 & 4) != 0) {
                i2 = display.defaultImage;
            }
            if ((i5 & 8) != 0) {
                i3 = display.operationTitle;
            }
            if ((i5 & 16) != 0) {
                i4 = display.operationMessage;
            }
            if ((i5 & 32) != 0) {
                z2 = display.isSuccess;
            }
            int i6 = i4;
            boolean z3 = z2;
            return display.copy(str, bitmap, i2, i3, i6, z3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Bitmap getCustomerImage() {
            return this.customerImage;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getDefaultImage() {
            return this.defaultImage;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getOperationTitle() {
            return this.operationTitle;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getOperationMessage() {
            return this.operationMessage;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getIsSuccess() {
            return this.isSuccess;
        }

        public final Display copy(String title, Bitmap customerImage, @DrawableRes int defaultImage, @StringRes int operationTitle, @StringRes int operationMessage, boolean isSuccess) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new Display(title, customerImage, defaultImage, operationTitle, operationMessage, isSuccess);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Display)) {
                return false;
            }
            Display display = (Display) other;
            return Intrinsics.areEqual(this.title, display.title) && Intrinsics.areEqual(this.customerImage, display.customerImage) && this.defaultImage == display.defaultImage && this.operationTitle == display.operationTitle && this.operationMessage == display.operationMessage && this.isSuccess == display.isSuccess;
        }

        public final Bitmap getCustomerImage() {
            return this.customerImage;
        }

        public final int getDefaultImage() {
            return this.defaultImage;
        }

        public final int getOperationMessage() {
            return this.operationMessage;
        }

        public final int getOperationTitle() {
            return this.operationTitle;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            Bitmap bitmap = this.customerImage;
            return Boolean.hashCode(this.isSuccess) + F$$ExternalSyntheticOutline0.m(this.operationMessage, F$$ExternalSyntheticOutline0.m(this.operationTitle, F$$ExternalSyntheticOutline0.m(this.defaultImage, (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31, 31), 31), 31);
        }

        public final boolean isSuccess() {
            return this.isSuccess;
        }

        public String toString() {
            String str = this.title;
            Bitmap bitmap = this.customerImage;
            int i2 = this.defaultImage;
            int i3 = this.operationTitle;
            int i4 = this.operationMessage;
            boolean z2 = this.isSuccess;
            StringBuilder sb = new StringBuilder("Display(title=");
            sb.append(str);
            sb.append(", customerImage=");
            sb.append(bitmap);
            sb.append(", defaultImage=");
            MetricSchema$$ExternalSyntheticOutline1.m(i2, i3, ", operationTitle=", ", operationMessage=", sb);
            sb.append(i4);
            sb.append(", isSuccess=");
            sb.append(z2);
            sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sb.toString();
        }
    }

    private PerformProximityCheckViewState() {
    }

    public /* synthetic */ PerformProximityCheckViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
