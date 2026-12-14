package com.amazon.rabbit.android.lasthundredyards.presentation.ageverification.avdagreement;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import androidx.window.core.Version$$ExternalSyntheticLambda0;
import com.amazon.eva.core.ConsumerImpl$$ExternalSyntheticLambda1;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.meridian.checkbox.MeridianCheckbox;
import com.amazon.meridian.text.MeridianText;
import com.amazon.meridian.textarea.MeridianTextArea$$ExternalSyntheticLambda5;
import com.amazon.rabbit.android.lasthundredyards.R;
import com.amazon.rabbit.android.lasthundredyards.business.avd.AvdHelper;
import com.amazon.rabbit.android.presentation.view.ViewExtensionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.LocalDate;

/* JADX INFO: compiled from: AvdAgreementDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B1\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u001e\u001a\u00020\u001fH\u0014J%\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010\u001c\u001a\u00020\u001dH\u0000¢\u0006\u0002\b%J\f\u0010&\u001a\u00020'*\u00020\u0005H\u0003J\f\u0010(\u001a\u00020'*\u00020\u0005H\u0003J\u0013\u0010)\u001a\u0004\u0018\u00010'*\u00020\u0005H\u0003¢\u0006\u0002\u0010*R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u0019\u0010\u001aR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/presentation/ageverification/avdagreement/AvdAgreementDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "agreementType", "Lcom/amazon/rabbit/android/lasthundredyards/business/avd/AvdHelper$AgreementType;", "shouldCheckRecipientIntoxicated", "", "isChallenge25PlusEnabled", "isBladedProductNoteEnabled", "<init>", "(Landroid/content/Context;Lcom/amazon/rabbit/android/lasthundredyards/business/avd/AvdHelper$AgreementType;ZZZ)V", "continueButton", "Lcom/amazon/meridian/button/MeridianButton;", "getContinueButton", "()Lcom/amazon/meridian/button/MeridianButton;", "continueButton$delegate", "Lkotlin/Lazy;", "minAgeText", "Landroid/widget/TextView;", "getMinAgeText", "()Landroid/widget/TextView;", "minAgeText$delegate", "avdCheckbox", "Lcom/amazon/meridian/checkbox/MeridianCheckbox;", "getAvdCheckbox", "()Lcom/amazon/meridian/checkbox/MeridianCheckbox;", "avdCheckbox$delegate", "checkChangeListener", "Lcom/amazon/meridian/checkbox/MeridianCheckbox$OnCheckedChangeListener;", "onStart", "", "bind", "contract", "Lcom/amazon/rabbit/android/lasthundredyards/presentation/ageverification/avdagreement/AvdAgreementContract;", "continueListener", "Landroid/view/View$OnClickListener;", "bind$LastHundredYardsAndroid_release", "termsLayout", "", "minimumAgeConditionString", "bornBeforeConditionString", "(Lcom/amazon/rabbit/android/lasthundredyards/business/avd/AvdHelper$AgreementType;)Ljava/lang/Integer;", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AvdAgreementDialog extends Dialog {
    private final AvdHelper.AgreementType agreementType;

    /* JADX INFO: renamed from: avdCheckbox$delegate, reason: from kotlin metadata */
    private final Lazy avdCheckbox;
    private MeridianCheckbox.OnCheckedChangeListener checkChangeListener;

    /* JADX INFO: renamed from: continueButton$delegate, reason: from kotlin metadata */
    private final Lazy continueButton;
    private final boolean isBladedProductNoteEnabled;
    private final boolean isChallenge25PlusEnabled;

    /* JADX INFO: renamed from: minAgeText$delegate, reason: from kotlin metadata */
    private final Lazy minAgeText;
    private final boolean shouldCheckRecipientIntoxicated;

    /* JADX INFO: compiled from: AvdAgreementDialog.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AvdHelper.AgreementType.values().length];
            try {
                iArr[AvdHelper.AgreementType.CHECK_ID_NA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AvdHelper.AgreementType.CHECK_ID_EU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AvdHelper.AgreementType.CHALLENGE_25.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvdAgreementDialog(Context context, AvdHelper.AgreementType agreementType, boolean z2, boolean z3, boolean z4) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(agreementType, "agreementType");
        this.agreementType = agreementType;
        this.shouldCheckRecipientIntoxicated = z2;
        this.isChallenge25PlusEnabled = z3;
        this.isBladedProductNoteEnabled = z4;
        this.continueButton = LazyKt.lazy(new Version$$ExternalSyntheticLambda0(this, 10));
        this.minAgeText = LazyKt.lazy(new MeridianTextArea$$ExternalSyntheticLambda5(this, 5));
        this.avdCheckbox = LazyKt.lazy(new ConsumerImpl$$ExternalSyntheticLambda1(this, 3));
        setContentView(R.layout.dialog_verify_age_agreement);
        getAvdCheckbox().setOnCheckedChangeListener(new MeridianCheckbox.OnCheckedChangeListener() { // from class: com.amazon.rabbit.android.lasthundredyards.presentation.ageverification.avdagreement.AvdAgreementDialog.1
            @Override // com.amazon.meridian.checkbox.MeridianCheckbox.OnCheckedChangeListener
            public void onCheckedChanged(MeridianCheckbox view, boolean isChecked) {
                Intrinsics.checkNotNullParameter(view, "view");
                AvdAgreementDialog.this.getContinueButton().setEnabled(isChecked);
                MeridianCheckbox.OnCheckedChangeListener onCheckedChangeListener = AvdAgreementDialog.this.checkChangeListener;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(view, isChecked);
                }
            }
        });
        MeridianText meridianText = (MeridianText) getAvdCheckbox().findViewById(R.id.meridian_check_box_text);
        if (meridianText != null) {
            meridianText.setTextColor(ContextCompat.getColor(context, R.color.white));
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.avd_conditions);
        if (frameLayout != null) {
            ViewExtensionsKt.inflate(frameLayout, termsLayout(agreementType), true);
        }
        if (z2 && agreementType == AvdHelper.AgreementType.CHALLENGE_25) {
            ((TextView) findViewById(R.id.avd_agreement_recipient_intoxicated)).setVisibility(0);
        }
        if (agreementType == AvdHelper.AgreementType.CHALLENGE_25 && z3) {
            ((TextView) findViewById(R.id.avd_agreement_verify_recipient_birth_year)).setVisibility(0);
            ((TextView) findViewById(R.id.avd_agreement_verify_id_under_25)).setText(R.string.avd_agreement_verify_age_is_or_appears_under_25);
            ((TextView) findViewById(R.id.avd_agreement_verify_same_address)).setVisibility(0);
            if (z4) {
                ((TextView) findViewById(R.id.avd_agreement_bladed_product)).setVisibility(0);
            }
            MeridianText meridianText2 = (MeridianText) getAvdCheckbox().findViewById(R.id.meridian_check_box_text);
            if (meridianText2 != null) {
                meridianText2.setText(R.string.avd_agreement_acknowledgement);
            }
        }
        getContinueButton().setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianCheckbox avdCheckbox_delegate$lambda$0(AvdAgreementDialog avdAgreementDialog) {
        return (MeridianCheckbox) avdAgreementDialog.findViewById(R.id.avd_agreement_checkbox);
    }

    @StringRes
    private final Integer bornBeforeConditionString(AvdHelper.AgreementType agreementType) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[agreementType.ordinal()];
        if (i2 == 1) {
            return null;
        }
        if (i2 != 2 && i2 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return Integer.valueOf(R.string.avd_agreement_verify_age_born_before);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeridianButton continueButton_delegate$lambda$0(AvdAgreementDialog avdAgreementDialog) {
        return (MeridianButton) avdAgreementDialog.findViewById(R.id.avd_agreement_continue);
    }

    private final MeridianCheckbox getAvdCheckbox() {
        Object value = this.avdCheckbox.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (MeridianCheckbox) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MeridianButton getContinueButton() {
        Object value = this.continueButton.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (MeridianButton) value;
    }

    private final TextView getMinAgeText() {
        Object value = this.minAgeText.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView minAgeText_delegate$lambda$0(AvdAgreementDialog avdAgreementDialog) {
        return (TextView) avdAgreementDialog.findViewById(R.id.avd_agreement_min_age_text);
    }

    @StringRes
    private final int minimumAgeConditionString(AvdHelper.AgreementType agreementType) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[agreementType.ordinal()];
        if (i2 == 1) {
            return R.string.avd_agreement_verify_id_and_age;
        }
        if (i2 != 2 && i2 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return R.string.avd_agreement_verify_age;
    }

    @LayoutRes
    private final int termsLayout(AvdHelper.AgreementType agreementType) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[agreementType.ordinal()];
        if (i2 == 1) {
            return R.layout.check_id_us_requirements;
        }
        if (i2 == 2) {
            return R.layout.check_id_eu_requirements;
        }
        if (i2 == 3) {
            return R.layout.challenge_25_requirements;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0040  */
    public final void bind$LastHundredYardsAndroid_release(AvdAgreementContract contract, View.OnClickListener continueListener, MeridianCheckbox.OnCheckedChangeListener checkChangeListener) {
        Object objM21538constructorimpl;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(continueListener, "continueListener");
        Intrinsics.checkNotNullParameter(checkChangeListener, "checkChangeListener");
        String bornBeforeDate = contract.getBornBeforeDate();
        if (bornBeforeDate != null) {
            try {
                Result.Companion companion = Result.Companion;
                objM21538constructorimpl = Result.m21538constructorimpl(LocalDate.parse(bornBeforeDate));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m21544isFailureimpl(objM21538constructorimpl)) {
                objM21538constructorimpl = null;
            }
            LocalDate localDate = (LocalDate) objM21538constructorimpl;
            if (localDate != null) {
                numValueOf = Integer.valueOf(localDate.getYear());
            } else {
                numValueOf = null;
            }
        } else {
            numValueOf = null;
        }
        Integer numBornBeforeConditionString = numValueOf != null ? bornBeforeConditionString(this.agreementType) : null;
        getMinAgeText().setText((numBornBeforeConditionString == null || numValueOf == null) ? getContext().getString(minimumAgeConditionString(this.agreementType), Integer.valueOf(contract.getMinAge())) : getContext().getString(numBornBeforeConditionString.intValue(), numValueOf));
        getContinueButton().setOnClickListener(continueListener);
        this.checkChangeListener = checkChangeListener;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
    }
}
