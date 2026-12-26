package com.sharkfin.hirechars.client;

import dev.kosmx.playerAnim.core.data.AnimationFormat;
import dev.kosmx.playerAnim.core.data.KeyframeAnimation;
import dev.kosmx.playerAnim.core.util.Ease;

/** tools/anim.py から作成。直接は編集しない */
final class Anims {
    static KeyframeAnimation build(int id) {
        KeyframeAnimation.AnimationBuilder b = new KeyframeAnimation.AnimationBuilder(AnimationFormat.JSON_EMOTECRAFT);
        switch (id) {
            case 0 -> a0(b);
            case 1 -> a1(b);
            case 2 -> a2(b);
            case 3 -> a3(b);
            case 4 -> a4(b);
            case 5 -> a5(b);
            case 6 -> a6(b);
            case 7 -> a7(b);
            case 8 -> a8(b);
            case 9 -> a9(b);
            case 10 -> a10(b);
            case 11 -> a11(b);
            case 12 -> Anims2.a12(b);
            case 13 -> Anims2.a13(b);
            case 14 -> Anims2.a14(b);
            case 15 -> Anims2.a15(b);
            case 16 -> Anims2.a16(b);
            case 17 -> Anims2.a17(b);
            case 18 -> Anims2.a18(b);
            case 19 -> Anims2.a19(b);
            case 20 -> Anims2.a20(b);
            case 21 -> Anims2.a21(b);
            case 22 -> Anims2.a22(b);
            case 23 -> Anims2.a23(b);
            case 24 -> Anims2.a24(b);
            case 25 -> Anims2.a25(b);
            case 26 -> Anims2.a26(b);
            case 27 -> Anims2.a27(b);
            case 28 -> Anims3.a28(b);
            case 29 -> Anims3.a29(b);
            case 30 -> Anims3.a30(b);
            case 31 -> Anims3.a31(b);
            case 32 -> Anims3.a32(b);
            case 33 -> Anims3.a33(b);
            case 34 -> Anims3.a34(b);
            case 35 -> Anims3.a35(b);
            case 36 -> Anims3.a36(b);
            case 37 -> Anims3.a37(b);
            case 38 -> Anims3.a38(b);
            case 39 -> Anims3.a39(b);
            case 40 -> Anims3.a40(b);
            case 41 -> Anims3.a41(b);
            case 42 -> Anims3.a42(b);
            case 43 -> Anims3.a43(b);
            case 44 -> Anims3.a44(b);
            case 45 -> Anims3.a45(b);
            case 46 -> Anims3.a46(b);
            case 47 -> Anims3.a47(b);
            case 48 -> Anims3.a48(b);
            case 49 -> Anims3.a49(b);
            case 50 -> Anims4.a50(b);
            case 51 -> Anims4.a51(b);
            case 52 -> Anims4.a52(b);
            case 53 -> Anims4.a53(b);
            case 54 -> Anims4.a54(b);
            case 55 -> Anims4.a55(b);
            case 56 -> Anims4.a56(b);
            case 57 -> Anims4.a57(b);
            case 58 -> Anims4.a58(b);
            case 59 -> Anims4.a59(b);
            case 60 -> Anims4.a60(b);
            case 61 -> Anims4.a61(b);
            case 62 -> Anims4.a62(b);
            default -> {
                return null;
            }
        }
        return b.build();
    }

    static void a0(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 10;
        b.stopTick = 14;
        Anims.k(b.rightArm.pitch, "0,io,0 3,out,-1.6581 6,out,-1.7453 10,io,-2.618");
        Anims.k(b.rightArm.yaw, "0,io,0 3,out,1.309 6,out,-1.309 10,io,-0.6981");
        Anims.k(b.rightArm.roll, "0,io,0 3,out,0.6981 6,out,0.1745 10,io,0.6109");
        Anims.k(b.rightArm.bend, "0,io,-0 3,out,-0.3491 6,out,-0.0873 10,io,-0.2618");
        Anims.k(b.leftArm.pitch, "0,io,0 3,out,0.3491 6,out,0.5236 10,io,0.1745");
        Anims.k(b.leftArm.yaw, "0,io,0 3,out,0 6,out,0 10,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 3,out,-0.7854 6,out,-1.2217 10,io,-0.6981");
        Anims.k(b.leftArm.bend, "0,io,-0 3,out,-0.6981 6,out,-0.3491 10,io,-0.3491");
        Anims.k(b.rightLeg.pitch, "0,io,0 3,out,0.2618 6,out,-0.4363 10,io,-0.1745");
        Anims.k(b.rightLeg.yaw, "0,io,0 3,out,0 6,out,0 10,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 3,out,0.1396 6,out,0.1396 10,io,0.1396");
        Anims.k(b.rightLeg.bend, "0,io,0 3,out,0 6,out,0.4363 10,io,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 3,out,-0.4363 6,out,0.3491 10,io,0.1745");
        Anims.k(b.leftLeg.yaw, "0,io,0 3,out,0 6,out,0 10,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 3,out,-0.1396 6,out,-0.1396 10,io,-0.1396");
        Anims.k(b.leftLeg.bend, "0,io,0 3,out,0.5236 6,out,0 10,io,0");
        Anims.k(b.torso.pitch, "0,io,0 3,out,0 6,out,0 10,io,0");
        Anims.k(b.torso.yaw, "0,io,0 3,out,0.9599 6,out,-1.0472 10,io,-0.5236");
        Anims.k(b.torso.roll, "0,io,0 3,out,0 6,out,0 10,io,0");
        Anims.k(b.torso.bend, "0,io,0 3,out,0.1396 6,out,0.2618 10,io,-0.0873");
        Anims.k(b.body.y, "0,io,0 3,out,-0.1 6,out,0 10,io,0");
        Anims.k(b.body.yaw, "0,io,0 3,out,0 6,out,-6.2832 10,io,-6.2832");
    }

    static void a1(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 14;
        b.stopTick = 18;
        Anims.k(b.rightArm.pitch, "0,io,0 4,back,-1.6581 10,io,-2.4435 14,io,-2.4435");
        Anims.k(b.rightArm.yaw, "0,io,0 4,back,-0.6109 10,io,0.5236 14,io,0.5236");
        Anims.k(b.rightArm.roll, "0,io,0 4,back,0 10,io,0.2618 14,io,0.2618");
        Anims.k(b.rightArm.bend, "0,io,-0 4,back,-1.309 10,io,-0.2618 14,io,-0.2618");
        Anims.k(b.leftArm.pitch, "0,io,0 4,back,-1.6581 10,io,-0.9599 14,io,-0.9599");
        Anims.k(b.leftArm.yaw, "0,io,0 4,back,0.6109 10,io,-0.5236 14,io,-0.5236");
        Anims.k(b.leftArm.roll, "0,io,0 4,back,0 10,io,-0.2618 14,io,-0.2618");
        Anims.k(b.leftArm.bend, "0,io,-0 4,back,-1.309 10,io,-0.2618 14,io,-0.2618");
        Anims.k(b.rightLeg.pitch, "0,io,0 4,back,-0.2618 10,io,-0.1745 14,io,-0.1745");
        Anims.k(b.rightLeg.yaw, "0,io,0 4,back,0 10,io,0 14,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 4,back,0.1047 10,io,0.1745 14,io,0.1745");
        Anims.k(b.rightLeg.bend, "0,io,0 4,back,0.3491 10,io,0 14,io,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 4,back,0.2618 10,io,0.1745 14,io,0.1745");
        Anims.k(b.leftLeg.yaw, "0,io,0 4,back,0 10,io,0 14,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 4,back,-0.1047 10,io,-0.1745 14,io,-0.1745");
        Anims.k(b.leftLeg.bend, "0,io,0 4,back,0.1745 10,io,0 14,io,0");
        Anims.k(b.torso.pitch, "0,io,0 4,back,0 10,io,0 14,io,0");
        Anims.k(b.torso.yaw, "0,io,0 4,back,0 10,io,0.2618 14,io,0.2618");
        Anims.k(b.torso.roll, "0,io,0 4,back,0 10,io,0 14,io,0");
        Anims.k(b.torso.bend, "0,io,0 4,back,0.1745 10,io,-0.1396 14,io,-0.1396");
    }

