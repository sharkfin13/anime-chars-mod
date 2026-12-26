package com.sharkfin.hirechars;

import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/** tools/bake/record.js が書き出した演出。座標は「使った人が原点で +z が正面」 */
public final class ShowData {
    public static final class Frame {
        public float mx, my, mz, alpha, dark, flash, lines, shake, glitch;
        public int yaw, pose, hit;
        /** 演出カメラの位置と、見ている点 */
        public float camX, camY, camZ, lookX, lookY, lookZ;
        /** 四角形: 12個で1枚 */
        public float[] quads;
        public int[] colors;
        /** 7個で1組: 種類, x, y, z, 色, 大きさ, 回転 */
        public float[] sprites;
        /** 8個で1組: 種類(255は色つきの粉), 色, 粉の大きさ, x, y, z, 数, 広がり / 速さは speeds */
        public float[] spawns;
        public float[] speeds;
        /** 8個で1組: a(xyz), b(xyz), 色, 太さ */
        public float[] streaks;
    }

    public final double cx, cz, radius;
    public final Frame[] frames;

    private ShowData(double cx, double cz, double radius, Frame[] frames) {
        this.cx = cx;
        this.cz = cz;
        this.radius = radius;
        this.frames = frames;
    }

    private static final Map<String, ShowData> CACHE = new HashMap<>();

    public static synchronized ShowData get(String name) {
        return CACHE.computeIfAbsent(name, ShowData::load);
    }

    /** 演出の座標を世界の座標にする (yaw はマイクラの向き) */
    public static Vec3d turn(double x, double y, double z, float yaw) {
        double r = yaw * MathHelper.RADIANS_PER_DEGREE;
        double c = Math.cos(r), s = Math.sin(r);
        return new Vec3d(x * c - z * s, y, x * s + z * c);
    }

    /** 的に合わせてずらす量の割合。手元はそのまま、奥へ行くほど的の方へ寄せる */
    public static double weight(double z, double anchorZ) {
        return anchorZ < 1 ? 1 : MathHelper.clamp(z / anchorZ, 0, 1);
    }

    private static float pos(DataInputStream in) throws IOException {
        return in.readShort() / 64f;
    }

    private static int rgb(DataInputStream in) throws IOException {
        return in.readUnsignedByte() << 16 | in.readUnsignedByte() << 8 | in.readUnsignedByte();
    }

    private static ShowData load(String name) {
        try (InputStream raw = ShowData.class.getResourceAsStream("/hirechars/shows/" + name + ".bin")) {
            if (raw == null) throw new IOException("missing");
            DataInputStream in = new DataInputStream(new GZIPInputStream(raw));
            Frame[] frames = new Frame[in.readUnsignedShort()];
            double cx = pos(in), cz = pos(in), radius = pos(in);
            for (int i = 0; i < frames.length; i++) {
                Frame f = new Frame();
                f.mx = pos(in);
                f.my = pos(in);
                f.mz = pos(in);
                f.yaw = in.readShort();
                f.alpha = in.readUnsignedByte() / 255f;
                f.pose = in.readShort();
                f.dark = in.readUnsignedByte() / 255f;
                f.flash = in.readUnsignedByte() / 255f;
                f.lines = in.readUnsignedByte() / 255f;
                f.shake = in.readUnsignedByte() / 64f;
                f.glitch = in.readUnsignedByte() / 255f;
                f.hit = in.readUnsignedByte();
                f.camX = pos(in);
                f.camY = pos(in);
                f.camZ = pos(in);
                f.lookX = pos(in);
                f.lookY = pos(in);
                f.lookZ = pos(in);
                int n = in.readUnsignedShort();
                f.quads = new float[n * 12];
                f.colors = new int[n];
                for (int q = 0; q < n; q++) {
                    int c = rgb(in);
                    f.colors[q] = in.readUnsignedByte() << 24 | c;
                    for (int k = 0; k < 12; k++) f.quads[q * 12 + k] = pos(in);
                }
                n = in.readUnsignedShort();
                f.sprites = new float[n * 7];
                for (int s = 0; s < n; s++) {
                    float[] a = f.sprites;
                    int o = s * 7;
                    a[o] = in.readUnsignedByte();
                    a[o + 1] = pos(in);
                    a[o + 2] = pos(in);
                    a[o + 3] = pos(in);
                    a[o + 4] = rgb(in);
                    a[o + 5] = in.readUnsignedShort() / 256f;
                    a[o + 6] = in.readShort() / 256f;
                }
                n = in.readUnsignedShort();
                f.spawns = new float[n * 8];
                f.speeds = new float[n];
                for (int s = 0; s < n; s++) {
                    float[] a = f.spawns;
                    int o = s * 8;
                    a[o] = in.readUnsignedByte();
                    a[o + 1] = rgb(in);
                    a[o + 2] = in.readUnsignedByte() / 32f;
                    a[o + 3] = pos(in);
                    a[o + 4] = pos(in);
                    a[o + 5] = pos(in);
                    a[o + 6] = in.readUnsignedByte();
                    a[o + 7] = in.readUnsignedByte() / 64f;
                    f.speeds[s] = in.readUnsignedByte() / 64f;
                }
                n = in.readUnsignedShort();
                f.streaks = new float[n * 8];
                for (int s = 0; s < n; s++) {
                    int o = s * 8;
                    for (int k = 0; k < 6; k++) f.streaks[o + k] = pos(in);
                    f.streaks[o + 6] = rgb(in);
                    f.streaks[o + 7] = in.readUnsignedByte();
                }
                frames[i] = f;
            }
            return new ShowData(cx, cz, radius, frames);
        } catch (IOException e) {
            throw new IllegalStateException("演出データが読めない: " + name, e);
        }
    }
}
