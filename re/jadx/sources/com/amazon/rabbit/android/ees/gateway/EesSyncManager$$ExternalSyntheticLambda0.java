package com.amazon.rabbit.android.ees.gateway;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.minerva.client.thirdparty.transport.OAuthProvider;
import java.util.ArrayList;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class EesSyncManager$$ExternalSyntheticLambda0 implements OAuthProvider {
    public static int m(Parcelable.Creator creator, Parcel parcel, ArrayList arrayList, int i2, int i3) {
        arrayList.add(creator.createFromParcel(parcel));
        return i2 + i3;
    }

    @Override // com.amazon.minerva.client.thirdparty.transport.OAuthProvider
    public String getAccessToken() {
        return EesSyncManager.lambda$new$0();
    }
}
