package com.amazon.rabbit.android.data.behaviors;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransporterBehaviorsPreferences.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0017\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\tJ\u001c\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0011H\u0016J!\u0010\u0012\u001a\u0002H\u0013\"\u0004\b\u0000\u0010\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0015H\u0016¢\u0006\u0002\u0010\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u000fH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/data/behaviors/TransporterBehaviorsPreferences;", "Lcom/amazon/rabbit/android/data/behaviors/TransporterBehaviorsDao;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "preferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getPreferences", "()Landroid/content/SharedPreferences;", "behaviorsTimeStamp", "", "writeBehaviors", "", "behaviors", "", "getBehaviorValue", "Value", "behavior", "Lcom/amazon/rabbit/android/data/behaviors/RabbitBehavior;", "(Lcom/amazon/rabbit/android/data/behaviors/RabbitBehavior;)Ljava/lang/Object;", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "Companion", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Singleton
public final class TransporterBehaviorsPreferences implements TransporterBehaviorsDao, RabbitPreferences {
    private static final String BEHAVIORS_PREFERENCE_FILE = "transporterBehaviors";
    private final String behaviorsTimeStamp;
    private final SharedPreferences preferences;
    public static final int $stable = 8;

    /* JADX WARN: Illegal instructions before constructor call */
    @Inject
    public TransporterBehaviorsPreferences(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(BEHAVIORS_PREFERENCE_FILE, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this(sharedPreferences);
    }

    public TransporterBehaviorsPreferences(SharedPreferences preferences) {
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        this.preferences = preferences;
        this.behaviorsTimeStamp = "behaviors_timestamp";
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public synchronized void clear() {
        this.preferences.edit().clear().apply();
    }

    @Override // com.amazon.rabbit.android.data.behaviors.TransporterBehaviorsDao
    public <Value> Value getBehaviorValue(RabbitBehavior<? extends Value> behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        return behavior.getValue(this.preferences.getString(behavior.getKey(), null));
    }

    public final SharedPreferences getPreferences() {
        return this.preferences;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.LOGIN;
    }

    @Override // com.amazon.rabbit.android.data.behaviors.TransporterBehaviorsDao
    public synchronized void writeBehaviors(Map<String, String> behaviors) {
        SharedPreferences.Editor editorEdit;
        try {
            Intrinsics.checkNotNullParameter(behaviors, "behaviors");
            if (!this.preferences.contains(this.behaviorsTimeStamp) && (editorEdit = this.preferences.edit()) != null) {
                editorEdit.clear();
                for (Map.Entry<String, String> entry : behaviors.entrySet()) {
                    editorEdit.putString(entry.getKey(), entry.getValue());
                }
                editorEdit.putBoolean(this.behaviorsTimeStamp, true);
                editorEdit.apply();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
