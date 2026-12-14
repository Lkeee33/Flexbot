package com.amazon.rabbit.breaks.debug;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda3;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.amazon.rabbit.android.data.preferences.SharedPreferencesExtensionsKt;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: BreaksDebugPreferences.kt */
/* JADX INFO: loaded from: classes26.dex */
@Singleton
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\b\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020&H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR+\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0013\u0010\r\"\u0004\b\u0014\u0010\u000fR+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u00168F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\u001c8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u0011\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006("}, d2 = {"Lcom/amazon/rabbit/breaks/debug/BreaksDebugPreferences;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "<set-?>", "", "floatingButtonX", "getFloatingButtonX", "()F", "setFloatingButtonX", "(F)V", "floatingButtonX$delegate", "Lkotlin/properties/ReadWriteProperty;", "floatingButtonY", "getFloatingButtonY", "setFloatingButtonY", "floatingButtonY$delegate", "", "isDebugTimeEnabled", "()Z", "setDebugTimeEnabled", "(Z)V", "isDebugTimeEnabled$delegate", "", "mockedTimeMillis", "getMockedTimeMillis", "()J", "setMockedTimeMillis", "(J)V", "mockedTimeMillis$delegate", "clear", "", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "Companion", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BreaksDebugPreferences implements RabbitPreferences {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {new MutablePropertyReference1Impl(BreaksDebugPreferences.class, "floatingButtonX", "getFloatingButtonX()F", 0), new MutablePropertyReference1Impl(BreaksDebugPreferences.class, "floatingButtonY", "getFloatingButtonY()F", 0), new MutablePropertyReference1Impl(BreaksDebugPreferences.class, "isDebugTimeEnabled", "isDebugTimeEnabled()Z", 0), new MutablePropertyReference1Impl(BreaksDebugPreferences.class, "mockedTimeMillis", "getMockedTimeMillis()J", 0)};
    private static final float FLOATING_BUTTON_DEFAULT_X = 0.8f;
    private static final float FLOATING_BUTTON_DEFAULT_Y = 0.4f;

    /* JADX INFO: renamed from: floatingButtonX$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty floatingButtonX;

    /* JADX INFO: renamed from: floatingButtonY$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty floatingButtonY;

    /* JADX INFO: renamed from: isDebugTimeEnabled$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty isDebugTimeEnabled;

    /* JADX INFO: renamed from: mockedTimeMillis$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty mockedTimeMillis;
    private final SharedPreferences sharedPreferences;

    /* JADX WARN: Illegal instructions before constructor call */
    @Inject
    public BreaksDebugPreferences(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("BreaksDebugPreferences", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this(sharedPreferences);
    }

    private BreaksDebugPreferences(SharedPreferences sharedPreferences) {
        this.sharedPreferences = sharedPreferences;
        this.floatingButtonX = SharedPreferencesExtensionsKt.m16525float(sharedPreferences, "floating_button_x", 0.8f);
        this.floatingButtonY = SharedPreferencesExtensionsKt.m16525float(sharedPreferences, "floating_button_y", 0.4f);
        this.isDebugTimeEnabled = SharedPreferencesExtensionsKt.m16523boolean(sharedPreferences, "debug_time_enabled", false);
        this.mockedTimeMillis = SharedPreferencesExtensionsKt.m16527long(sharedPreferences, "mocked_time_millis", 0L);
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        DefaultGainProvider$$ExternalSyntheticLambda3.m(this.sharedPreferences);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float getFloatingButtonX() {
        return ((Number) this.floatingButtonX.getValue(this, $$delegatedProperties[0])).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float getFloatingButtonY() {
        return ((Number) this.floatingButtonY.getValue(this, $$delegatedProperties[1])).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long getMockedTimeMillis() {
        return ((Number) this.mockedTimeMillis.getValue(this, $$delegatedProperties[3])).longValue();
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.ON_DUTY_SESSION;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isDebugTimeEnabled() {
        return ((Boolean) this.isDebugTimeEnabled.getValue(this, $$delegatedProperties[2])).booleanValue();
    }

    public final void setDebugTimeEnabled(boolean z2) {
        this.isDebugTimeEnabled.setValue(this, $$delegatedProperties[2], Boolean.valueOf(z2));
    }

    public final void setFloatingButtonX(float f2) {
        this.floatingButtonX.setValue(this, $$delegatedProperties[0], Float.valueOf(f2));
    }

    public final void setFloatingButtonY(float f2) {
        this.floatingButtonY.setValue(this, $$delegatedProperties[1], Float.valueOf(f2));
    }

    public final void setMockedTimeMillis(long j2) {
        this.mockedTimeMillis.setValue(this, $$delegatedProperties[3], Long.valueOf(j2));
    }
}
