package com.amazon.feedback.utils.persistence;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.material.SwipeableKt$$ExternalSyntheticLambda3;
import androidx.compose.material3.DatePickerDefaults$$ExternalSyntheticOutline0;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.google.android.gms.internal.clearcut.zzaz$$ExternalSyntheticOutline0;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: DeliveryInstructionFeedbackStore.kt */
/* JADX INFO: loaded from: classes23.dex */
@Singleton
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016J\u001a\u0010\u000e\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\nH\u0016R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/feedback/utils/persistence/DeliveryInstructionFeedbackStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "setFeedbackSubmitted", "", "substopId", "", "feedbackOptionId", "isFeedbackSubmitted", "", "hashKey", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "Companion", "RabbitDeliveryInstructionFeedbackIngress-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class DeliveryInstructionFeedbackStore implements RabbitPreferences {
    public static final String DELIVERY_INSTRUCTION_FEEDBACK_SHARED_PREF_FILE = "delivery_instruction_feedback_shared_prefs";
    private final SharedPreferences sharedPreferences;

    @Inject
    public DeliveryInstructionFeedbackStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.sharedPreferences = context.getSharedPreferences(DELIVERY_INSTRUCTION_FEEDBACK_SHARED_PREF_FILE, 0);
    }

    private final String hashKey(String substopId, String feedbackOptionId) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(substopId, feedbackOptionId).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return ArraysKt___ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) new SwipeableKt$$ExternalSyntheticLambda3(2), 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence hashKey$lambda$0(byte b2) {
        return DatePickerDefaults$$ExternalSyntheticOutline0.m("%02x", "format(...)", 1, new Object[]{Byte.valueOf(b2)});
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        zzaz$$ExternalSyntheticOutline0.m(this.sharedPreferences);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.LOGIN;
    }

    public boolean isFeedbackSubmitted(String substopId, String feedbackOptionId) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(feedbackOptionId, "feedbackOptionId");
        if (substopId != null && substopId.length() != 0) {
            String strHashKey = hashKey(substopId, feedbackOptionId);
            if (this.sharedPreferences.getBoolean(strHashKey, false)) {
                return true;
            }
            String strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(substopId, feedbackOptionId);
            if (this.sharedPreferences.getBoolean(strM, false)) {
                this.sharedPreferences.edit().remove(strM).putBoolean(strHashKey, true).apply();
                return true;
            }
        }
        return false;
    }

    public void setFeedbackSubmitted(String substopId, String feedbackOptionId) {
        Intrinsics.checkNotNullParameter(substopId, "substopId");
        Intrinsics.checkNotNullParameter(feedbackOptionId, "feedbackOptionId");
        this.sharedPreferences.edit().putBoolean(hashKey(substopId, feedbackOptionId), true).apply();
    }
}
