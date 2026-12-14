package dagger.internal;

import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes19.dex */
public final class ProblemDetector {

    public static class ArraySet<T> extends AbstractSet<T> {
        private final ArrayList<T> list = new ArrayList<>();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(T t2) {
            this.list.add(t2);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<T> iterator() {
            return this.list.iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            throw new UnsupportedOperationException();
        }
    }

    private static void detectCircularDependencies(Collection<Binding<?>> collection, List<Binding<?>> list) {
        for (Binding<?> binding : collection) {
            if (!binding.isCycleFree()) {
                if (binding.isVisiting()) {
                    int iIndexOf = list.indexOf(binding);
                    StringBuilder sb = new StringBuilder("Dependency cycle:");
                    for (int i2 = iIndexOf; i2 < list.size(); i2++) {
                        sb.append("\n    ");
                        sb.append(i2 - iIndexOf);
                        sb.append(". ");
                        sb.append(list.get(i2).provideKey);
                        sb.append(" bound by ");
                        sb.append(list.get(i2));
                    }
                    sb.append("\n    0. ");
                    sb.append(binding.provideKey);
                    throw new IllegalStateException(sb.toString());
                }
                binding.setVisiting(true);
                list.add(binding);
                try {
                    ArraySet arraySet = new ArraySet();
                    binding.getDependencies(arraySet, arraySet);
                    detectCircularDependencies(arraySet, list);
                    binding.setCycleFree(true);
                    list.remove(list.size() - 1);
                    binding.setVisiting(false);
                } catch (Throwable th) {
                    list.remove(list.size() - 1);
                    binding.setVisiting(false);
                    throw th;
                }
            }
        }
    }

    public void detectCircularDependencies(Collection<Binding<?>> collection) {
        detectCircularDependencies(collection, new ArrayList());
    }

    public void detectProblems(Collection<Binding<?>> collection) {
        detectCircularDependencies(collection);
        detectUnusedBinding(collection);
    }

    public void detectUnusedBinding(Collection<Binding<?>> collection) {
        ArrayList arrayList = new ArrayList();
        for (Binding<?> binding : collection) {
            if (!binding.library() && !binding.dependedOn()) {
                arrayList.add(binding);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder("You have these unused @Provider methods:");
        int i2 = 0;
        while (i2 < arrayList.size()) {
            sb.append("\n    ");
            int i3 = i2 + 1;
            sb.append(i3);
            sb.append(". ");
            sb.append(((Binding) arrayList.get(i2)).requiredBy);
            i2 = i3;
        }
        sb.append("\n    Set library=true in your module to disable this check.");
        throw new IllegalStateException(sb.toString());
    }
}
