package androidx.camera.view;

import com.amazon.lastmile.checkinmodule.NativeCheckInModulePackage;
import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.react.NativeModuleInitializer;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PendingValue$$ExternalSyntheticOutline0 implements NativeCheckInModulePackage.ModuleFactory {
    public static int m(Money money, int i2, int i3) {
        return (money.hashCode() + i2) * i3;
    }

    public static String m(long j2, String str, StringBuilder sb) {
        sb.append(j2);
        sb.append(str);
        return sb.toString();
    }

    public static String m(Object obj, String str) {
        return str + obj;
    }

    public static void m(JsonWriter jsonWriter, String str, String str2, String str3) throws IOException {
        jsonWriter.beginObject();
        jsonWriter.name(str);
        jsonWriter.value(str2);
        jsonWriter.name(str3);
    }

    @Override // com.amazon.lastmile.checkinmodule.NativeCheckInModulePackage.ModuleFactory
    public NativeModule create(ReactApplicationContext reactApplicationContext) {
        return NativeModuleInitializer.registerCheckinPickupModules$lambda$1(reactApplicationContext);
    }
}
