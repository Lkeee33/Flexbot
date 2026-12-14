package com.google.inject.internal.util;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes15.dex */
public final class SourceProvider {
    public static final SourceProvider DEFAULT_INSTANCE;
    public static final Object UNKNOWN_SOURCE = "[unknown source]";

    static {
        ImmutableSet immutableSetOf = ImmutableSet.of(SourceProvider.class.getName());
        SourceProvider sourceProvider = new SourceProvider();
        ImmutableSet.Builder builder = ImmutableSet.builder();
        Iterator<E> it = immutableSetOf.iterator();
        while (it.hasNext()) {
            builder.add((String) it.next());
        }
        builder.build();
        DEFAULT_INSTANCE = sourceProvider;
    }

    public SourceProvider() {
        throw null;
    }

    private static List<String> asStrings(Class<?>... clsArr) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        for (Class<?> cls : clsArr) {
            arrayListNewArrayList.add(cls.getName());
        }
        return arrayListNewArrayList;
    }
}
