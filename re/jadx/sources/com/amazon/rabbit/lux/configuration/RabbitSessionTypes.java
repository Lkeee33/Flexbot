package com.amazon.rabbit.lux.configuration;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lux.api.model.LuxSessionType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RabbitSessionTypes.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/lux/configuration/RabbitSessionTypes;", "Lcom/amazon/lux/api/model/LuxSessionType;", "<init>", "()V", "LoggedInSession", "RabbitAndroidLuxCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RabbitSessionTypes implements LuxSessionType {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: RabbitSessionTypes.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/lux/configuration/RabbitSessionTypes$LoggedInSession;", "Lcom/amazon/rabbit/lux/configuration/RabbitSessionType;", "<init>", "()V", "RabbitAndroidLuxCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LoggedInSession extends RabbitSessionType {
        public static final int $stable = 0;
        public static final LoggedInSession INSTANCE = new LoggedInSession();

        private LoggedInSession() {
            super("LoggedInSession", null);
        }
    }

    private RabbitSessionTypes() {
    }

    public /* synthetic */ RabbitSessionTypes(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