    static void a2(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 16;
        b.stopTick = 20;
        Anims.k(b.rightArm.pitch, "0,io,0 3,out,0.1745 6,back,0.1745 9,in,-3.2289 11,out,-1.2217 16,io,-1.2217");
        Anims.k(b.rightArm.yaw, "0,io,0 3,out,0 6,back,0 9,in,0 11,out,-0.3491 16,io,-0.3491");
        Anims.k(b.rightArm.roll, "0,io,0 3,out,0.3491 6,back,0.4363 9,in,0.4363 11,out,0 16,io,0");
        Anims.k(b.rightArm.bend, "0,io,-0 3,out,-0.5236 6,back,-0.5236 9,in,-1.0472 11,out,-0 16,io,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 3,out,-1.7453 6,back,-1.0472 9,in,-0.8727 11,out,0.3491 16,io,0.3491");
        Anims.k(b.leftArm.yaw, "0,io,0 3,out,0.2618 6,back,0.7854 9,in,0.6981 11,out,0 16,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 3,out,0 6,back,0 9,in,0 11,out,-0.5236 16,io,-0.5236");
        Anims.k(b.leftArm.bend, "0,io,-0 3,out,-0.1745 6,back,-2.0944 9,in,-2.0944 11,out,-0.8727 16,io,-0.8727");
        Anims.k(b.rightLeg.pitch, "0,io,0 3,out,0 6,back,0 9,in,0.2618 11,out,-0.7854 16,io,-0.7854");
        Anims.k(b.rightLeg.yaw, "0,io,0 3,out,0 6,back,0 9,in,0 11,out,0 16,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 3,out,0 6,back,0 9,in,0 11,out,0 16,io,0");
        Anims.k(b.rightLeg.bend, "0,io,0 3,out,0 6,back,0 9,in,0 11,out,0.7854 16,io,0.7854");
        Anims.k(b.leftLeg.pitch, "0,io,0 3,out,0 6,back,0 9,in,-0.3491 11,out,0.6109 16,io,0.6109");
        Anims.k(b.leftLeg.yaw, "0,io,0 3,out,0 6,back,0 9,in,0 11,out,0 16,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 3,out,0 6,back,0 9,in,0 11,out,0 16,io,0");
        Anims.k(b.leftLeg.bend, "0,io,0 3,out,0 6,back,0 9,in,0 11,out,0.3491 16,io,0.3491");
        Anims.k(b.torso.pitch, "0,io,0 3,out,0 6,back,0 9,in,0 11,out,0 16,io,0");
        Anims.k(b.torso.yaw, "0,io,0 3,out,0.6109 6,back,-0.3491 9,in,0.6109 11,out,-0.6981 16,io,-0.6981");
        Anims.k(b.torso.roll, "0,io,0 3,out,0 6,back,0 9,in,0 11,out,0 16,io,0");
        Anims.k(b.torso.bend, "0,io,0 3,out,0 6,back,0 9,in,-0.3491 11,out,0.6981 16,io,0.6109");
        Anims.k(b.head.pitch, "0,io,0 3,out,0 6,back,0 9,in,0 11,out,0 16,io,0");
        Anims.k(b.head.yaw, "0,io,0 3,out,-0.3491 6,back,0 9,in,0 11,out,0 16,io,0");
        Anims.k(b.body.y, "0,io,0 3,out,0 6,back,-0.05 9,in,0.15 11,out,-0.15 16,io,-0.15");
    }

    static void a3(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 36;
        b.stopTick = 40;
        Anims.k(b.rightArm.pitch, "0,io,0 2,lin,-1.2217 5,lin,-0.6927 8,lin,-0.6927 11,lin,-1.2217 14,lin,-1.7508 17,lin,-1.7508 20,lin,-1.2217 23,in,0.3491 27,back,-3.0543 36,io,-2.9671");
        Anims.k(b.rightArm.yaw, "0,io,0 2,lin,0.0873 5,lin,-0.1309 8,lin,-0.5672 11,lin,-0.7854 14,lin,-0.5672 17,lin,-0.1309 20,lin,0.0873 23,in,0 27,back,0 36,io,0");
        Anims.k(b.rightArm.roll, "0,io,0 2,lin,0 5,lin,0 8,lin,0 11,lin,0 14,lin,0 17,lin,0 20,lin,0 23,in,0.5236 27,back,0.6109 36,io,0.6981");
        Anims.k(b.rightArm.bend, "0,io,-0 2,lin,-0.7854 5,lin,-0.7854 8,lin,-0.7854 11,lin,-0.7854 14,lin,-0.7854 17,lin,-0.7854 20,lin,-0.7854 23,in,-1.5708 27,back,-0 36,io,-0.1745");
        Anims.k(b.leftArm.pitch, "0,io,0 2,lin,-0.3491 5,lin,-0.3491 8,lin,-0.3491 11,lin,-0.3491 14,lin,-0.3491 17,lin,-0.3491 20,lin,-0.3491 23,in,0.3491 27,back,-3.0543 36,io,-2.9671");
        Anims.k(b.leftArm.yaw, "0,io,0 2,lin,0 5,lin,0 8,lin,0 11,lin,0 14,lin,0 17,lin,0 20,lin,0 23,in,0 27,back,0 36,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 2,lin,-0.3491 5,lin,-0.3491 8,lin,-0.3491 11,lin,-0.3491 14,lin,-0.3491 17,lin,-0.3491 20,lin,-0.3491 23,in,-0.5236 27,back,-0.6109 36,io,-0.6981");
        Anims.k(b.leftArm.bend, "0,io,-0 2,lin,-1.0472 5,lin,-1.0472 8,lin,-1.0472 11,lin,-1.0472 14,lin,-1.0472 17,lin,-1.0472 20,lin,-1.0472 23,in,-1.5708 27,back,-0 36,io,-0.1745");
        Anims.k(b.rightLeg.pitch, "0,io,0 2,lin,-0.3491 5,lin,-0.3491 8,lin,-0.3491 11,lin,-0.3491 14,lin,-0.3491 17,lin,-0.3491 20,lin,-0.3491 23,in,-1.0472 27,back,-0.1745 36,io,0");
        Anims.k(b.rightLeg.yaw, "0,io,0 2,lin,0 5,lin,0 8,lin,0 11,lin,0 14,lin,0 17,lin,0 20,lin,0 23,in,0 27,back,0 36,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 2,lin,0.1396 5,lin,0.1396 8,lin,0.1396 11,lin,0.1396 14,lin,0.1396 17,lin,0.1396 20,lin,0.1396 23,in,0.1745 27,back,0.2094 36,io,0.2094");
        Anims.k(b.rightLeg.bend, "0,io,0 2,lin,0.4363 5,lin,0.4363 8,lin,0.4363 11,lin,0.4363 14,lin,0.4363 17,lin,0.4363 20,lin,0.4363 23,in,1.5708 27,back,0.5236 36,io,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 2,lin,0.2618 5,lin,0.2618 8,lin,0.2618 11,lin,0.2618 14,lin,0.2618 17,lin,0.2618 20,lin,0.2618 23,in,-1.0472 27,back,0.4363 36,io,0");
        Anims.k(b.leftLeg.yaw, "0,io,0 2,lin,0 5,lin,0 8,lin,0 11,lin,0 14,lin,0 17,lin,0 20,lin,0 23,in,0 27,back,0 36,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 2,lin,-0.1396 5,lin,-0.1396 8,lin,-0.1396 11,lin,-0.1396 14,lin,-0.1396 17,lin,-0.1396 20,lin,-0.1396 23,in,-0.1745 27,back,-0.2094 36,io,-0.2094");
        Anims.k(b.leftLeg.bend, "0,io,0 2,lin,0.3491 5,lin,0.3491 8,lin,0.3491 11,lin,0.3491 14,lin,0.3491 17,lin,0.3491 20,lin,0.3491 23,in,1.5708 27,back,1.0472 36,io,0");
        Anims.k(b.torso.pitch, "0,io,0 2,lin,0 5,lin,0 8,lin,0 11,lin,0 14,lin,0 17,lin,0 20,lin,0 23,in,0 27,back,0 36,io,0");
        Anims.k(b.torso.yaw, "0,io,0 2,lin,0 5,lin,0 8,lin,0 11,lin,0 14,lin,0 17,lin,0 20,lin,0 23,in,0 27,back,0 36,io,0");
        Anims.k(b.torso.roll, "0,io,0 2,lin,0 5,lin,0 8,lin,0 11,lin,0 14,lin,0 17,lin,0 20,lin,0 23,in,0 27,back,0 36,io,0");
        Anims.k(b.torso.bend, "0,io,0 2,lin,0.2618 5,lin,0.2618 8,lin,0.2618 11,lin,0.2618 14,lin,0.2618 17,lin,0.2618 20,lin,0.2618 23,in,0.7854 27,back,-0.4363 36,io,-0.2618");
        Anims.k(b.head.pitch, "0,io,0 2,lin,0 5,lin,0 8,lin,0 11,lin,0 14,lin,0 17,lin,0 20,lin,0 23,in,0 27,back,-0.5236 36,io,-0.4363");
        Anims.k(b.head.yaw, "0,io,0 2,lin,0 5,lin,0 8,lin,0 11,lin,0 14,lin,0 17,lin,0 20,lin,0 23,in,0 27,back,0 36,io,0");
        Anims.k(b.body.y, "0,io,0 2,lin,-0.12 5,lin,-0.12 8,lin,-0.12 11,lin,-0.12 14,lin,-0.12 17,lin,-0.12 20,lin,-0.12 23,in,-0.45 27,back,0.6 36,io,0");
        Anims.k(b.body.yaw, "0,io,0 2,lin,0 5,lin,0 8,lin,0 11,lin,0 14,lin,0 17,lin,0 20,lin,0 23,in,0 27,back,6.2832 36,io,6.2832");
    }

