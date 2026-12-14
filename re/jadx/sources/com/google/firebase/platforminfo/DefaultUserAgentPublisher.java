package com.google.firebase.platforminfo;

import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.Dependency;
import com.google.firebase.components.Qualified;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes14.dex */
public final class DefaultUserAgentPublisher implements UserAgentPublisher {
    public final GlobalLibraryVersionRegistrar gamesSDKRegistrar;
    public final String javaSDKVersionUserAgent;

    public DefaultUserAgentPublisher(Set<LibraryVersion> set, GlobalLibraryVersionRegistrar globalLibraryVersionRegistrar) {
        this.javaSDKVersionUserAgent = toUserAgent(set);
        this.gamesSDKRegistrar = globalLibraryVersionRegistrar;
    }

    public static Component<UserAgentPublisher> component() {
        Component.Builder builder = Component.builder(UserAgentPublisher.class);
        builder.add(Dependency.setOf((Class<?>) LibraryVersion.class));
        builder.factory(new DefaultUserAgentPublisher$$ExternalSyntheticLambda0());
        return builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static UserAgentPublisher lambda$component$0(ComponentContainer componentContainer) {
        componentContainer.getClass();
        return new DefaultUserAgentPublisher(componentContainer.setOf(Qualified.unqualified(LibraryVersion.class)), GlobalLibraryVersionRegistrar.getInstance());
    }

    private static String toUserAgent(Set<LibraryVersion> set) {
        StringBuilder sb = new StringBuilder();
        Iterator<LibraryVersion> it = set.iterator();
        while (it.hasNext()) {
            LibraryVersion next = it.next();
            sb.append(next.getLibraryName());
            sb.append('/');
            sb.append(next.getVersion());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    @Override // com.google.firebase.platforminfo.UserAgentPublisher
    public final String getUserAgent() {
        Set setUnmodifiableSet;
        Set setUnmodifiableSet2;
        String str = this.javaSDKVersionUserAgent;
        GlobalLibraryVersionRegistrar globalLibraryVersionRegistrar = this.gamesSDKRegistrar;
        synchronized (globalLibraryVersionRegistrar.infos) {
            setUnmodifiableSet = Collections.unmodifiableSet(globalLibraryVersionRegistrar.infos);
        }
        if (setUnmodifiableSet.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(' ');
        synchronized (globalLibraryVersionRegistrar.infos) {
            setUnmodifiableSet2 = Collections.unmodifiableSet(globalLibraryVersionRegistrar.infos);
        }
        sb.append(toUserAgent(setUnmodifiableSet2));
        return sb.toString();
    }
}
