package com.amazon.lux.instrumentation.binder;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.lux.api.LuxComponent;
import com.amazon.lux.api.model.LuxSession;
import kotlin.Metadata;

/* JADX INFO: compiled from: LuxEventBinder.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J%\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\tH&¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lux/instrumentation/binder/LuxEventBinder;", "Target", "", "bind", "", "session", "Lcom/amazon/lux/api/model/LuxSession;", TypedValues.AttributesType.S_TARGET, "luxComponent", "Lcom/amazon/lux/api/LuxComponent;", "(Lcom/amazon/lux/api/model/LuxSession;Ljava/lang/Object;Lcom/amazon/lux/api/LuxComponent;)V", "LuxAndroidMobileAnalytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LuxEventBinder<Target> {
    void bind(LuxSession session, Target target, LuxComponent luxComponent);
}