    static void a4(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 42;
        b.stopTick = 46;
        Anims.k(b.rightArm.pitch, "0,io,0 2,out,0.8378 3,exp,0.5236 5,out,0.4887 8,io,0.5934 12,in,1.0821 13,exp,-1.7802 15,out,-1.6406 20,lin,-1.6406 25,back,-1.3963 27,io,-1.4835 29,exp,0.1745 36,lin,0.1745 42,io,0");
        Anims.k(b.rightArm.yaw, "0,io,0 2,out,0 3,exp,0 5,out,0 8,io,0 12,in,0 13,exp,-0.1396 15,out,-0.3142 20,lin,-0.3142 25,back,-0.6109 27,io,-0.6981 29,exp,0 36,lin,0 42,io,0");
        Anims.k(b.rightArm.roll, "0,io,0 2,out,0.4538 3,exp,0.5585 5,out,0.6109 8,io,0.6283 12,in,0.8378 13,exp,0 15,out,0 20,lin,0 25,back,0 27,io,0 29,exp,1.2217 36,lin,1.2217 42,io,0.1745");
        Anims.k(b.rightArm.bend, "0,io,-0 2,out,-1.8326 3,exp,-2.0071 5,out,-2.0595 8,io,-2.1293 12,in,-2.3038 13,exp,-0 15,out,-0 20,lin,-0 25,back,-2.0944 27,io,-2.1817 29,exp,-0 36,lin,-0 42,io,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 2,out,-0.7854 3,exp,-1.6581 5,out,-1.8326 8,io,-1.885 12,in,-1.9548 13,exp,1.0821 15,out,0.9425 20,lin,0.9425 25,back,0.2618 27,io,0.2618 29,exp,0.2618 36,lin,0.2618 42,io,0");
        Anims.k(b.leftArm.yaw, "0,io,0 2,out,0 3,exp,0 5,out,0 8,io,0 12,in,0 13,exp,0 15,out,0 20,lin,0 25,back,0 27,io,0 29,exp,0 36,lin,0 42,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 2,out,-0.1745 3,exp,-0.0873 5,out,-0.0873 8,io,-0.0873 12,in,0.1396 13,exp,-0.6283 15,out,-0.733 20,lin,-0.733 25,back,-0.3491 27,io,-0.3491 29,exp,-0.3491 36,lin,-0.3491 42,io,-0.1745");
        Anims.k(b.leftArm.bend, "0,io,-0 2,out,-1.0472 3,exp,-0.2618 5,out,-0.0873 8,io,-0.0873 12,in,-0 13,exp,-1.5708 15,out,-1.6581 20,lin,-1.6581 25,back,-0.5236 27,io,-0.5236 29,exp,-0.5236 36,lin,-0.5236 42,io,-0");
        Anims.k(b.rightLeg.pitch, "0,io,0 2,out,-1.2217 3,exp,0.8727 5,out,1.0123 8,io,1.0472 12,in,0.6981 13,exp,0.9076 15,out,0.8727 20,lin,0.8727 25,back,0 27,io,0 29,exp,0 36,lin,0 42,io,0");
        Anims.k(b.rightLeg.yaw, "0,io,0 2,out,0 3,exp,0 5,out,0 8,io,0 12,in,0 13,exp,0 15,out,0 20,lin,0 25,back,0 27,io,0 29,exp,0 36,lin,0 42,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 2,out,0.1745 3,exp,0.1047 5,out,0.1047 8,io,0.1047 12,in,0.1745 13,exp,0.2094 15,out,0.2094 20,lin,0.2094 25,back,0.2094 27,io,0.2094 29,exp,0.2094 36,lin,0.2094 42,io,0.1047");
        Anims.k(b.rightLeg.bend, "0,io,0 2,out,1.885 3,exp,0.0873 5,out,0.1396 8,io,0.1745 12,in,0.5236 13,exp,0.1047 15,out,0.1396 20,lin,0.1396 25,back,0 27,io,0 29,exp,0 36,lin,0 42,io,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 2,out,0.5585 3,exp,-0.5236 5,out,0.5585 8,io,0.6109 12,in,-0.6981 13,exp,-1.1868 15,out,-1.1519 20,lin,-1.1519 25,back,0 27,io,0 29,exp,0 36,lin,0 42,io,0");
        Anims.k(b.leftLeg.yaw, "0,io,0 2,out,0 3,exp,0 5,out,0 8,io,0 12,in,0 13,exp,0 15,out,0 20,lin,0 25,back,0 27,io,0 29,exp,0 36,lin,0 42,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 2,out,-0.1745 3,exp,-0.1047 5,out,-0.1047 8,io,-0.1047 12,in,-0.1745 13,exp,-0.2094 15,out,-0.2094 20,lin,-0.2094 25,back,-0.2094 27,io,-0.2094 29,exp,-0.2094 36,lin,-0.2094 42,io,-0.1047");
        Anims.k(b.leftLeg.bend, "0,io,0 2,out,1.2217 3,exp,1.0472 5,out,1.3963 8,io,1.4835 12,in,1.2217 13,exp,1.2217 15,out,1.1868 20,lin,1.1868 25,back,0 27,io,0 29,exp,0 36,lin,0 42,io,0");
        Anims.k(b.torso.pitch, "0,io,0 2,out,0 3,exp,0 5,out,0 8,io,0 12,in,0 13,exp,0 15,out,0 20,lin,0 25,back,0 27,io,0 29,exp,0 36,lin,0 42,io,0");
        Anims.k(b.torso.yaw, "0,io,0 2,out,0 3,exp,0 5,out,0 8,io,0 12,in,1.0123 13,exp,-1.0821 15,out,-1.2566 20,lin,-1.2566 25,back,-0.1745 27,io,-0.0873 29,exp,0.3491 36,lin,0.3491 42,io,0");
        Anims.k(b.torso.roll, "0,io,0 2,out,0 3,exp,0 5,out,0 8,io,0 12,in,0 13,exp,0 15,out,0 20,lin,0 25,back,0 27,io,0 29,exp,0 36,lin,0 42,io,0");
        Anims.k(b.torso.bend, "0,io,0 2,out,0.7854 3,exp,0.9599 5,out,1.2217 8,io,1.2566 12,in,0.8727 13,exp,0.8029 15,out,0.6981 20,lin,0.6981 25,back,0 27,io,-0.0698 29,exp,-0.1047 36,lin,-0.1047 42,io,0");
        Anims.k(b.head.pitch, "0,io,0 2,out,-0.4363 3,exp,-0.5236 5,out,-0.8378 8,io,-0.8727 12,in,-0.5236 13,exp,-0.2443 15,out,-0.2094 20,lin,-0.2094 25,back,0.2094 27,io,0.1396 29,exp,-0.1396 36,lin,-0.1396 42,io,0");
        Anims.k(b.head.yaw, "0,io,0 2,out,0 3,exp,0 5,out,0 8,io,0 12,in,-0.6981 13,exp,0.7679 15,out,0.8727 20,lin,0.8727 25,back,-0.1745 27,io,-0.2443 29,exp,0.3142 36,lin,0.3142 42,io,0");
        Anims.k(b.body.y, "0,io,0 2,out,-0.56 3,exp,0.05 5,out,0.2 8,io,0.2 12,in,-0.05 13,exp,-0.42 15,out,-0.4 20,lin,-0.4 25,back,0 27,io,0 29,exp,0 36,lin,0 42,io,0");
    }

