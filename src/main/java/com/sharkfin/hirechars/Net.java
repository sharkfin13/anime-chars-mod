package com.sharkfin.hirechars;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

import java.util.List;

public final class Net {
    public record Cast(int slot) implements CustomPayload {
        public static final CustomPayload.Id<Cast> ID = new CustomPayload.Id<>(Identifier.of("hirechars", "cast"));
        public static final PacketCodec<RegistryByteBuf, Cast> CODEC = PacketCodec.tuple(PacketCodecs.VAR_INT, Cast::slot, Cast::new);

        @Override
        public CustomPayload.Id<? extends CustomPayload> getId() {
            return ID;
        }
    }

    /** chara = -1 なら未選択。cd は残りtick */
    public record State(int chara, int cd1, int cd2, int cd3, int cd4) implements CustomPayload {
        public static final CustomPayload.Id<State> ID = new CustomPayload.Id<>(Identifier.of("hirechars", "state"));
        public static final PacketCodec<RegistryByteBuf, State> CODEC = PacketCodec.tuple(
                PacketCodecs.VAR_INT, State::chara, PacketCodecs.VAR_INT, State::cd1, PacketCodecs.VAR_INT, State::cd2,
                PacketCodecs.VAR_INT, State::cd3, PacketCodecs.VAR_INT, State::cd4, State::new);

        @Override
        public CustomPayload.Id<? extends CustomPayload> getId() {
            return ID;
        }
    }

    public record Cutin(int chara) implements CustomPayload {
        public static final CustomPayload.Id<Cutin> ID = new CustomPayload.Id<>(Identifier.of("hirechars", "cutin"));
        public static final PacketCodec<RegistryByteBuf, Cutin> CODEC = PacketCodec.tuple(PacketCodecs.VAR_INT, Cutin::chara, Cutin::new);

        @Override
        public CustomPayload.Id<? extends CustomPayload> getId() {
            return ID;
        }
    }

    public record Select(List<Integer> ids) implements CustomPayload {
        public static final CustomPayload.Id<Select> ID = new CustomPayload.Id<>(Identifier.of("hirechars", "select"));
        public static final PacketCodec<RegistryByteBuf, Select> CODEC = PacketCodec.tuple(
                PacketCodecs.VAR_INT.collect(PacketCodecs.toList()), Select::ids, Select::new);

        @Override
        public CustomPayload.Id<? extends CustomPayload> getId() {
            return ID;
        }
    }

    public record CopySelect(List<Integer> ids) implements CustomPayload {
        public static final CustomPayload.Id<CopySelect> ID = new CustomPayload.Id<>(Identifier.of("hirechars", "copy_select"));
        public static final PacketCodec<RegistryByteBuf, CopySelect> CODEC = PacketCodec.tuple(
                PacketCodecs.VAR_INT.collect(PacketCodecs.toList()), CopySelect::ids, CopySelect::new);

        @Override
        public CustomPayload.Id<? extends CustomPayload> getId() {
            return ID;
        }
    }

    public record OpenCopy(int unused) implements CustomPayload {
        public static final CustomPayload.Id<OpenCopy> ID = new CustomPayload.Id<>(Identifier.of("hirechars", "open_copy"));
        public static final PacketCodec<RegistryByteBuf, OpenCopy> CODEC = PacketCodec.tuple(PacketCodecs.VAR_INT, OpenCopy::unused, OpenCopy::new);

        @Override
        public CustomPayload.Id<? extends CustomPayload> getId() {
            return ID;
        }
    }

    /** 能力を使った人の動きと画面の光 */
    public record Anim(int entity, int chara, int pose) implements CustomPayload {
        public static final CustomPayload.Id<Anim> ID = new CustomPayload.Id<>(Identifier.of("hirechars", "anim"));
        public static final PacketCodec<RegistryByteBuf, Anim> CODEC = PacketCodec.tuple(
                PacketCodecs.VAR_INT, Anim::entity, PacketCodecs.VAR_INT, Anim::chara, PacketCodecs.VAR_INT, Anim::pose, Anim::new);

        @Override
        public CustomPayload.Id<? extends CustomPayload> getId() {
            return ID;
        }
    }

    /** 技が当たった。damage は10倍した値 */
    public record Hit(int chara, int damage, int kill) implements CustomPayload {
        public static final CustomPayload.Id<Hit> ID = new CustomPayload.Id<>(Identifier.of("hirechars", "hit"));
        public static final PacketCodec<RegistryByteBuf, Hit> CODEC = PacketCodec.tuple(
                PacketCodecs.VAR_INT, Hit::chara, PacketCodecs.VAR_INT, Hit::damage, PacketCodecs.VAR_INT, Hit::kill, Hit::new);

        @Override
        public CustomPayload.Id<? extends CustomPayload> getId() {
            return ID;
        }
    }

    /** 近くに連携できる仲間がいる。duo = -1 ならいない。wait は使えるまでのtick */
    public record DuoState(int duo, int waitTicks) implements CustomPayload {
        public static final CustomPayload.Id<DuoState> ID = new CustomPayload.Id<>(Identifier.of("hirechars", "duo_state"));
        public static final PacketCodec<RegistryByteBuf, DuoState> CODEC = PacketCodec.tuple(
                PacketCodecs.VAR_INT, DuoState::duo, PacketCodecs.VAR_INT, DuoState::waitTicks, DuoState::new);

