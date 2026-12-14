package com.amazon.rabbit.android.instacheck.bric.imageprocessing.taskhandler;

import com.amazon.rabbit.android.instacheck.InstaCheckEgregiousResult;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetectEgregiousImageProcessingTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/imageprocessing/taskhandler/DetectEgregiousModelInferenceResult;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "FAIL", "Companion", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum DetectEgregiousModelInferenceResult {
    SUCCESS,
    FAIL;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: DetectEgregiousImageProcessingTaskHandlerContract.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/bric/imageprocessing/taskhandler/DetectEgregiousModelInferenceResult$Companion;", "", "<init>", "()V", "fromModelResult", "Lcom/amazon/rabbit/android/instacheck/bric/imageprocessing/taskhandler/DetectEgregiousModelInferenceResult;", "result", "Lcom/amazon/rabbit/android/instacheck/InstaCheckEgregiousResult;", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: DetectEgregiousImageProcessingTaskHandlerContract.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[InstaCheckEgregiousResult.values().length];
                try {
                    iArr[InstaCheckEgregiousResult.PASS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[InstaCheckEgregiousResult.FAIL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DetectEgregiousModelInferenceResult fromModelResult(InstaCheckEgregiousResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            int i2 = WhenMappings.$EnumSwitchMapping$0[result.ordinal()];
            if (i2 == 1) {
                return DetectEgregiousModelInferenceResult.SUCCESS;
            }
            if (i2 == 2) {
                return DetectEgregiousModelInferenceResult.FAIL;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public static EnumEntries<DetectEgregiousModelInferenceResult> getEntries() {
        return $ENTRIES;
    }
}
