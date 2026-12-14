package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.Dependency;
import java.util.UUID;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes15.dex */
public final class SharedPrefManager {

    @NonNull
    public static final Component<?> COMPONENT;

    @NonNull
    public static final String PREF_FILE = "com.google.mlkit.internal";

    @NonNull
    public final Context zza;

    static {
        Component.Builder builder = Component.builder(SharedPrefManager.class);
        builder.add(Dependency.required((Class<?>) MlKitContext.class));
        builder.add(Dependency.required((Class<?>) Context.class));
        builder.factory(new ComponentFactory() { // from class: com.google.mlkit.common.sdkinternal.zzs
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return new SharedPrefManager((Context) componentContainer.get(Context.class));
            }
        });
        COMPONENT = builder.build();
    }

    public SharedPrefManager(@NonNull Context context) {
        this.zza = context;
    }

    @NonNull
    public static SharedPrefManager getInstance(@NonNull MlKitContext mlKitContext) {
        return (SharedPrefManager) mlKitContext.get(SharedPrefManager.class);
    }

    @NonNull
    public final synchronized String getMlSdkInstanceId() {
        String string = this.zza.getSharedPreferences(PREF_FILE, 0).getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        this.zza.getSharedPreferences(PREF_FILE, 0).edit().putString("ml_sdk_instance_id", string2).apply();
        return string2;
    }
}
