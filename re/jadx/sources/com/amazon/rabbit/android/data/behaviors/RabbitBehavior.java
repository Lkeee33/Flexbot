package com.amazon.rabbit.android.data.behaviors;

import kotlin.Metadata;

/* JADX INFO: compiled from: RabbitBehavior.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002J\u0017\u0010\u0007\u001a\u00028\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0002\u0010\tR\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/behaviors/RabbitBehavior;", "Value", "", "key", "", "getKey", "()Ljava/lang/String;", "getValue", "value", "(Ljava/lang/String;)Ljava/lang/Object;", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RabbitBehavior<Value> {
    String getKey();

    Value getValue(String value);
}