        @Override
        public CustomPayload.Id<? extends CustomPayload> getId() {
            return ID;
        }
    }

    public record DuoCutin(int duo) implements CustomPayload {
        public static final CustomPayload.Id<DuoCutin> ID = new CustomPayload.Id<>(Identifier.of("hirechars", "duo_cutin"));
        public static final PacketCodec<RegistryByteBuf, DuoCutin> CODEC = PacketCodec.tuple(PacketCodecs.VAR_INT, DuoCutin::duo, DuoCutin::new);

        @Override
        public CustomPayload.Id<? extends CustomPayload> getId() {
            return ID;
        }
    }

    /** 連携奥義中の固定カメラ。on = false で元に戻す */
    public record DuoCam(boolean on, double x, double y, double z, float yaw, float pitch) implements CustomPayload {
        public static final CustomPayload.Id<DuoCam> ID = new CustomPayload.Id<>(Identifier.of("hirechars", "duo_cam"));
        public static final PacketCodec<RegistryByteBuf, DuoCam> CODEC = PacketCodec.tuple(
                PacketCodecs.BOOL, DuoCam::on, PacketCodecs.DOUBLE, DuoCam::x, PacketCodecs.DOUBLE, DuoCam::y,
                PacketCodecs.DOUBLE, DuoCam::z, PacketCodecs.FLOAT, DuoCam::yaw, PacketCodecs.FLOAT, DuoCam::pitch, DuoCam::new);

        @Override
        public CustomPayload.Id<? extends CustomPayload> getId() {
            return ID;
        }
    }

    /** 分身の見た目。stand の位置に owner の姿を出して pose を再生する */
    /** 書き出した演出を流す */
    public record Play(int entity, String name, double x, double y, double z, float yaw,
                       float dx, float dy, float dz, float anchorZ, int from, int to, boolean follow, boolean drive) implements CustomPayload {
        public static final CustomPayload.Id<Play> ID = new CustomPayload.Id<>(Identifier.of("hirechars", "play"));
        public static final PacketCodec<RegistryByteBuf, Play> CODEC = PacketCodec.of(Play::write, Play::read);

        private void write(RegistryByteBuf buf) {
            buf.writeVarInt(entity);
            buf.writeString(name);
            buf.writeDouble(x);
            buf.writeDouble(y);
            buf.writeDouble(z);
            buf.writeFloat(yaw);
            buf.writeFloat(dx);
            buf.writeFloat(dy);
            buf.writeFloat(dz);
            buf.writeFloat(anchorZ);
            buf.writeVarInt(from);
            buf.writeVarInt(to);
            buf.writeBoolean(follow);
            buf.writeBoolean(drive);
        }

        private static Play read(RegistryByteBuf buf) {
            return new Play(buf.readVarInt(), buf.readString(), buf.readDouble(), buf.readDouble(), buf.readDouble(),
                    buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readFloat(),
                    buf.readVarInt(), buf.readVarInt(), buf.readBoolean(), buf.readBoolean());
        }

        @Override
        public CustomPayload.Id<? extends CustomPayload> getId() {
            return ID;
        }
    }

    public record Ghost(int stand, java.util.UUID owner, int pose) implements CustomPayload {
        public static final CustomPayload.Id<Ghost> ID = new CustomPayload.Id<>(Identifier.of("hirechars", "ghost"));
        public static final PacketCodec<RegistryByteBuf, Ghost> CODEC = PacketCodec.tuple(
                PacketCodecs.VAR_INT, Ghost::stand, net.minecraft.util.Uuids.PACKET_CODEC, Ghost::owner,
                PacketCodecs.VAR_INT, Ghost::pose, Ghost::new);

        @Override
        public CustomPayload.Id<? extends CustomPayload> getId() {
            return ID;
        }
    }

    public static void register() {
        PayloadTypeRegistry.playS2C().register(Ghost.ID, Ghost.CODEC);
        PayloadTypeRegistry.playS2C().register(Play.ID, Play.CODEC);
        PayloadTypeRegistry.playS2C().register(DuoState.ID, DuoState.CODEC);
        PayloadTypeRegistry.playS2C().register(DuoCutin.ID, DuoCutin.CODEC);
        PayloadTypeRegistry.playS2C().register(DuoCam.ID, DuoCam.CODEC);
        PayloadTypeRegistry.playS2C().register(Hit.ID, Hit.CODEC);
        PayloadTypeRegistry.playS2C().register(Anim.ID, Anim.CODEC);
        PayloadTypeRegistry.playC2S().register(CopySelect.ID, CopySelect.CODEC);
        PayloadTypeRegistry.playS2C().register(OpenCopy.ID, OpenCopy.CODEC);
        PayloadTypeRegistry.playC2S().register(Select.ID, Select.CODEC);
        PayloadTypeRegistry.playC2S().register(Cast.ID, Cast.CODEC);
        PayloadTypeRegistry.playS2C().register(State.ID, State.CODEC);
        PayloadTypeRegistry.playS2C().register(Cutin.ID, Cutin.CODEC);
    }
}