    static void a5(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 40;
        b.stopTick = 44;
        Anims.k(b.rightArm.pitch, "0,io,0 3,out,-1.3614 4,io,-1.4835 7,in,-1.6581 15,lin,-1.8326 16,exp,-2.4435 20,out,-2.1991 24,io,-2.4435 32,back,-2.618 40,io,-2.618");
        Anims.k(b.rightArm.yaw, "0,io,0 3,out,-0.384 4,io,-0.3491 7,in,-0.2094 15,lin,-0.2094 16,exp,0 20,out,0 24,io,0 32,back,-0.733 40,io,-0.733");
        Anims.k(b.rightArm.roll, "0,io,0 3,out,0 4,io,0 7,in,0 15,lin,0 16,exp,0.1745 20,out,0.2443 24,io,0.2443 32,back,0 40,io,0");
        Anims.k(b.rightArm.bend, "0,io,-0 3,out,-0.3491 4,io,-0.1745 7,in,-0 15,lin,-0 16,exp,-0 20,out,-0 24,io,-0.1745 32,back,-1.8326 40,io,-1.8326");
        Anims.k(b.leftArm.pitch, "0,io,0 3,out,-1.3614 4,io,-1.4835 7,in,-1.6581 15,lin,-1.8326 16,exp,-2.4435 20,out,-2.1991 24,io,-0.5236 32,back,0.0873 40,io,0.0873");
        Anims.k(b.leftArm.yaw, "0,io,0 3,out,0.384 4,io,0.3491 7,in,0.2094 15,lin,0.2094 16,exp,0 20,out,0 24,io,0 32,back,0 40,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 3,out,0 4,io,0 7,in,0 15,lin,0 16,exp,-0.1745 20,out,-0.2443 24,io,-0.5236 32,back,-0.733 40,io,-0.733");
        Anims.k(b.leftArm.bend, "0,io,-0 3,out,-0.3491 4,io,-0.1745 7,in,-0 15,lin,-0 16,exp,-0 20,out,-0 24,io,-0.3491 32,back,-1.7453 40,io,-1.7453");
        Anims.k(b.rightLeg.pitch, "0,io,0 3,out,-1.0123 4,io,-0.6109 7,in,-0.3491 15,lin,-0.3491 16,exp,-1.117 20,out,-1.1519 24,io,-0.9599 32,back,-0.3142 40,io,-0.3142");
        Anims.k(b.rightLeg.yaw, "0,io,0 3,out,0 4,io,0 7,in,0 15,lin,0 16,exp,0 20,out,0 24,io,0 32,back,0 40,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 3,out,0.2443 4,io,0.3491 7,in,0.384 15,lin,0.4189 16,exp,0.2094 20,out,0.2094 24,io,0.1745 32,back,0.1745 40,io,0.1745");
        Anims.k(b.rightLeg.bend, "0,io,0 3,out,1.1345 4,io,0.9599 7,in,0.6109 15,lin,0.6109 16,exp,0.8727 20,out,0.9599 24,io,0.7854 32,back,0.3491 40,io,0.3491");
        Anims.k(b.leftLeg.pitch, "0,io,0 3,out,0.6981 4,io,0.4363 7,in,0.3491 15,lin,0.3491 16,exp,0.8378 20,out,0.8727 24,io,0.6981 32,back,0.1396 40,io,0.1396");
        Anims.k(b.leftLeg.yaw, "0,io,0 3,out,0 4,io,0 7,in,0 15,lin,0 16,exp,0 20,out,0 24,io,0 32,back,0 40,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 3,out,-0.2443 4,io,-0.3491 7,in,-0.384 15,lin,-0.4189 16,exp,-0.1745 20,out,-0.1745 24,io,-0.1745 32,back,-0.1745 40,io,-0.1745");
        Anims.k(b.leftLeg.bend, "0,io,0 3,out,0.5236 4,io,0.8727 7,in,0.6109 15,lin,0.6109 16,exp,0.5236 20,out,0.5585 24,io,0.5236 32,back,0 40,io,0");
        Anims.k(b.torso.pitch, "0,io,0 3,out,0 4,io,0 7,in,0 15,lin,0 16,exp,0 20,out,0 24,io,0 32,back,0 40,io,0");
        Anims.k(b.torso.yaw, "0,io,0 3,out,0 4,io,0 7,in,0 15,lin,0 16,exp,0 20,out,0 24,io,0 32,back,0 40,io,0");
        Anims.k(b.torso.roll, "0,io,0 3,out,0 4,io,0 7,in,0 15,lin,0 16,exp,0 20,out,0 24,io,0 32,back,0 40,io,0");
        Anims.k(b.torso.bend, "0,io,0 3,out,0.8378 4,io,0.3491 7,in,-0.3491 15,lin,-0.4887 16,exp,0.9774 20,out,1.0821 24,io,0.5236 32,back,-0.2094 40,io,-0.2094");
        Anims.k(b.head.pitch, "0,io,0 3,out,-0.5585 4,io,-0.3491 7,in,0.1745 15,lin,0.2094 16,exp,-0.6981 20,out,-0.7679 24,io,-0.5236 32,back,-0.4887 40,io,-0.4887");
        Anims.k(b.head.yaw, "0,io,0 3,out,0 4,io,0 7,in,0 15,lin,0 16,exp,0 20,out,0 24,io,0 32,back,0 40,io,0");
        Anims.k(b.body.y, "0,io,0 3,out,-0.34 4,io,-0.35 7,in,-0.25 15,lin,-0.2 16,exp,-0.35 20,out,-0.4 24,io,-0.2 32,back,0 40,io,0");
        Anims.k(b.body.yaw, "0,io,0 3,out,0 4,io,0 7,in,2.0944 15,lin,12.0428 16,exp,12.5664 20,out,12.5664 24,io,12.5664 32,back,12.5664 40,io,12.5664");
    }

