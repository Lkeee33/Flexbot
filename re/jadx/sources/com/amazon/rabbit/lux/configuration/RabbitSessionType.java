package com.amazon.rabbit.lux.configuration;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lux.api.model.LuxSessionType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RabbitSessionTypes.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/lux/configuration/RabbitSessionType;", "Lcom/amazon/lux/api/model/LuxSessionType;", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "Lcom/amazon/rabbit/lux/configuration/RabbitSessionTypes$LoggedInSession;", "RabbitAndroidLuxCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RabbitSessionType implements LuxSessionType {
    public static final int $stable = 0;
    private final String value;

    private RabbitSessionType(String str) {
        this.value = str;
    }

    public /* synthetic */ RabbitSessionType(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Override // com.amazon.lux.api.model.LuxSessionType
    public String getValue() {
        return this.value;
    }
}
