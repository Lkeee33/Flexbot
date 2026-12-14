package com.amazon.rabbit.android.shared.intrinsics;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import kotlin.Metadata;

/* JADX INFO: compiled from: CountDecrementer.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/shared/intrinsics/CountDecrementer;", "Lcom/amazon/rabbit/android/shared/intrinsics/BaseIntrinsicCreator;", "", "<init>", "()V", "create", HistoryManagerImpl.INPUT_KEY, "(I)Ljava/lang/Integer;", "getInputType", "Ljava/lang/Class;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CountDecrementer extends BaseIntrinsicCreator<Integer, Integer> {
    public static final int $stable = 0;

    public Integer create(int input) {
        if (input > Integer.MIN_VALUE) {
            input--;
        } else {
            RLog.e("CountDecrementer", "Attempting to decrement minimum integer limit, returning original input instead", (Throwable) null);
        }
        return Integer.valueOf(input);
    }

    @Override // com.amazon.rabbit.android.shared.intrinsics.BaseIntrinsicCreator
    public /* bridge */ /* synthetic */ Integer create(Integer num) {
        return create(num.intValue());
    }

    @Override // com.amazon.rabbit.android.shared.intrinsics.BaseIntrinsicCreator
    public Class<Integer> getInputType() {
        return Integer.TYPE;
    }
}