    static void a6(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 38;
        b.stopTick = 42;
        Anims.k(b.rightArm.pitch, "0,io,0 1,out,0.9076 2,lin,1.0472 3,lin,1.1519 5,exp,-3.1765 13,io,-3.0543 19,back,-0.4363 30,io,-0.6981 38,io,-0.3491");
        Anims.k(b.rightArm.yaw, "0,io,0 1,out,0 2,lin,0.1047 3,lin,-0.1047 5,exp,0 13,io,0 19,back,0 30,io,0 38,io,0");
        Anims.k(b.rightArm.roll, "0,io,0 1,out,0.4189 2,lin,0.4887 3,lin,0.5236 5,exp,0.1047 13,io,0.2443 19,back,1.8326 30,io,1.6581 38,io,0.5236");
        Anims.k(b.rightArm.bend, "0,io,-0 1,out,-0.1745 2,lin,-0.3142 3,lin,-0.3491 5,exp,-0 13,io,-0.0873 19,back,-0.2618 30,io,-0.4363 38,io,-0.3491");
        Anims.k(b.leftArm.pitch, "0,io,0 1,out,0.9076 2,lin,1.0472 3,lin,1.1519 5,exp,0.5236 13,io,0.4363 19,back,-0.4363 30,io,-0.6981 38,io,-0.3491");
        Anims.k(b.leftArm.yaw, "0,io,0 1,out,0 2,lin,0.1047 3,lin,-0.1047 5,exp,0 13,io,0 19,back,0 30,io,0 38,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 1,out,-0.4189 2,lin,-0.4887 3,lin,-0.5236 5,exp,-0.5236 13,io,-0.9599 19,back,-1.8326 30,io,-1.6581 38,io,-0.5236");
        Anims.k(b.leftArm.bend, "0,io,-0 1,out,-0.1745 2,lin,-0.3142 3,lin,-0.3491 5,exp,-0.3491 13,io,-0.3491 19,back,-0.2618 30,io,-0.4363 38,io,-0.3491");
        Anims.k(b.rightLeg.pitch, "0,io,0 1,out,-1.2217 2,lin,-1.2915 3,lin,-1.3265 5,exp,0.1396 13,io,0.3491 19,back,-0.6109 30,io,-0.7854 38,io,-0.2618");
        Anims.k(b.rightLeg.yaw, "0,io,0 1,out,0 2,lin,0 3,lin,0 5,exp,0 13,io,0 19,back,0 30,io,0 38,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 1,out,0.2094 2,lin,0.2443 3,lin,0.2443 5,exp,0.0698 13,io,0.1396 19,back,0.2793 30,io,0.2443 38,io,0.1396");
        Anims.k(b.rightLeg.bend, "0,io,0 1,out,1.9199 2,lin,2.0246 3,lin,2.0595 5,exp,0 13,io,0.5236 19,back,1.0472 30,io,1.2217 38,io,0.3491");
        Anims.k(b.leftLeg.pitch, "0,io,0 1,out,-1.2217 2,lin,-1.2915 3,lin,-1.3265 5,exp,-1.2217 13,io,-1.0472 19,back,0.3491 30,io,0.0873 38,io,0.1745");
        Anims.k(b.leftLeg.yaw, "0,io,0 1,out,0 2,lin,0 3,lin,0 5,exp,0 13,io,0 19,back,0 30,io,0 38,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 1,out,-0.2094 2,lin,-0.2443 3,lin,-0.2443 5,exp,-0.1396 13,io,-0.1745 19,back,-0.2793 30,io,-0.2443 38,io,-0.1396");
        Anims.k(b.leftLeg.bend, "0,io,0 1,out,1.9199 2,lin,2.0246 3,lin,2.0595 5,exp,1.9199 13,io,1.6581 19,back,1.309 30,io,0.8727 38,io,0.2618");
        Anims.k(b.torso.pitch, "0,io,0 1,out,0 2,lin,0 3,lin,0 5,exp,0 13,io,0 19,back,0 30,io,0 38,io,0");
        Anims.k(b.torso.yaw, "0,io,0 1,out,0 2,lin,0 3,lin,0 5,exp,0 13,io,0 19,back,0 30,io,0 38,io,0");
        Anims.k(b.torso.roll, "0,io,0 1,out,0 2,lin,0 3,lin,0 5,exp,0 13,io,0 19,back,0 30,io,0 38,io,0");
        Anims.k(b.torso.bend, "0,io,0 1,out,0.8727 2,lin,0.9774 3,lin,1.0123 5,exp,-0.1745 13,io,-0.1396 19,back,0.2094 30,io,0.384 38,io,0.1396");
        Anims.k(b.head.pitch, "0,io,0 1,out,-0.5236 2,lin,-0.6283 3,lin,-0.6632 5,exp,-0.6109 13,io,-0.4363 19,back,0.2618 30,io,0.4363 38,io,0");
        Anims.k(b.head.yaw, "0,io,0 1,out,0 2,lin,0.0698 3,lin,-0.0698 5,exp,0 13,io,0 19,back,0 30,io,0 38,io,0");
        Anims.k(b.body.y, "0,io,0 1,out,-0.62 2,lin,-0.68 3,lin,-0.7 5,exp,0.25 13,io,0.2 19,back,0.1 30,io,0 38,io,0");
    }

