package coil3.memory;

import coil3.Image;
import java.util.Map;

/* JADX INFO: compiled from: StrongMemoryCache.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class RealStrongMemoryCache implements StrongMemoryCache {
    public final RealStrongMemoryCache$cache$1 cache;
    public final WeakMemoryCache weakMemoryCache;

    /* JADX INFO: compiled from: StrongMemoryCache.kt */
    public static final class InternalValue {
        public final Map<String, Object> extras;
        public final Image image;
        public final long size;

        public InternalValue(Image image, Map<String, ? extends Object> map, long j2) {
            this.image = image;
            this.extras = map;
            this.size = j2;
        }
    }

    public RealStrongMemoryCache(long j2, WeakMemoryCache weakMemoryCache) {
        this.weakMemoryCache = weakMemoryCache;
        this.cache = new RealStrongMemoryCache$cache$1(j2, this);
    }

    @Override // coil3.memory.StrongMemoryCache
    public final void clear() {
        this.cache.trimToSize(-1L);
    }

    @Override // coil3.memory.StrongMemoryCache
    public final MemoryCache.Value get(MemoryCache.Key key) {
        InternalValue internalValue = (InternalValue) this.cache.map.get(key);
        if (internalValue != null) {
            return new MemoryCache.Value(internalValue.image, internalValue.extras);
        }
        return null;
    }

    @Override // coil3.memory.StrongMemoryCache
    public final long getSize() {
        return this.cache.getSize();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // coil3.memory.StrongMemoryCache
    public final boolean remove(MemoryCache.Key key) {
        RealStrongMemoryCache$cache$1 realStrongMemoryCache$cache$1 = this.cache;
        Object objRemove = realStrongMemoryCache$cache$1.map.remove(key);
        if (objRemove != null) {
            realStrongMemoryCache$cache$1.size = realStrongMemoryCache$cache$1.getSize() - realStrongMemoryCache$cache$1.safeSizeOf(key, objRemove);
            realStrongMemoryCache$cache$1.entryRemoved(key, objRemove, null);
        }
        return objRemove != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // coil3.memory.StrongMemoryCache
    public final void set(MemoryCache.Key key, Image image, Map<String, ? extends Object> map, long j2) {
        RealStrongMemoryCache$cache$1 realStrongMemoryCache$cache$1 = this.cache;
        long j3 = realStrongMemoryCache$cache$1.maxSize;
        Map<K, V> map2 = realStrongMemoryCache$cache$1.map;
        if (j2 > j3) {
            Object objRemove = map2.remove(key);
            if (objRemove != null) {
                realStrongMemoryCache$cache$1.size = realStrongMemoryCache$cache$1.getSize() - realStrongMemoryCache$cache$1.safeSizeOf(key, objRemove);
                realStrongMemoryCache$cache$1.entryRemoved(key, objRemove, null);
            }
            this.weakMemoryCache.set(key, image, map, j2);
            return;
        }
        InternalValue internalValue = new InternalValue(image, map, j2);
        Object objPut = map2.put(key, internalValue);
        realStrongMemoryCache$cache$1.size = realStrongMemoryCache$cache$1.safeSizeOf(key, internalValue) + realStrongMemoryCache$cache$1.getSize();
        if (objPut != null) {
            realStrongMemoryCache$cache$1.size = realStrongMemoryCache$cache$1.getSize() - realStrongMemoryCache$cache$1.safeSizeOf(key, objPut);
            realStrongMemoryCache$cache$1.entryRemoved(key, objPut, internalValue);
        }
        realStrongMemoryCache$cache$1.trimToSize(realStrongMemoryCache$cache$1.maxSize);
    }

    @Override // coil3.memory.StrongMemoryCache
    public final void trimToSize(long j2) {
        this.cache.trimToSize(j2);
    }
}
