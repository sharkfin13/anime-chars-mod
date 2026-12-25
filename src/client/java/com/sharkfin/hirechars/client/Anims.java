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
        b.endTick = 19;
        b.stopTick = 23;
        Anims.k(b.rightArm.pitch, "0,io,0 2,out,0.7854 3,exp,0.5236 5,out,0.4887 12,io,0.5585 14,exp,-1.7104 19,io,-1.6057");
        Anims.k(b.rightArm.yaw, "0,io,0 2,out,0 3,exp,0 5,out,0 12,io,0 14,exp,0 19,io,0");
        Anims.k(b.rightArm.roll, "0,io,0 2,out,0.4363 3,exp,0.5585 5,out,0.6109 12,io,0.6109 14,exp,0.0698 19,io,0.1047");
        Anims.k(b.rightArm.bend, "0,io,-0 2,out,-1.7453 3,exp,-2.0071 5,out,-2.0595 12,io,-2.0944 14,exp,-0 19,io,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 2,out,-0.6981 3,exp,-1.6581 5,out,-1.8326 12,io,-1.885 14,exp,0.7854 19,io,0.733");
        Anims.k(b.leftArm.yaw, "0,io,0 2,out,0 3,exp,0 5,out,0 12,io,0 14,exp,0 19,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 2,out,-0.1745 3,exp,-0.0873 5,out,-0.0873 12,io,-0.0873 14,exp,-0.5236 19,io,-0.5236");
        Anims.k(b.leftArm.bend, "0,io,-0 2,out,-1.0472 3,exp,-0.2618 5,out,-0.0873 12,io,-0.0873 14,exp,-1.3963 19,io,-1.3963");
        Anims.k(b.rightLeg.pitch, "0,io,0 2,out,-1.1345 3,exp,0.8727 5,out,1.0123 12,io,1.0472 14,exp,0.6981 19,io,0.6981");
        Anims.k(b.rightLeg.yaw, "0,io,0 2,out,0 3,exp,0 5,out,0 12,io,0 14,exp,0 19,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 2,out,0.1745 3,exp,0.1047 5,out,0.1047 12,io,0.1047 14,exp,0.1745 19,io,0.1745");
        Anims.k(b.rightLeg.bend, "0,io,0 2,out,1.7453 3,exp,0.0873 5,out,0.1396 12,io,0.1745 14,exp,0.2618 19,io,0.2618");
        Anims.k(b.leftLeg.pitch, "0,io,0 2,out,0.5236 3,exp,-0.5236 5,out,0.5585 12,io,0.6109 14,exp,-0.9599 19,io,-0.9599");
        Anims.k(b.leftLeg.yaw, "0,io,0 2,out,0 3,exp,0 5,out,0 12,io,0 14,exp,0 19,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 2,out,-0.1745 3,exp,-0.1047 5,out,-0.1047 12,io,-0.1047 14,exp,-0.1745 19,io,-0.1745");
        Anims.k(b.leftLeg.bend, "0,io,0 2,out,1.1345 3,exp,1.0472 5,out,1.3963 12,io,1.4835 14,exp,1.0472 19,io,1.0472");
        Anims.k(b.torso.pitch, "0,io,0 2,out,0 3,exp,0 5,out,0 12,io,0 14,exp,0 19,io,0");
        Anims.k(b.torso.yaw, "0,io,0 2,out,0 3,exp,0 5,out,0 12,io,0 14,exp,-0.7854 19,io,-0.733");
        Anims.k(b.torso.roll, "0,io,0 2,out,0 3,exp,0 5,out,0 12,io,0 14,exp,0 19,io,0");
        Anims.k(b.torso.bend, "0,io,0 2,out,0.6981 3,exp,0.9599 5,out,1.2217 12,io,1.2566 14,exp,0.6109 19,io,0.5236");
        Anims.k(b.head.pitch, "0,io,0 2,out,-0.3491 3,exp,-0.5236 5,out,-0.8378 12,io,-0.8727 14,exp,-0.1745 19,io,-0.1396");
        Anims.k(b.head.yaw, "0,io,0 2,out,0 3,exp,0 5,out,0 12,io,0 14,exp,0.5236 19,io,0.4887");
        Anims.k(b.body.y, "0,io,0 2,out,-0.5 3,exp,0.05 5,out,0.2 12,io,0.2 14,exp,-0.3 19,io,-0.3");
    }

    static void a5(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 21;
        b.stopTick = 25;
        Anims.k(b.rightArm.pitch, "0,io,0 3,out,-1.3614 7,back,-3.1067 11,io,-3.4907 13,exp,-1.2566 21,io,-0.5236");
        Anims.k(b.rightArm.yaw, "0,io,0 3,out,-0.384 7,back,0 11,io,0 13,exp,0 21,io,0");
        Anims.k(b.rightArm.roll, "0,io,0 3,out,0 7,back,0.2793 11,io,0.3142 13,exp,0.2094 21,io,0.3142");
        Anims.k(b.rightArm.bend, "0,io,-0 3,out,-0.3491 7,back,-0.1396 11,io,-0.5236 13,exp,-0 21,io,-0.2618");
        Anims.k(b.leftArm.pitch, "0,io,0 3,out,-1.3614 7,back,-3.1067 11,io,-3.4907 13,exp,-1.2566 21,io,-0.5236");
        Anims.k(b.leftArm.yaw, "0,io,0 3,out,0.384 7,back,0 11,io,0 13,exp,0 21,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 3,out,0 7,back,-0.2793 11,io,-0.3142 13,exp,-0.2094 21,io,-0.3142");
        Anims.k(b.leftArm.bend, "0,io,-0 3,out,-0.3491 7,back,-0.1396 11,io,-0.5236 13,exp,-0 21,io,-0.2618");
        Anims.k(b.rightLeg.pitch, "0,io,0 3,out,-0.9599 7,back,-0.1745 11,io,0.5236 13,exp,0.7854 21,io,0.7854");
        Anims.k(b.rightLeg.yaw, "0,io,0 3,out,0 7,back,0 11,io,0 13,exp,0 21,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 3,out,0.2094 7,back,0.2793 11,io,0.2094 13,exp,0.1745 21,io,0.1745");
        Anims.k(b.rightLeg.bend, "0,io,0 3,out,1.0472 7,back,0 11,io,0.4363 13,exp,0.3491 21,io,0.3491");
        Anims.k(b.leftLeg.pitch, "0,io,0 3,out,0.6981 7,back,0.1745 11,io,-0.6981 13,exp,-1.0123 21,io,-1.0123");
        Anims.k(b.leftLeg.yaw, "0,io,0 3,out,0 7,back,0 11,io,0 13,exp,0 21,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 3,out,-0.2094 7,back,-0.2793 11,io,-0.2094 13,exp,-0.2094 21,io,-0.2094");
        Anims.k(b.leftLeg.bend, "0,io,0 3,out,0.5236 7,back,0 11,io,0.7854 13,exp,1.1345 21,io,1.1345");
        Anims.k(b.torso.pitch, "0,io,0 3,out,0 7,back,0 11,io,0 13,exp,0 21,io,0");
        Anims.k(b.torso.yaw, "0,io,0 3,out,0 7,back,0 11,io,0 13,exp,0 21,io,0");
        Anims.k(b.torso.roll, "0,io,0 3,out,0 7,back,0 11,io,0 13,exp,0 21,io,0");
        Anims.k(b.torso.bend, "0,io,0 3,out,0.7854 7,back,-0.1745 11,io,-0.5585 13,exp,1.0821 21,io,0.9599");
        Anims.k(b.head.pitch, "0,io,0 3,out,-0.5236 7,back,-0.4363 11,io,-0.5236 13,exp,-0.6109 21,io,-0.5236");
        Anims.k(b.head.yaw, "0,io,0 3,out,0 7,back,0 11,io,0 13,exp,0 21,io,0");
        Anims.k(b.body.y, "0,io,0 3,out,-0.3 7,back,0.05 11,io,0.1 13,exp,-0.4 21,io,-0.4");
    }

    static void a6(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 40;
        b.stopTick = 44;
        Anims.k(b.rightArm.pitch, "0,io,0 3,exp,-1.6755 6,exp,0.1745 9,exp,-1.6755 12,exp,0.1745 15,exp,-1.6755 18,exp,0.1745 21,exp,-1.6755 24,exp,0.1745 27,exp,-1.6755 30,io,0.8378 33,exp,-1.7104 40,io,-1.6406");
        Anims.k(b.rightArm.yaw, "0,io,0 3,exp,0 6,exp,0 9,exp,0 12,exp,0 15,exp,0 18,exp,0 21,exp,0 24,exp,0 27,exp,0 30,io,0 33,exp,0 40,io,0");
        Anims.k(b.rightArm.roll, "0,io,0 3,exp,0.1047 6,exp,0.384 9,exp,0.1047 12,exp,0.384 15,exp,0.1047 18,exp,0.384 21,exp,0.1047 24,exp,0.384 27,exp,0.1047 30,io,0.5236 33,exp,0.0698 40,io,0.1047");
        Anims.k(b.rightArm.bend, "0,io,-0 3,exp,-0 6,exp,-2.1817 9,exp,-0 12,exp,-2.1817 15,exp,-0 18,exp,-2.1817 21,exp,-0 24,exp,-2.1817 27,exp,-0 30,io,-2.0071 33,exp,-0 40,io,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 3,exp,0.1745 6,exp,-1.6755 9,exp,0.1745 12,exp,-1.6755 15,exp,0.1745 18,exp,-1.6755 21,exp,0.1745 24,exp,-1.6755 27,exp,0.1745 30,io,-1.6057 33,exp,0.8378 40,io,0.7854");
        Anims.k(b.leftArm.yaw, "0,io,0 3,exp,0 6,exp,0 9,exp,0 12,exp,0 15,exp,0 18,exp,0 21,exp,0 24,exp,0 27,exp,0 30,io,0 33,exp,0 40,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 3,exp,-0.384 6,exp,-0.1047 9,exp,-0.384 12,exp,-0.1047 15,exp,-0.384 18,exp,-0.1047 21,exp,-0.384 24,exp,-0.1047 27,exp,-0.384 30,io,-0.1396 33,exp,-0.5236 40,io,-0.5236");
        Anims.k(b.leftArm.bend, "0,io,-0 3,exp,-2.1817 6,exp,-0 9,exp,-2.1817 12,exp,-0 15,exp,-2.1817 18,exp,-0 21,exp,-2.1817 24,exp,-0 27,exp,-2.1817 30,io,-0.1745 33,exp,-1.4835 40,io,-1.4835");
        Anims.k(b.rightLeg.pitch, "0,io,0 3,exp,-0.5585 6,exp,-0.5585 9,exp,-0.5585 12,exp,-0.5585 15,exp,-0.5585 18,exp,-0.5585 21,exp,-0.5585 24,exp,-0.5585 27,exp,-0.5585 30,io,0.5236 33,exp,0.8378 40,io,0.8378");
        Anims.k(b.rightLeg.yaw, "0,io,0 3,exp,0 6,exp,0 9,exp,0 12,exp,0 15,exp,0 18,exp,0 21,exp,0 24,exp,0 27,exp,0 30,io,0 33,exp,0 40,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 3,exp,0.1745 6,exp,0.1745 9,exp,0.1745 12,exp,0.1745 15,exp,0.1745 18,exp,0.1745 21,exp,0.1745 24,exp,0.1745 27,exp,0.1745 30,io,0.1745 33,exp,0.1745 40,io,0.1745");
        Anims.k(b.rightLeg.bend, "0,io,0 3,exp,0.6283 6,exp,0.6283 9,exp,0.6283 12,exp,0.6283 15,exp,0.6283 18,exp,0.6283 21,exp,0.6283 24,exp,0.6283 27,exp,0.6283 30,io,0.3491 33,exp,0.2094 40,io,0.2094");
        Anims.k(b.leftLeg.pitch, "0,io,0 3,exp,0.5236 6,exp,0.5236 9,exp,0.5236 12,exp,0.5236 15,exp,0.5236 18,exp,0.5236 21,exp,0.5236 24,exp,0.5236 27,exp,0.5236 30,io,-0.8378 33,exp,-1.0472 40,io,-1.0472");
        Anims.k(b.leftLeg.yaw, "0,io,0 3,exp,0 6,exp,0 9,exp,0 12,exp,0 15,exp,0 18,exp,0 21,exp,0 24,exp,0 27,exp,0 30,io,0 33,exp,0 40,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 3,exp,-0.1745 6,exp,-0.1745 9,exp,-0.1745 12,exp,-0.1745 15,exp,-0.1745 18,exp,-0.1745 21,exp,-0.1745 24,exp,-0.1745 27,exp,-0.1745 30,io,-0.1745 33,exp,-0.1745 40,io,-0.1745");
        Anims.k(b.leftLeg.bend, "0,io,0 3,exp,0.4363 6,exp,0.4363 9,exp,0.4363 12,exp,0.4363 15,exp,0.4363 18,exp,0.4363 21,exp,0.4363 24,exp,0.4363 27,exp,0.4363 30,io,0.9599 33,exp,1.1345 40,io,1.1345");
        Anims.k(b.torso.pitch, "0,io,0 3,exp,0 6,exp,0 9,exp,0 12,exp,0 15,exp,0 18,exp,0 21,exp,0 24,exp,0 27,exp,0 30,io,0 33,exp,0 40,io,0");
        Anims.k(b.torso.yaw, "0,io,0 3,exp,-0.5934 6,exp,0.5934 9,exp,-0.5934 12,exp,0.5934 15,exp,-0.5934 18,exp,0.5934 21,exp,-0.5934 24,exp,0.5934 27,exp,-0.5934 30,io,1.0123 33,exp,-0.9599 40,io,-0.9076");
        Anims.k(b.torso.roll, "0,io,0 3,exp,0 6,exp,0 9,exp,0 12,exp,0 15,exp,0 18,exp,0 21,exp,0 24,exp,0 27,exp,0 30,io,0 33,exp,0 40,io,0");
        Anims.k(b.torso.bend, "0,io,0 3,exp,0.384 6,exp,0.384 9,exp,0.384 12,exp,0.384 15,exp,0.384 18,exp,0.384 21,exp,0.384 24,exp,0.384 27,exp,0.384 30,io,0.1745 33,exp,0.6981 40,io,0.6283");
        Anims.k(b.head.pitch, "0,io,0 3,exp,-0.1396 6,exp,-0.1396 9,exp,-0.1396 12,exp,-0.1396 15,exp,-0.1396 18,exp,-0.1396 21,exp,-0.1396 24,exp,-0.1396 27,exp,-0.1396 30,io,-0.1047 33,exp,-0.2094 40,io,-0.1745");
        Anims.k(b.head.yaw, "0,io,0 3,exp,0.2443 6,exp,-0.2443 9,exp,0.2443 12,exp,-0.2443 15,exp,0.2443 18,exp,-0.2443 21,exp,0.2443 24,exp,-0.2443 27,exp,0.2443 30,io,-0.5236 33,exp,0.5934 40,io,0.5585");
        Anims.k(b.body.y, "0,io,0 3,exp,-0.2 6,exp,-0.2 9,exp,-0.2 12,exp,-0.2 15,exp,-0.2 18,exp,-0.2 21,exp,-0.2 24,exp,-0.2 27,exp,-0.2 30,io,-0.38 33,exp,-0.34 40,io,-0.34");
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