    static void a7(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 34;
        b.stopTick = 38;
        Anims.k(b.rightArm.pitch, "0,io,0 5,io,0.1745 11,in,0.5236 14,back,0.1745 19,io,0.0873 24,io,0.0873 34,io,0.0873");
        Anims.k(b.rightArm.yaw, "0,io,0 5,io,0 11,in,0 14,back,0 19,io,0 24,io,0 34,io,0");
        Anims.k(b.rightArm.roll, "0,io,0 5,io,0.4363 11,in,0.6109 14,back,2.0071 19,io,2.1817 24,io,2.0071 34,io,2.0944");
        Anims.k(b.rightArm.bend, "0,io,-0 5,io,-1.9199 11,in,-2.2689 14,back,-0.6981 19,io,-0.8727 24,io,-0.5236 34,io,-0.6981");
        Anims.k(b.leftArm.pitch, "0,io,0 5,io,0.1745 11,in,0.5236 14,back,0.1745 19,io,0.0873 24,io,0.0873 34,io,0.0873");
        Anims.k(b.leftArm.yaw, "0,io,0 5,io,0 11,in,0 14,back,0 19,io,0 24,io,0 34,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 5,io,-0.4363 11,in,-0.6109 14,back,-2.0071 19,io,-2.1817 24,io,-2.0071 34,io,-2.0944");
        Anims.k(b.leftArm.bend, "0,io,-0 5,io,-1.9199 11,in,-2.2689 14,back,-0.6981 19,io,-0.8727 24,io,-0.5236 34,io,-0.6981");
        Anims.k(b.rightLeg.pitch, "0,io,0 5,io,-0.9599 11,in,-1.0472 14,back,-0.1745 19,io,-0.1745 24,io,-0.1745 34,io,-0.1745");
        Anims.k(b.rightLeg.yaw, "0,io,0 5,io,0 11,in,0 14,back,0 19,io,0 24,io,0 34,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 5,io,0.3142 11,in,0.3491 14,back,0.4887 19,io,0.4887 24,io,0.4887 34,io,0.4363");
        Anims.k(b.rightLeg.bend, "0,io,0 5,io,1.4835 11,in,1.6581 14,back,0.2618 19,io,0 24,io,0 34,io,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 5,io,-0.9599 11,in,-1.0472 14,back,-0.1745 19,io,-0.1745 24,io,-0.1745 34,io,-0.1745");
        Anims.k(b.leftLeg.yaw, "0,io,0 5,io,0 11,in,0 14,back,0 19,io,0 24,io,0 34,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 5,io,-0.3142 11,in,-0.3491 14,back,-0.4887 19,io,-0.4887 24,io,-0.4887 34,io,-0.4363");
        Anims.k(b.leftLeg.bend, "0,io,0 5,io,1.4835 11,in,1.6581 14,back,0.2618 19,io,0 24,io,0 34,io,0");
        Anims.k(b.torso.pitch, "0,io,0 5,io,0 11,in,0 14,back,0 19,io,0 24,io,0 34,io,0");
        Anims.k(b.torso.yaw, "0,io,0 5,io,0 11,in,0 14,back,0 19,io,0 24,io,0 34,io,0");
        Anims.k(b.torso.roll, "0,io,0 5,io,0 11,in,0 14,back,0 19,io,0 24,io,0 34,io,0");
        Anims.k(b.torso.bend, "0,io,0 5,io,0.7854 11,in,0.8727 14,back,-0.6109 19,io,-0.5236 24,io,-0.576 34,io,-0.4887");
        Anims.k(b.head.pitch, "0,io,0 5,io,0.5236 11,in,0.6109 14,back,-0.7854 19,io,-0.6981 24,io,-0.7854 34,io,-0.6632");
        Anims.k(b.head.yaw, "0,io,0 5,io,0 11,in,0 14,back,0 19,io,0.1396 24,io,-0.1396 34,io,0");
        Anims.k(b.body.y, "0,io,0 5,io,-0.5 11,in,-0.55 14,back,0.15 19,io,0 24,io,0 34,io,0");
    }

    static void a8(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 12;
        b.stopTick = 16;
        Anims.k(b.rightArm.pitch, "0,io,0 4,out,-3.4907 7,exp,-0.9599 12,io,0.3491");
        Anims.k(b.rightArm.yaw, "0,io,0 4,out,0.3491 7,exp,-0.7854 12,io,-0.5236");
        Anims.k(b.rightArm.roll, "0,io,0 4,out,0.3491 7,exp,0 12,io,0");
        Anims.k(b.rightArm.bend, "0,io,-0 4,out,-1.5708 7,exp,-0 12,io,-0.3491");
        Anims.k(b.leftArm.pitch, "0,io,0 4,out,-1.5708 7,exp,0.5236 12,io,0.5236");
        Anims.k(b.leftArm.yaw, "0,io,0 4,out,-0.1745 7,exp,0 12,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 4,out,0 7,exp,-0.6981 12,io,-0.6981");
        Anims.k(b.leftArm.bend, "0,io,-0 4,out,-0.1745 7,exp,-0.8727 12,io,-0.8727");
        Anims.k(b.rightLeg.pitch, "0,io,0 4,out,0.3491 7,exp,0.6981 12,io,0.5236");
        Anims.k(b.rightLeg.yaw, "0,io,0 4,out,0 7,exp,0 12,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 4,out,0 7,exp,0 12,io,0");
        Anims.k(b.rightLeg.bend, "0,io,0 4,out,0.3491 7,exp,1.0472 12,io,0.6981");
        Anims.k(b.leftLeg.pitch, "0,io,0 4,out,-0.9599 7,exp,-0.6109 12,io,-0.5236");
        Anims.k(b.leftLeg.yaw, "0,io,0 4,out,0 7,exp,0 12,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 4,out,0 7,exp,0 12,io,0");
        Anims.k(b.leftLeg.bend, "0,io,0 4,out,0.8727 7,exp,0.5236 12,io,0.4363");
        Anims.k(b.torso.pitch, "0,io,0 4,out,0 7,exp,0 12,io,0");
        Anims.k(b.torso.yaw, "0,io,0 4,out,0.7854 7,exp,-0.8727 12,io,-0.6981");
        Anims.k(b.torso.roll, "0,io,0 4,out,0 7,exp,0 12,io,0");
        Anims.k(b.torso.bend, "0,io,0 4,out,-0.3491 7,exp,0.7854 12,io,0.6109");
        Anims.k(b.body.y, "0,io,0 4,out,0 7,exp,-0.15 12,io,-0.1");
    }

