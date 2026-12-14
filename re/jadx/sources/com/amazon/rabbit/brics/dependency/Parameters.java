package com.amazon.rabbit.brics.dependency;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DependencyContext.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0011\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B!\b\u0000\u0012\u0016\u0010\u0002\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0003\"\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0007\u001a\u0002H\b\"\u0004\b\u0000\u0010\bH\u0086\u0002¢\u0006\u0002\u0010\tJ\u0014\u0010\n\u001a\u0002H\b\"\u0004\b\u0000\u0010\bH\u0086\u0002¢\u0006\u0002\u0010\tJ\u0014\u0010\u000b\u001a\u0002H\b\"\u0004\b\u0000\u0010\bH\u0086\u0002¢\u0006\u0002\u0010\tJ\u0014\u0010\f\u001a\u0002H\b\"\u0004\b\u0000\u0010\bH\u0086\u0002¢\u0006\u0002\u0010\tJ\u0014\u0010\r\u001a\u0002H\b\"\u0004\b\u0000\u0010\bH\u0086\u0002¢\u0006\u0002\u0010\tJ\u0014\u0010\u000e\u001a\u0002H\b\"\u0004\b\u0000\u0010\bH\u0086\u0002¢\u0006\u0002\u0010\tJ\u0014\u0010\u000f\u001a\u0002H\b\"\u0004\b\u0000\u0010\bH\u0086\u0002¢\u0006\u0002\u0010\tJ\u0014\u0010\u0010\u001a\u0002H\b\"\u0004\b\u0000\u0010\bH\u0086\u0002¢\u0006\u0002\u0010\tJ\u0014\u0010\u0011\u001a\u0002H\b\"\u0004\b\u0000\u0010\bH\u0086\u0002¢\u0006\u0002\u0010\tJ\u0014\u0010\u0012\u001a\u0002H\b\"\u0004\b\u0000\u0010\bH\u0086\u0002¢\u0006\u0002\u0010\tR\u001a\u0010\u0002\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/brics/dependency/Parameters;", "", "values", "", "<init>", "([Ljava/lang/Object;)V", "[Ljava/lang/Object;", "component1", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/Object;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "Companion", "RabbitAndroidBrics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Parameters {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Parameters NONE = new Parameters(new Object[0]);
    private final Object[] values;

    /* JADX INFO: compiled from: DependencyContext.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/brics/dependency/Parameters$Companion;", "", "<init>", "()V", "NONE", "Lcom/amazon/rabbit/brics/dependency/Parameters;", "getNONE", "()Lcom/amazon/rabbit/brics/dependency/Parameters;", "RabbitAndroidBrics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Parameters getNONE() {
            return Parameters.NONE;
        }
    }

    public Parameters(Object... values) {
        Intrinsics.checkNotNullParameter(values, "values");
        this.values = values;
    }

    public final <T> T component1() {
        return (T) this.values[0];
    }

    public final <T> T component10() {
        return (T) this.values[9];
    }

    public final <T> T component2() {
        return (T) this.values[1];
    }

    public final <T> T component3() {
        return (T) this.values[2];
    }

    public final <T> T component4() {
        return (T) this.values[3];
    }

    public final <T> T component5() {
        return (T) this.values[4];
    }

    public final <T> T component6() {
        return (T) this.values[5];
    }

    public final <T> T component7() {
        return (T) this.values[6];
    }

    public final <T> T component8() {
        return (T) this.values[7];
    }

    public final <T> T component9() {
        return (T) this.values[8];
    }
}
