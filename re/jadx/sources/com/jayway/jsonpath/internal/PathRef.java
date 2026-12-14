package com.jayway.jsonpath.internal;

import com.jayway.jsonpath.Configuration;
import com.jayway.jsonpath.InvalidModificationException;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes16.dex */
public abstract class PathRef implements Comparable<PathRef> {
    public static final PathRef NO_OP = new AnonymousClass1(null);
    public final Object parent;

    /* JADX INFO: renamed from: com.jayway.jsonpath.internal.PathRef$1, reason: invalid class name */
    public static class AnonymousClass1 extends PathRef {
        @Override // com.jayway.jsonpath.internal.PathRef, java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(PathRef pathRef) {
            return compareTo(pathRef);
        }

        @Override // com.jayway.jsonpath.internal.PathRef
        public final Object getAccessor() {
            return null;
        }

        @Override // com.jayway.jsonpath.internal.PathRef
        public final void set(Object obj, Configuration configuration) {
        }
    }

    public static class ArrayIndexPathRef extends PathRef {
        public int index;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.jayway.jsonpath.internal.PathRef, java.lang.Comparable
        public final int compareTo(PathRef pathRef) {
            return pathRef instanceof ArrayIndexPathRef ? Integer.compare(((ArrayIndexPathRef) pathRef).index, this.index) : super.compareTo(pathRef);
        }

        @Override // com.jayway.jsonpath.internal.PathRef
        public final Object getAccessor() {
            return Integer.valueOf(this.index);
        }

        @Override // com.jayway.jsonpath.internal.PathRef
        public final void set(Object obj, Configuration configuration) {
            configuration.jsonProvider.setArrayIndex(this.parent, this.index, obj);
        }
    }

    public static class ObjectMultiPropertyPathRef extends PathRef {
        public Collection<String> properties;

        @Override // com.jayway.jsonpath.internal.PathRef, java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(PathRef pathRef) {
            return compareTo(pathRef);
        }

        @Override // com.jayway.jsonpath.internal.PathRef
        public final Object getAccessor() {
            return Utils.join("&&", this.properties);
        }

        @Override // com.jayway.jsonpath.internal.PathRef
        public final void set(Object obj, Configuration configuration) {
            Iterator<String> it = this.properties.iterator();
            while (it.hasNext()) {
                configuration.jsonProvider.setProperty(this.parent, it.next(), obj);
            }
        }
    }

    public static class ObjectPropertyPathRef extends PathRef {
        public String property;

        @Override // com.jayway.jsonpath.internal.PathRef, java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(PathRef pathRef) {
            return compareTo(pathRef);
        }

        @Override // com.jayway.jsonpath.internal.PathRef
        public final Object getAccessor() {
            return this.property;
        }

        @Override // com.jayway.jsonpath.internal.PathRef
        public final void set(Object obj, Configuration configuration) {
            configuration.jsonProvider.setProperty(this.parent, this.property, obj);
        }
    }

    public static class RootPathRef extends PathRef {
        @Override // com.jayway.jsonpath.internal.PathRef, java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(PathRef pathRef) {
            return compareTo(pathRef);
        }

        @Override // com.jayway.jsonpath.internal.PathRef
        public final Object getAccessor() {
            return "$";
        }

        @Override // com.jayway.jsonpath.internal.PathRef
        public final void set(Object obj, Configuration configuration) {
            throw new InvalidModificationException("Invalid set operation");
        }
    }

    public PathRef(Object obj) {
        this.parent = obj;
    }

    public static PathRef create(Object obj, int i2) {
        ArrayIndexPathRef arrayIndexPathRef = new ArrayIndexPathRef(obj);
        arrayIndexPathRef.index = i2;
        return arrayIndexPathRef;
    }

    public static PathRef create(Object obj, String str) {
        ObjectPropertyPathRef objectPropertyPathRef = new ObjectPropertyPathRef(obj);
        objectPropertyPathRef.property = str;
        return objectPropertyPathRef;
    }

    public static PathRef create(Object obj, Collection<String> collection) {
        ObjectMultiPropertyPathRef objectMultiPropertyPathRef = new ObjectMultiPropertyPathRef(obj);
        objectMultiPropertyPathRef.properties = collection;
        return objectMultiPropertyPathRef;
    }

    public static PathRef createRoot(Object obj) {
        return new RootPathRef(obj);
    }

    @Override // java.lang.Comparable
    public int compareTo(PathRef pathRef) {
        return getAccessor().toString().compareTo(pathRef.getAccessor().toString()) * (-1);
    }

    public abstract Object getAccessor();

    public abstract void set(Object obj, Configuration configuration);
}