    static void a9(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 18;
        b.stopTick = 22;
        Anims.k(b.rightArm.pitch, "0,io,0 3,out,0.7854 5,exp,-3.2289 11,io,-3.1416 18,io,-2.618");
        Anims.k(b.rightArm.yaw, "0,io,0 3,out,0 5,exp,0 11,io,0 18,io,0");
        Anims.k(b.rightArm.roll, "0,io,0 3,out,0.3491 5,exp,0.1396 11,io,0.2094 18,io,0.6109");
        Anims.k(b.rightArm.bend, "0,io,-0 3,out,-0.8727 5,exp,-0 11,io,-0.1745 18,io,-0.3491");
        Anims.k(b.leftArm.pitch, "0,io,0 3,out,0.7854 5,exp,0.3491 11,io,0 18,io,-0.3491");
        Anims.k(b.leftArm.yaw, "0,io,0 3,out,0 5,exp,0 11,io,0 18,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 3,out,-0.3491 5,exp,-0.6109 11,io,-1.0472 18,io,-1.5708");
        Anims.k(b.leftArm.bend, "0,io,-0 3,out,-0.8727 5,exp,-0.3491 11,io,-0.6981 18,io,-0.3491");
        Anims.k(b.rightLeg.pitch, "0,io,0 3,out,-1.1345 5,exp,0.0873 11,io,-1.2217 18,io,-0.3491");
        Anims.k(b.rightLeg.yaw, "0,io,0 3,out,0 5,exp,0 11,io,0 18,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 3,out,0.1396 5,exp,0.0524 11,io,0.1745 18,io,0.2094");
        Anims.k(b.rightLeg.bend, "0,io,0 3,out,1.7453 5,exp,0 11,io,1.9199 18,io,0.5236");
        Anims.k(b.leftLeg.pitch, "0,io,0 3,out,-1.1345 5,exp,0.3491 11,io,-0.3491 18,io,-0.0873");
        Anims.k(b.leftLeg.yaw, "0,io,0 3,out,0 5,exp,0 11,io,0 18,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 3,out,-0.1396 5,exp,-0.0524 11,io,-0.1745 18,io,-0.2094");
        Anims.k(b.leftLeg.bend, "0,io,0 3,out,1.7453 5,exp,0.5236 11,io,0.8727 18,io,0.3491");
        Anims.k(b.torso.pitch, "0,io,0 3,out,0 5,exp,0 11,io,0 18,io,0");
        Anims.k(b.torso.yaw, "0,io,0 3,out,0 5,exp,0 11,io,0 18,io,0");
        Anims.k(b.torso.roll, "0,io,0 3,out,0 5,exp,0 11,io,0 18,io,0");
        Anims.k(b.torso.bend, "0,io,0 3,out,0.6109 5,exp,-0.2094 11,io,0.1396 18,io,0");
        Anims.k(b.head.pitch, "0,io,0 3,out,0 5,exp,-0.4363 11,io,0 18,io,0");
        Anims.k(b.head.yaw, "0,io,0 3,out,0 5,exp,0 11,io,0 18,io,0");
        Anims.k(b.body.y, "0,io,0 3,out,-0.55 5,exp,0.3 11,io,0 18,io,0");
        Anims.k(b.body.yaw, "0,io,0 3,out,0 5,exp,0 11,io,6.2832 18,io,6.2832");
    }

    static void a10(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 22;
        b.stopTick = 26;
        Anims.k(b.rightArm.pitch, "0,io,0 2,lin,-0.9599 4,lin,-1.4835 6,lin,-0.9599 8,lin,-1.4835 10,lin,-0.9599 13,back,-3.1416 22,io,-3.0543");
        Anims.k(b.rightArm.yaw, "0,io,0 2,lin,-0.4363 4,lin,-0.4363 6,lin,-0.4363 8,lin,-0.4363 10,lin,-0.4363 13,back,0 22,io,0");
        Anims.k(b.rightArm.roll, "0,io,0 2,lin,0 4,lin,0 6,lin,0 8,lin,0 10,lin,0 13,back,0.2618 22,io,0.3142");
        Anims.k(b.rightArm.bend, "0,io,-0 2,lin,-1.0472 4,lin,-1.0472 6,lin,-1.0472 8,lin,-1.0472 10,lin,-1.0472 13,back,-0.0873 22,io,-0.1745");
        Anims.k(b.leftArm.pitch, "0,io,0 2,lin,-1.4835 4,lin,-0.9599 6,lin,-1.4835 8,lin,-0.9599 10,lin,-1.4835 13,back,0.1745 22,io,0.1745");
        Anims.k(b.leftArm.yaw, "0,io,0 2,lin,0.4363 4,lin,0.4363 6,lin,0.4363 8,lin,0.4363 10,lin,0.4363 13,back,0 22,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 2,lin,0 4,lin,0 6,lin,0 8,lin,0 10,lin,0 13,back,-0.7854 22,io,-0.7854");
        Anims.k(b.leftArm.bend, "0,io,-0 2,lin,-1.0472 4,lin,-1.0472 6,lin,-1.0472 8,lin,-1.0472 10,lin,-1.0472 13,back,-1.7453 22,io,-1.7453");
        Anims.k(b.rightLeg.pitch, "0,io,0 2,lin,-0.8727 4,lin,-0.8727 6,lin,-0.8727 8,lin,-0.8727 10,lin,-0.8727 13,back,-0.0873 22,io,-0.0873");
        Anims.k(b.rightLeg.yaw, "0,io,0 2,lin,0 4,lin,0 6,lin,0 8,lin,0 10,lin,0 13,back,0 22,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 2,lin,0.2094 4,lin,0.2094 6,lin,0.2094 8,lin,0.2094 10,lin,0.2094 13,back,0.2443 22,io,0.2443");
        Anims.k(b.rightLeg.bend, "0,io,0 2,lin,1.3963 4,lin,1.3963 6,lin,1.3963 8,lin,1.3963 10,lin,1.3963 13,back,0 22,io,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 2,lin,-0.8727 4,lin,-0.8727 6,lin,-0.8727 8,lin,-0.8727 10,lin,-0.8727 13,back,0.0873 22,io,0.0873");
        Anims.k(b.leftLeg.yaw, "0,io,0 2,lin,0 4,lin,0 6,lin,0 8,lin,0 10,lin,0 13,back,0 22,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 2,lin,-0.2094 4,lin,-0.2094 6,lin,-0.2094 8,lin,-0.2094 10,lin,-0.2094 13,back,-0.2443 22,io,-0.2443");
        Anims.k(b.leftLeg.bend, "0,io,0 2,lin,1.3963 4,lin,1.3963 6,lin,1.3963 8,lin,1.3963 10,lin,1.3963 13,back,0 22,io,0");
        Anims.k(b.torso.pitch, "0,io,0 2,lin,0 4,lin,0 6,lin,0 8,lin,0 10,lin,0 13,back,0 22,io,0");
        Anims.k(b.torso.yaw, "0,io,0 2,lin,0 4,lin,0 6,lin,0 8,lin,0 10,lin,0 13,back,0 22,io,0");
        Anims.k(b.torso.roll, "0,io,0 2,lin,0 4,lin,0 6,lin,0 8,lin,0 10,lin,0 13,back,0 22,io,0");
        Anims.k(b.torso.bend, "0,io,0 2,lin,0.5236 4,lin,0.5236 6,lin,0.5236 8,lin,0.5236 10,lin,0.5236 13,back,-0.2618 22,io,-0.1745");
        Anims.k(b.head.pitch, "0,io,0 2,lin,0.5236 4,lin,0.5236 6,lin,0.5236 8,lin,0.5236 10,lin,0.5236 13,back,-0.3491 22,io,-0.3142");
        Anims.k(b.head.yaw, "0,io,0 2,lin,-0.1396 4,lin,0.1396 6,lin,-0.1396 8,lin,0.1396 10,lin,-0.1396 13,back,0 22,io,0");
        Anims.k(b.body.y, "0,io,0 2,lin,-0.4 4,lin,-0.4 6,lin,-0.4 8,lin,-0.4 10,lin,-0.4 13,back,0.1 22,io,0");
    }

