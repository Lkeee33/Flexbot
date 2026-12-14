package com.amazon.rabbit.android.payments.sdk.util;

import android.app.Activity;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MposPaymentRequest.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u001cB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/util/MposPaymentRequest;", "", "builder", "Lcom/amazon/rabbit/android/payments/sdk/util/MposPaymentRequest$Builder;", "<init>", "(Lcom/amazon/rabbit/android/payments/sdk/util/MposPaymentRequest$Builder;)V", "requestCode", "", "getRequestCode", "()I", "activity", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "balanceDue", "Ljava/math/BigDecimal;", "getBalanceDue", "()Ljava/math/BigDecimal;", "trackingId", "", "getTrackingId", "()Ljava/lang/String;", "additionalTrackingIds", "", "getAdditionalTrackingIds", "()Ljava/util/List;", "customerMobileNumber", "getCustomerMobileNumber", "Builder", "RabbitAndroidPayments-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MposPaymentRequest {
    private final Activity activity;
    private final List<String> additionalTrackingIds;
    private final BigDecimal balanceDue;
    private final String customerMobileNumber;
    private final int requestCode;
    private final String trackingId;

    /* JADX INFO: compiled from: MposPaymentRequest.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010%\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010&\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010'\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010(\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0017J\u0014\u0010)\u001a\u00020\u00002\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00170\u001dJ\u000e\u0010+\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u0017J\u0006\u0010,\u001a\u00020-R\u001a\u0010\u0004\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u001dX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0019\"\u0004\b$\u0010\u001b¨\u0006."}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/util/MposPaymentRequest$Builder;", "", "<init>", "()V", "requestCode", "", "getRequestCode$RabbitAndroidPayments_Public_release", "()I", "setRequestCode$RabbitAndroidPayments_Public_release", "(I)V", "activity", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "setActivity", "(Landroid/app/Activity;)V", "balanceDue", "Ljava/math/BigDecimal;", "getBalanceDue", "()Ljava/math/BigDecimal;", "setBalanceDue", "(Ljava/math/BigDecimal;)V", "trackingId", "", "getTrackingId", "()Ljava/lang/String;", "setTrackingId", "(Ljava/lang/String;)V", "additionalTrackingIds", "", "getAdditionalTrackingIds", "()Ljava/util/List;", "setAdditionalTrackingIds", "(Ljava/util/List;)V", "customerMobileNumber", "getCustomerMobileNumber", "setCustomerMobileNumber", "withActivity", "withRequestCode", "withBalanceDue", "withTrackingId", "withAdditionalTrackingIds", "trackingIds", "withCustomerMobileNumber", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/android/payments/sdk/util/MposPaymentRequest;", "RabbitAndroidPayments-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        public Activity activity;
        public List<String> additionalTrackingIds;
        public BigDecimal balanceDue;
        public String customerMobileNumber;
        private int requestCode;
        public String trackingId;

        public final MposPaymentRequest build() {
            return new MposPaymentRequest(this, null);
        }

        public final Activity getActivity() {
            Activity activity = this.activity;
            if (activity != null) {
                return activity;
            }
            Intrinsics.throwUninitializedPropertyAccessException("activity");
            return null;
        }

        public final List<String> getAdditionalTrackingIds() {
            List<String> list = this.additionalTrackingIds;
            if (list != null) {
                return list;
            }
            Intrinsics.throwUninitializedPropertyAccessException("additionalTrackingIds");
            return null;
        }

        public final BigDecimal getBalanceDue() {
            BigDecimal bigDecimal = this.balanceDue;
            if (bigDecimal != null) {
                return bigDecimal;
            }
            Intrinsics.throwUninitializedPropertyAccessException("balanceDue");
            return null;
        }

        public final String getCustomerMobileNumber() {
            String str = this.customerMobileNumber;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("customerMobileNumber");
            return null;
        }

        /* JADX INFO: renamed from: getRequestCode$RabbitAndroidPayments_Public_release, reason: from getter */
        public final int getRequestCode() {
            return this.requestCode;
        }

        public final String getTrackingId() {
            String str = this.trackingId;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("trackingId");
            return null;
        }

        public final void setActivity(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "<set-?>");
            this.activity = activity;
        }

        public final void setAdditionalTrackingIds(List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.additionalTrackingIds = list;
        }

        public final void setBalanceDue(BigDecimal bigDecimal) {
            Intrinsics.checkNotNullParameter(bigDecimal, "<set-?>");
            this.balanceDue = bigDecimal;
        }

        public final void setCustomerMobileNumber(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.customerMobileNumber = str;
        }

        public final void setRequestCode$RabbitAndroidPayments_Public_release(int i2) {
            this.requestCode = i2;
        }

        public final void setTrackingId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.trackingId = str;
        }

        public final Builder withActivity(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            setActivity(activity);
            return this;
        }

        public final Builder withAdditionalTrackingIds(List<String> trackingIds) {
            Intrinsics.checkNotNullParameter(trackingIds, "trackingIds");
            setAdditionalTrackingIds(trackingIds);
            return this;
        }

        public final Builder withBalanceDue(BigDecimal balanceDue) {
            Intrinsics.checkNotNullParameter(balanceDue, "balanceDue");
            setBalanceDue(balanceDue);
            return this;
        }

        public final Builder withCustomerMobileNumber(String customerMobileNumber) {
            Intrinsics.checkNotNullParameter(customerMobileNumber, "customerMobileNumber");
            setCustomerMobileNumber(customerMobileNumber);
            return this;
        }

        public final Builder withRequestCode(int requestCode) {
            this.requestCode = requestCode;
            return this;
        }

        public final Builder withTrackingId(String trackingId) {
            Intrinsics.checkNotNullParameter(trackingId, "trackingId");
            setTrackingId(trackingId);
            return this;
        }
    }

    private MposPaymentRequest(Builder builder) {
        this.requestCode = builder.getRequestCode();
        this.activity = builder.getActivity();
        this.balanceDue = builder.getBalanceDue();
        this.trackingId = builder.getTrackingId();
        this.customerMobileNumber = builder.getCustomerMobileNumber();
        this.additionalTrackingIds = builder.getAdditionalTrackingIds();
    }

    public /* synthetic */ MposPaymentRequest(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final List<String> getAdditionalTrackingIds() {
        return this.additionalTrackingIds;
    }

    public final BigDecimal getBalanceDue() {
        return this.balanceDue;
    }

    public final String getCustomerMobileNumber() {
        return this.customerMobileNumber;
    }

    public final int getRequestCode() {
        return this.requestCode;
    }

    public final String getTrackingId() {
        return this.trackingId;
    }
}
