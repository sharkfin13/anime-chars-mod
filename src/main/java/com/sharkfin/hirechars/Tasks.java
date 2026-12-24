package com.sharkfin.hirechars;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntPredicate;

/** 数tickにまたがる能力の処理 */
public final class Tasks {
    private static final class Task {
        int age;
        final IntPredicate body;

        Task(IntPredicate body) {
            this.body = body;
        }
    }

    private static final List<Task> ACTIVE = new ArrayList<>();
    private static final List<Task> ADDED = new ArrayList<>();

    /** body は毎tick呼ばれ、false を返すと終了 */
    public static void run(IntPredicate body) {
        ADDED.add(new Task(body));
    }

    public static void later(int ticks, Runnable action) {
        run(age -> {
            if (age < ticks) return true;
            action.run();
            return false;
        });
    }

    static void tick() {
        ACTIVE.addAll(ADDED);
        ADDED.clear();
        ACTIVE.removeIf(t -> !t.body.test(t.age++));
    }

    static void clear() {
        ACTIVE.clear();
        ADDED.clear();
    }
}