    static void a11(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 52;
        b.stopTick = 56;
        Anims.k(b.rightArm.pitch, "0,io,0 4,out,-3.1416 7,in,-1.0472 12,io,-1.0472 16,io,-0.6981 19,io,-2.9671 22,io,-0.6981 25,io,-2.9671 28,io,-0.6981 31,io,-2.9671 34,io,-0.6981 37,io,-2.9671 46,back,-2.618 52,io,0.1745");
        Anims.k(b.rightArm.yaw, "0,io,0 4,out,0 7,in,-0.5236 12,io,-0.5236 16,io,0 19,io,0 22,io,0 25,io,0 28,io,0 31,io,0 34,io,0 37,io,0 46,back,0 52,io,0");
        Anims.k(b.rightArm.roll, "0,io,0 4,out,0.1745 7,in,0 12,io,0 16,io,0.3491 19,io,0.8727 22,io,0.3491 25,io,0.8727 28,io,0.3491 31,io,0.8727 34,io,0.3491 37,io,0.8727 46,back,1.6581 52,io,1.3963");
        Anims.k(b.rightArm.bend, "0,io,-0 4,out,-0.3491 7,in,-0.3491 12,io,-0.3491 16,io,-1.5708 19,io,-0.3491 22,io,-1.5708 25,io,-0.3491 28,io,-1.5708 31,io,-0.3491 34,io,-1.5708 37,io,-0.3491 46,back,-0.3491 52,io,-0.1745");
        Anims.k(b.leftArm.pitch, "0,io,0 4,out,-1.0472 7,in,-1.0472 12,io,-1.5708 16,io,-2.9671 19,io,-0.6981 22,io,-2.9671 25,io,-0.6981 28,io,-2.9671 31,io,-0.6981 34,io,-2.9671 37,io,-0.6981 46,back,-2.618 52,io,0.1745");
        Anims.k(b.leftArm.yaw, "0,io,0 4,out,0.4363 7,in,0.4363 12,io,0.5236 16,io,0 19,io,0 22,io,0 25,io,0 28,io,0 31,io,0 34,io,0 37,io,0 46,back,0 52,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 4,out,0 7,in,0 12,io,0 16,io,-0.8727 19,io,-0.3491 22,io,-0.8727 25,io,-0.3491 28,io,-0.8727 31,io,-0.3491 34,io,-0.8727 37,io,-0.3491 46,back,-1.6581 52,io,-1.3963");
        Anims.k(b.leftArm.bend, "0,io,-0 4,out,-1.3963 7,in,-1.3963 12,io,-2.0944 16,io,-0.3491 19,io,-1.5708 22,io,-0.3491 25,io,-1.5708 28,io,-0.3491 31,io,-1.5708 34,io,-0.3491 37,io,-1.5708 46,back,-0.3491 52,io,-0.1745");
        Anims.k(b.rightLeg.pitch, "0,io,0 4,out,0 7,in,0 12,io,0 16,io,0.4363 19,io,-1.2217 22,io,0.4363 25,io,-1.2217 28,io,0.4363 31,io,-1.2217 34,io,0.4363 37,io,-1.2217 46,back,-1.309 52,io,-1.0472");
        Anims.k(b.rightLeg.yaw, "0,io,0 4,out,0 7,in,0 12,io,0 16,io,0 19,io,0 22,io,0 25,io,0 28,io,0 31,io,0 34,io,0 37,io,0 46,back,0 52,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 4,out,0 7,in,0 12,io,0 16,io,0.2094 19,io,0.2094 22,io,0.2094 25,io,0.2094 28,io,0.2094 31,io,0.2094 34,io,0.2094 37,io,0.2094 46,back,0.4363 52,io,0.384");
        Anims.k(b.rightLeg.bend, "0,io,0 4,out,0 7,in,0 12,io,0 16,io,0.3491 19,io,1.3963 22,io,0.3491 25,io,1.3963 28,io,0.3491 31,io,1.3963 34,io,0.3491 37,io,1.3963 46,back,0.6981 52,io,1.3963");
        Anims.k(b.leftLeg.pitch, "0,io,0 4,out,0 7,in,0 12,io,0 16,io,-1.2217 19,io,0.4363 22,io,-1.2217 25,io,0.4363 28,io,-1.2217 31,io,0.4363 34,io,-1.2217 37,io,0.4363 46,back,-1.309 52,io,-1.0472");
        Anims.k(b.leftLeg.yaw, "0,io,0 4,out,0 7,in,0 12,io,0 16,io,0 19,io,0 22,io,0 25,io,0 28,io,0 31,io,0 34,io,0 37,io,0 46,back,0 52,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 4,out,0 7,in,0 12,io,0 16,io,-0.2094 19,io,-0.2094 22,io,-0.2094 25,io,-0.2094 28,io,-0.2094 31,io,-0.2094 34,io,-0.2094 37,io,-0.2094 46,back,-0.4363 52,io,-0.384");
        Anims.k(b.leftLeg.bend, "0,io,0 4,out,0 7,in,0 12,io,0 16,io,1.3963 19,io,0.3491 22,io,1.3963 25,io,0.3491 28,io,1.3963 31,io,0.3491 34,io,1.3963 37,io,0.3491 46,back,0.6981 52,io,1.3963");
        Anims.k(b.torso.pitch, "0,io,0 4,out,0 7,in,0 12,io,0 16,io,0 19,io,0 22,io,0 25,io,0 28,io,0 31,io,0 34,io,0 37,io,0 46,back,0 52,io,0");
        Anims.k(b.torso.yaw, "0,io,0 4,out,0 7,in,0 12,io,0 16,io,-0.5236 19,io,0.5236 22,io,-0.5236 25,io,0.5236 28,io,-0.5236 31,io,0.5236 34,io,-0.5236 37,io,0.5236 46,back,0 52,io,0");
        Anims.k(b.torso.roll, "0,io,0 4,out,0 7,in,0 12,io,0 16,io,0 19,io,0 22,io,0 25,io,0 28,io,0 31,io,0 34,io,0 37,io,0 46,back,0 52,io,0");
        Anims.k(b.torso.bend, "0,io,0 4,out,0 7,in,0.6109 12,io,0.3491 16,io,0.2618 19,io,-0.2618 22,io,0.2618 25,io,-0.2618 28,io,0.2618 31,io,-0.2618 34,io,0.2618 37,io,-0.2618 46,back,-0.6109 52,io,-0.3491");
        Anims.k(b.head.pitch, "0,io,0 4,out,0.4363 7,in,0.6109 12,io,0 16,io,-0.3491 19,io,-0.3491 22,io,-0.3491 25,io,-0.3491 28,io,-0.3491 31,io,-0.3491 34,io,-0.3491 37,io,-0.3491 46,back,-0.5236 52,io,0");
        Anims.k(b.head.yaw, "0,io,0 4,out,0 7,in,0 12,io,-0.6981 16,io,-0.6109 19,io,0.6109 22,io,-0.6109 25,io,0.6109 28,io,-0.6109 31,io,0.6109 34,io,-0.6109 37,io,0.6109 46,back,0 52,io,0");
        Anims.k(b.body.y, "0,io,0 4,out,0 7,in,-0.15 12,io,0 16,io,0 19,io,0.2 22,io,0 25,io,0.2 28,io,0 31,io,0.2 34,io,0 37,io,0.2 46,back,0.5 52,io,-0.4");
        Anims.k(b.body.yaw, "0,io,0 4,out,0 7,in,0 12,io,0 16,io,0 19,io,0 22,io,0 25,io,0 28,io,0 31,io,0 34,io,0 37,io,0 46,back,12.5664 52,io,12.5664");
    }

    static void k(KeyframeAnimation.StateCollection.State state, String keys) {
        for (String key : keys.split(" ")) {
            String[] v = key.split(",");
            state.addKeyFrame(Integer.parseInt(v[0]), Float.parseFloat(v[2]), ease(v[1]));
        }
    }

    private static Ease ease(String name) {
        return switch (name) {
            case "io" -> Ease.INOUTSINE;
            case "out" -> Ease.OUTCUBIC;
            case "in" -> Ease.INCUBIC;
            case "back" -> Ease.OUTBACK;
            case "exp" -> Ease.OUTEXPO;
            case "lin" -> Ease.LINEAR;
            default -> Ease.LINEAR;
        };
    }
}
