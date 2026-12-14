package com.amazon.identity.auth.device.api;

import androidx.annotation.NonNull;
import com.amazon.fireos.sdk.annotations.FireOsSdk;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public class ActorInfo {

    @FireOsSdk
    public static final String ACTOR_TYPE_ADULT = "PERSON.ADULT";

    @FireOsSdk
    public static final String ACTOR_TYPE_CHILD = "PERSON.CHILD";

    @FireOsSdk
    public static final String ACTOR_TYPE_TEEN = "PERSON.TEEN";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f1131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f1132d;

    @FireOsSdk
    public ActorInfo(@NonNull String str, @NonNull String str2, @NonNull String str3, String str4) {
        this.f1129a = str;
        this.f1130b = str2;
        this.f1131c = str3;
        this.f1132d = str4;
    }

    @FireOsSdk
    public String getAccountDirectedId() {
        return this.f1130b;
    }

    @FireOsSdk
    public String getActorDirectedId() {
        return this.f1131c;
    }

    @FireOsSdk
    public String getProgram() {
        return this.f1129a;
    }

    @FireOsSdk
    public String getSuggestedActorType() {
        return this.f1132d;
    }
}
