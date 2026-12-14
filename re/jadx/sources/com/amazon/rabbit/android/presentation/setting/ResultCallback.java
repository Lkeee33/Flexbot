package com.amazon.rabbit.android.presentation.setting;

import kotlin.Metadata;

/* JADX INFO: compiled from: ResultCallback.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/setting/ResultCallback;", "", "onResult", "", "result", "", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ResultCallback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final ResultCallback DEFAULT_RESULT_CALLBACK = new ResultCallback() { // from class: com.amazon.rabbit.android.presentation.setting.ResultCallback$Companion$DEFAULT_RESULT_CALLBACK$1
        @Override // com.amazon.rabbit.android.presentation.setting.ResultCallback
        public void onResult(int result) {
        }
    };

    /* JADX INFO: compiled from: ResultCallback.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/presentation/setting/ResultCallback$Companion;", "", "<init>", "()V", "DEFAULT_RESULT_CALLBACK", "Lcom/amazon/rabbit/android/presentation/setting/ResultCallback;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }

    void onResult(int result);
}
