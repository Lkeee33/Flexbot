package com.amazon.flex.scheduling.offers.replacement.presentation;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentTransaction;
import com.amazon.eva.core.internal.config.ConfigurationConstants;
import com.amazon.rabbit.android.presentation.core.Extras;
import com.amazon.rabbit.brics.ImmersiveActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReplacementOfferActivity.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0011\u0018\u0000 \t2\u00020\u00012\u00020\u0002:\u0001\tB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0014¨\u0006\n"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/presentation/ReplacementOfferActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/amazon/rabbit/brics/ImmersiveActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ReplacementOfferActivity extends AppCompatActivity implements ImmersiveActivity {
    private static final String EXTRA_EXPIRY = "com.amazon.flex.scheduling.replacement.EXTRA_EXPIRY";
    private static final String EXTRA_MODE = "com.amazon.flex.scheduling.replacement.EXTRA_MODE";
    private static final String EXTRA_OFFER_ID = "com.amazon.flex.scheduling.replacement.EXTRA_OFFER_ID";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ReplacementOfferActivity.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u0012J\u000e\u0010\u0014\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0016\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/presentation/ReplacementOfferActivity$Companion;", "", "<init>", "()V", "EXTRA_MODE", "", "EXTRA_OFFER_ID", "EXTRA_EXPIRY", "intent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", ConfigurationConstants.AttrKeys.mode, "Lcom/amazon/flex/scheduling/offers/replacement/presentation/ReplacementPresentationMode;", Extras.INSTANT_OFFER_ID, "expiryTimeInSeconds", "", "activityClass", "Ljava/lang/Class;", "Lcom/amazon/flex/scheduling/offers/replacement/presentation/ReplacementOfferActivity;", "modeFrom", "offerIdFrom", "expiryFrom", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Intent intent$default(Companion companion, Context context, ReplacementPresentationMode replacementPresentationMode, String str, long j2, Class cls, int i2, Object obj) {
            if ((i2 & 16) != 0) {
                cls = ReplacementOfferActivity.class;
            }
            return companion.intent(context, replacementPresentationMode, str, j2, cls);
        }

        public final long expiryFrom(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            return intent.getLongExtra(ReplacementOfferActivity.EXTRA_EXPIRY, 0L);
        }

        public final Intent intent(Context context, ReplacementPresentationMode mode, String offerId, long expiryTimeInSeconds, Class<? extends ReplacementOfferActivity> activityClass) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(offerId, "offerId");
            Intrinsics.checkNotNullParameter(activityClass, "activityClass");
            Intent intentPutExtra = new Intent(context, activityClass).putExtra(ReplacementOfferActivity.EXTRA_MODE, mode.name()).putExtra(ReplacementOfferActivity.EXTRA_OFFER_ID, offerId).putExtra(ReplacementOfferActivity.EXTRA_EXPIRY, expiryTimeInSeconds);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return intentPutExtra;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0026  */
        /* JADX WARN: Code duplicated, block: B:12:0x0029 A[RETURN] */
        public final ReplacementPresentationMode modeFrom(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            for (ReplacementPresentationMode replacementPresentationMode : ReplacementPresentationMode.values()) {
                if (Intrinsics.areEqual(replacementPresentationMode.name(), intent.getStringExtra(ReplacementOfferActivity.EXTRA_MODE))) {
                    if (replacementPresentationMode == null) {
                        return ReplacementPresentationMode.FULL_SCREEN;
                    }
                    return replacementPresentationMode;
                }
            }
            replacementPresentationMode = null;
            if (replacementPresentationMode == null) {
                return ReplacementPresentationMode.FULL_SCREEN;
            }
            return replacementPresentationMode;
        }

        public final String offerIdFrom(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            String stringExtra = intent.getStringExtra(ReplacementOfferActivity.EXTRA_OFFER_ID);
            if (stringExtra != null) {
                return stringExtra;
            }
            throw new IllegalArgumentException("ReplacementOffer intent is missing com.amazon.flex.scheduling.replacement.EXTRA_OFFER_ID");
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        ReplacementOfferFragment.Companion companion = ReplacementOfferFragment.INSTANCE;
        Companion companion2 = INSTANCE;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        String strOfferIdFrom = companion2.offerIdFrom(intent);
        Intent intent2 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
        ReplacementPresentationMode replacementPresentationModeModeFrom = companion2.modeFrom(intent2);
        Intent intent3 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent3, "getIntent(...)");
        fragmentTransactionBeginTransaction.replace(R.id.content, companion.newInstance$FlexScheduling_Kotlin_release(strOfferIdFrom, replacementPresentationModeModeFrom, companion2.expiryFrom(intent3))).commit();
    }
}
