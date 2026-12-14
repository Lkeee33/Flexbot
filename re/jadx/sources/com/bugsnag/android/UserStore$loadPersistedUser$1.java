package com.bugsnag.android;

import android.util.JsonReader;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: UserStore.kt */
/* JADX INFO: loaded from: classes27.dex */
public final /* synthetic */ class UserStore$loadPersistedUser$1 extends FunctionReferenceImpl implements Function1<JsonReader, User> {
    @Override // kotlin.jvm.functions.Function1
    public final User invoke(JsonReader jsonReader) throws IOException {
        JsonReader jsonReader2 = jsonReader;
        ((User.Companion) this.receiver).getClass();
        jsonReader2.beginObject();
        String str = null;
        String str2 = null;
        String str3 = null;
        while (jsonReader2.hasNext()) {
            String strNextName = jsonReader2.nextName();
            String strNextString = jsonReader2.nextString();
            if (strNextName != null) {
                int iHashCode = strNextName.hashCode();
                if (iHashCode != 3355) {
                    if (iHashCode != 3373707) {
                        if (iHashCode == 96619420 && strNextName.equals("email")) {
                            str2 = strNextString;
                        }
                    } else if (strNextName.equals("name")) {
                        str3 = strNextString;
                    }
                } else if (strNextName.equals("id")) {
                    str = strNextString;
                }
            }
        }
        User user = new User(str, str2, str3);
        jsonReader2.endObject();
        return user;
    }
}
