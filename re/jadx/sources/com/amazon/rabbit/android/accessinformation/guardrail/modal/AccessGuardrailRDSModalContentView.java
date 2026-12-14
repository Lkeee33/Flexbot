package com.amazon.rabbit.android.accessinformation.guardrail.modal;

import android.content.Context;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.accessinformation.R;
import com.amazon.rabbit.android.accessinformation.api.guardrail.modal.data.AccessGuardrailRDSModalType;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rds.modal.RDSContentAlignmentType;
import com.amazon.rds.modal.RDSModalContentView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessGuardrailRDSModalContentView.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000 \u00142\u00020\u0001:\u0003\u0014\u0015\u0016B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007R\u0014\u0010\b\u001a\u00020\t8%X¤\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8%X¤\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8%X¤\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0082\u0001\u0002\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/guardrail/modal/AccessGuardrailRDSModalContentView;", "", "<init>", "()V", "getContentView", "Lcom/amazon/rds/modal/RDSModalContentView;", "context", "Landroid/content/Context;", "image", "", "getImage", "()I", "header", "getHeader", ExtendedNewsfeedRow.BODY, "getBody", "showSecondaryButton", "", "getShowSecondaryButton", "()Z", "Companion", "OneClickAccess", "Codes", "Lcom/amazon/rabbit/android/accessinformation/guardrail/modal/AccessGuardrailRDSModalContentView$Codes;", "Lcom/amazon/rabbit/android/accessinformation/guardrail/modal/AccessGuardrailRDSModalContentView$OneClickAccess;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AccessGuardrailRDSModalContentView {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: AccessGuardrailRDSModalContentView.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/guardrail/modal/AccessGuardrailRDSModalContentView$Codes;", "Lcom/amazon/rabbit/android/accessinformation/guardrail/modal/AccessGuardrailRDSModalContentView;", "<init>", "()V", "image", "", "getImage", "()I", "header", "getHeader", ExtendedNewsfeedRow.BODY, "getBody", "showSecondaryButton", "", "getShowSecondaryButton", "()Z", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Codes extends AccessGuardrailRDSModalContentView {
        public static final int $stable = 0;
        public static final Codes INSTANCE = new Codes();
        private static final int image = R.drawable.rds_alert_warning_large;
        private static final int header = R.string.access_information_guardrail_access_code_title;
        private static final int body = R.string.access_information_guardrail_access_code_body;
        private static final boolean showSecondaryButton = true;

        private Codes() {
            super(null);
        }

        @Override // com.amazon.rabbit.android.accessinformation.guardrail.modal.AccessGuardrailRDSModalContentView
        public int getBody() {
            return body;
        }

        @Override // com.amazon.rabbit.android.accessinformation.guardrail.modal.AccessGuardrailRDSModalContentView
        public int getHeader() {
            return header;
        }

        @Override // com.amazon.rabbit.android.accessinformation.guardrail.modal.AccessGuardrailRDSModalContentView
        public int getImage() {
            return image;
        }

        @Override // com.amazon.rabbit.android.accessinformation.guardrail.modal.AccessGuardrailRDSModalContentView
        public boolean getShowSecondaryButton() {
            return showSecondaryButton;
        }
    }

    /* JADX INFO: compiled from: AccessGuardrailRDSModalContentView.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/guardrail/modal/AccessGuardrailRDSModalContentView$Companion;", "", "<init>", "()V", "fromModalType", "Lcom/amazon/rabbit/android/accessinformation/guardrail/modal/AccessGuardrailRDSModalContentView;", "modalType", "Lcom/amazon/rabbit/android/accessinformation/api/guardrail/modal/data/AccessGuardrailRDSModalType;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: AccessGuardrailRDSModalContentView.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AccessGuardrailRDSModalType.values().length];
                try {
                    iArr[AccessGuardrailRDSModalType.CODES.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AccessGuardrailRDSModalType.AMAZON_ACCESS_WITH_IVE_ALREADY_TRIED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AccessGuardrailRDSModalType.AMAZON_ACCESS_WITHOUT_IVE_ALREADY_TRIED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AccessGuardrailRDSModalContentView fromModalType(AccessGuardrailRDSModalType modalType) {
            Intrinsics.checkNotNullParameter(modalType, "modalType");
            int i2 = WhenMappings.$EnumSwitchMapping$0[modalType.ordinal()];
            if (i2 == 1) {
                return Codes.INSTANCE;
            }
            if (i2 == 2) {
                return OneClickAccess.Tried.INSTANCE;
            }
            if (i2 == 3) {
                return OneClickAccess.NotTried.INSTANCE;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: compiled from: AccessGuardrailRDSModalContentView.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/guardrail/modal/AccessGuardrailRDSModalContentView$OneClickAccess;", "Lcom/amazon/rabbit/android/accessinformation/guardrail/modal/AccessGuardrailRDSModalContentView;", "<init>", "()V", "image", "", "getImage", "()I", "header", "getHeader", ExtendedNewsfeedRow.BODY, "getBody", "Tried", "NotTried", "Lcom/amazon/rabbit/android/accessinformation/guardrail/modal/AccessGuardrailRDSModalContentView$OneClickAccess$NotTried;", "Lcom/amazon/rabbit/android/accessinformation/guardrail/modal/AccessGuardrailRDSModalContentView$OneClickAccess$Tried;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class OneClickAccess extends AccessGuardrailRDSModalContentView {
        public static final int $stable = 0;
        private final int body;
        private final int header;
        private final int image;

        /* JADX INFO: compiled from: AccessGuardrailRDSModalContentView.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/guardrail/modal/AccessGuardrailRDSModalContentView$OneClickAccess$NotTried;", "Lcom/amazon/rabbit/android/accessinformation/guardrail/modal/AccessGuardrailRDSModalContentView$OneClickAccess;", "<init>", "()V", "showSecondaryButton", "", "getShowSecondaryButton", "()Z", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class NotTried extends OneClickAccess {
            public static final int $stable = 0;
            public static final NotTried INSTANCE = new NotTried();
            private static final boolean showSecondaryButton = false;

            private NotTried() {
                super(null);
            }

            @Override // com.amazon.rabbit.android.accessinformation.guardrail.modal.AccessGuardrailRDSModalContentView
            public boolean getShowSecondaryButton() {
                return showSecondaryButton;
            }
        }

        /* JADX INFO: compiled from: AccessGuardrailRDSModalContentView.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/guardrail/modal/AccessGuardrailRDSModalContentView$OneClickAccess$Tried;", "Lcom/amazon/rabbit/android/accessinformation/guardrail/modal/AccessGuardrailRDSModalContentView$OneClickAccess;", "<init>", "()V", "showSecondaryButton", "", "getShowSecondaryButton", "()Z", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Tried extends OneClickAccess {
            public static final int $stable = 0;
            public static final Tried INSTANCE = new Tried();
            private static final boolean showSecondaryButton = true;

            private Tried() {
                super(null);
            }

            @Override // com.amazon.rabbit.android.accessinformation.guardrail.modal.AccessGuardrailRDSModalContentView
            public boolean getShowSecondaryButton() {
                return showSecondaryButton;
            }
        }

        private OneClickAccess() {
            super(null);
            this.image = R.drawable.ic_one_click_icon;
            this.header = R.string.access_information_guardrail_1_click_title;
            this.body = R.string.access_information_guardrail_1_click_body;
        }

        public /* synthetic */ OneClickAccess(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // com.amazon.rabbit.android.accessinformation.guardrail.modal.AccessGuardrailRDSModalContentView
        public int getBody() {
            return this.body;
        }

        @Override // com.amazon.rabbit.android.accessinformation.guardrail.modal.AccessGuardrailRDSModalContentView
        public int getHeader() {
            return this.header;
        }

        @Override // com.amazon.rabbit.android.accessinformation.guardrail.modal.AccessGuardrailRDSModalContentView
        public int getImage() {
            return this.image;
        }
    }

    private AccessGuardrailRDSModalContentView() {
    }

    public /* synthetic */ AccessGuardrailRDSModalContentView(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @StringRes
    public abstract int getBody();

    public final RDSModalContentView getContentView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RDSModalContentView rDSModalContentView = new RDSModalContentView(context);
        rDSModalContentView.setContentAlign(RDSContentAlignmentType.CENTER);
        rDSModalContentView.setImage(getImage());
        String string = context.getString(getHeader());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        rDSModalContentView.setHeader(string);
        String string2 = context.getString(getBody());
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        rDSModalContentView.setBody(string2);
        return rDSModalContentView;
    }

    @StringRes
    public abstract int getHeader();

    @DrawableRes
    public abstract int getImage();

    public abstract boolean getShowSecondaryButton();
}
