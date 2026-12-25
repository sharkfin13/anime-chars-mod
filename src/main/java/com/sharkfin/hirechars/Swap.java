package com.sharkfin.hirechars;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/**
 * 更新の後片付け。ゲームが閉じるのを待ってから、古いjarと新しいjarを入れ替える。
 * 別のプロセスで動くので、Java標準のものだけを使う。
 */
public final class Swap {
    public static void main(String[] args) throws Exception {
        long game = Long.parseLong(args[0]);
        Path old = Path.of(args[1]);
        Path download = Path.of(args[2]);
        Path target = Path.of(args[3]);
        ProcessHandle.of(game).ifPresent(p -> p.onExit().join());
        // Windowsは閉じた直後だとまだ消せないことがあるので、何度か試す
        if (!retry(() -> Files.deleteIfExists(old))) return;
        retry(() -> Files.move(download, target, StandardCopyOption.REPLACE_EXISTING));
    }

    private interface Step {
        void run() throws Exception;
    }

    private static boolean retry(Step step) throws InterruptedException {
        for (int i = 0; i < 120; i++) {
            try {
                step.run();
                return true;
            } catch (Exception e) {
                Thread.sleep(500);
            }
        }
        return false;
    }
}
