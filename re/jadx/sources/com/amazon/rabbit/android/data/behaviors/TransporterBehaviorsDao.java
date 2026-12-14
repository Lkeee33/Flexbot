package com.amazon.rabbit.android.data.behaviors;

import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: TransporterBehaviorsDao.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005H&J!\u0010\u0007\u001a\u0002H\b\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\nH&¢\u0006\u0002\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/behaviors/TransporterBehaviorsDao;", "", "writeBehaviors", "", "behaviors", "", "", "getBehaviorValue", "Value", "behavior", "Lcom/amazon/rabbit/android/data/behaviors/RabbitBehavior;", "(Lcom/amazon/rabbit/android/data/behaviors/RabbitBehavior;)Ljava/lang/Object;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TransporterBehaviorsDao {
    <Value> Value getBehaviorValue(RabbitBehavior<? extends Value> behavior);

    void writeBehaviors(Map<String, String> behaviors);
}
