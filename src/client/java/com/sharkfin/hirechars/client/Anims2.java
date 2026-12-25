package com.sharkfin.hirechars.client;

import dev.kosmx.playerAnim.core.data.KeyframeAnimation;

/** tools/anim.py から作成。直接は編集しない (Anims の続き) */
final class Anims2 {

    static void a12(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 11;
        b.stopTick = 15;
        Anims.k(b.rightArm.pitch, "0,io,0 2,out,1.0472 7,exp,1.1345 11,out,-1.9199");
        Anims.k(b.rightArm.yaw, "0,io,0 2,out,0 7,exp,0 11,out,-1.0472");
        Anims.k(b.rightArm.roll, "0,io,0 2,out,0.4363 7,exp,0.5236 11,out,0.5236");
        Anims.k(b.rightArm.bend, "0,io,-0 2,out,-0.1745 7,exp,-0.1745 11,out,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 2,out,-0.9599 7,exp,-0.9599 11,out,0.6981");
        Anims.k(b.leftArm.yaw, "0,io,0 2,out,0.7854 7,exp,0.7854 11,out,0");
        Anims.k(b.leftArm.roll, "0,io,0 2,out,0 7,exp,0 11,out,-0.6109");
        Anims.k(b.leftArm.bend, "0,io,-0 2,out,-1.9199 7,exp,-1.9199 11,out,-0.5236");
        Anims.k(b.rightLeg.pitch, "0,io,0 2,out,-1.3963 7,exp,-1.3963 11,out,-0.7854");
        Anims.k(b.rightLeg.yaw, "0,io,0 2,out,0 7,exp,0 11,out,0");
        Anims.k(b.rightLeg.roll, "0,io,0 2,out,0.1047 7,exp,0.1047 11,out,0.1396");
        Anims.k(b.rightLeg.bend, "0,io,0 2,out,1.9199 7,exp,1.9199 11,out,0.9599");
        Anims.k(b.leftLeg.pitch, "0,io,0 2,out,0.9599 7,exp,1.0472 11,out,0.6109");
        Anims.k(b.leftLeg.yaw, "0,io,0 2,out,0 7,exp,0 11,out,0");
        Anims.k(b.leftLeg.roll, "0,io,0 2,out,-0.1047 7,exp,-0.1047 11,out,-0.1396");
        Anims.k(b.leftLeg.bend, "0,io,0 2,out,0.6981 7,exp,0.6981 11,out,0.4363");
        Anims.k(b.torso.pitch, "0,io,0 2,out,0 7,exp,0 11,out,0");
        Anims.k(b.torso.yaw, "0,io,0 2,out,0.5236 7,exp,0.6109 11,out,-0.9599");
        Anims.k(b.torso.roll, "0,io,0 2,out,0 7,exp,0 11,out,0");
        Anims.k(b.torso.bend, "0,io,0 2,out,0.7854 7,exp,0.8727 11,out,0.3491");
        Anims.k(b.head.pitch, "0,io,0 2,out,-0.5236 7,exp,-0.5236 11,out,0");
        Anims.k(b.head.yaw, "0,io,0 2,out,0 7,exp,0 11,out,0");
        Anims.k(b.body.y, "0,io,0 2,out,-0.6 7,exp,-0.6 11,out,-0.25");
    }

    static void a13(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 18;
        b.stopTick = 22;
        Anims.k(b.rightArm.pitch, "0,io,0 3,back,-1.3963 6,out,-1.8326 9,out,-1.2217 13,back,-1.6581 18,io,0.2618");
        Anims.k(b.rightArm.yaw, "0,io,0 3,back,-0.6981 6,out,-0.7854 9,out,-0.5236 13,back,-0.733 18,io,0");
        Anims.k(b.rightArm.roll, "0,io,0 3,back,0 6,out,0 9,out,0 13,back,0 18,io,1.309");
        Anims.k(b.rightArm.bend, "0,io,-0 3,back,-1.7453 6,out,-1.9199 9,out,-1.309 13,back,-2.0071 18,io,-0.1745");
        Anims.k(b.leftArm.pitch, "0,io,0 3,back,-1.6581 6,out,-1.2217 9,out,-1.8326 13,back,-1.6581 18,io,0.2618");
        Anims.k(b.leftArm.yaw, "0,io,0 3,back,0.6981 6,out,0.6109 9,out,0.7854 13,back,0.733 18,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 3,back,0 6,out,0 9,out,0 13,back,0 18,io,-1.309");
        Anims.k(b.leftArm.bend, "0,io,-0 3,back,-1.6581 6,out,-1.3963 9,out,-1.9199 13,back,-2.0071 18,io,-0.1745");
        Anims.k(b.rightLeg.pitch, "0,io,0 3,back,-0.2094 6,out,-0.2094 9,out,-0.2094 13,back,-0.2094 18,io,-0.1396");
        Anims.k(b.rightLeg.yaw, "0,io,0 3,back,0 6,out,0 9,out,0 13,back,0 18,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 3,back,0.2094 6,out,0.2094 9,out,0.2094 13,back,0.2094 18,io,0.2793");
        Anims.k(b.rightLeg.bend, "0,io,0 3,back,0.3491 6,out,0.3491 9,out,0.3491 13,back,0.3491 18,io,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 3,back,-0.2094 6,out,-0.2094 9,out,-0.2094 13,back,-0.2094 18,io,-0.1396");
        Anims.k(b.leftLeg.yaw, "0,io,0 3,back,0 6,out,0 9,out,0 13,back,0 18,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 3,back,-0.2094 6,out,-0.2094 9,out,-0.2094 13,back,-0.2094 18,io,-0.2793");
        Anims.k(b.leftLeg.bend, "0,io,0 3,back,0.3491 6,out,0.3491 9,out,0.3491 13,back,0.3491 18,io,0");
        Anims.k(b.torso.pitch, "0,io,0 3,back,0 6,out,0 9,out,0 13,back,0 18,io,0");
        Anims.k(b.torso.yaw, "0,io,0 3,back,0 6,out,0 9,out,0 13,back,0 18,io,0");
        Anims.k(b.torso.roll, "0,io,0 3,back,0 6,out,0 9,out,0 13,back,0 18,io,0");
        Anims.k(b.torso.bend, "0,io,0 3,back,0 6,out,0 9,out,0 13,back,0.1745 18,io,-0.1745");
        Anims.k(b.head.pitch, "0,io,0 3,back,0.2094 6,out,0.2094 9,out,0.2094 13,back,0.2094 18,io,0");
        Anims.k(b.head.yaw, "0,io,0 3,back,0 6,out,0 9,out,0 13,back,0 18,io,0");
        Anims.k(b.body.y, "0,io,0 3,back,-0.1 6,out,-0.1 9,out,-0.1 13,back,-0.1 18,io,0");
    }

    static void a14(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 22;
        b.stopTick = 26;
        Anims.k(b.rightArm.pitch, "0,io,0 4,back,-1.6057 9,io,-1.7104 14,io,-1.5359 22,io,-1.6057");
        Anims.k(b.rightArm.yaw, "0,io,0 4,back,-0.0873 9,io,-0.0349 14,io,-0.1396 22,io,-0.0873");
        Anims.k(b.rightArm.roll, "0,io,0 4,back,0 9,io,0.1047 14,io,-0.1047 22,io,0");
        Anims.k(b.rightArm.bend, "0,io,-0 4,back,-0 9,io,-0.2094 14,io,-0 22,io,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 4,back,-0.7854 9,io,-0.7854 14,io,-0.7854 22,io,-0.7854");
        Anims.k(b.leftArm.yaw, "0,io,0 4,back,0.7854 9,io,0.7854 14,io,0.7854 22,io,0.7854");
        Anims.k(b.leftArm.roll, "0,io,0 4,back,0 9,io,0 14,io,0 22,io,0");
        Anims.k(b.leftArm.bend, "0,io,-0 4,back,-1.6581 9,io,-1.6581 14,io,-1.6581 22,io,-1.6581");
        Anims.k(b.rightLeg.pitch, "0,io,0 4,back,-0.6109 9,io,-0.6109 14,io,-0.6109 22,io,-0.6109");
        Anims.k(b.rightLeg.yaw, "0,io,0 4,back,0 9,io,0 14,io,0 22,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 4,back,0.1396 9,io,0.1396 14,io,0.1396 22,io,0.1396");
        Anims.k(b.rightLeg.bend, "0,io,0 4,back,0.6981 9,io,0.6981 14,io,0.6981 22,io,0.6981");
        Anims.k(b.leftLeg.pitch, "0,io,0 4,back,0.4363 9,io,0.4363 14,io,0.4363 22,io,0.4363");
        Anims.k(b.leftLeg.yaw, "0,io,0 4,back,0 9,io,0 14,io,0 22,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 4,back,-0.1396 9,io,-0.1396 14,io,-0.1396 22,io,-0.1396");
        Anims.k(b.leftLeg.bend, "0,io,0 4,back,0.2618 9,io,0.2618 14,io,0.2618 22,io,0.2618");
        Anims.k(b.torso.pitch, "0,io,0 4,back,0 9,io,0 14,io,0 22,io,0");
        Anims.k(b.torso.yaw, "0,io,0 4,back,-0.5236 9,io,-0.576 14,io,-0.4887 22,io,-0.5236");
        Anims.k(b.torso.roll, "0,io,0 4,back,0 9,io,0.0524 14,io,-0.0524 22,io,0");
        Anims.k(b.torso.bend, "0,io,0 4,back,0.0873 9,io,0.3142 14,io,0.0349 22,io,0.1396");
        Anims.k(b.head.pitch, "0,io,0 4,back,0 9,io,0.2443 14,io,-0.0873 22,io,0");
        Anims.k(b.head.yaw, "0,io,0 4,back,0 9,io,0 14,io,0 22,io,0");
        Anims.k(b.body.y, "0,io,0 4,back,-0.12 9,io,-0.18 14,io,-0.12 22,io,-0.12");
    }

    static void a15(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 48;
        b.stopTick = 52;
        Anims.k(b.rightArm.pitch, "0,io,0 3,exp,-0.3491 6,exp,-2.618 9,exp,-0.3491 12,exp,-2.618 15,exp,-0.3491 18,exp,-2.618 21,exp,-0.3491 24,exp,-2.618 27,exp,-0.3491 30,exp,-2.618 33,exp,-0.3491 36,exp,-2.618 40,out,-1.0472 43,back,0.3491 48,io,0.3491");
        Anims.k(b.rightArm.yaw, "0,io,0 3,exp,0.9599 6,exp,-0.9599 9,exp,0.9599 12,exp,-0.9599 15,exp,0.9599 18,exp,-0.9599 21,exp,0.9599 24,exp,-0.9599 27,exp,0.9599 30,exp,-0.9599 33,exp,0.9599 36,exp,-0.9599 40,out,1.2217 43,back,0 48,io,0");
        Anims.k(b.rightArm.roll, "0,io,0 3,exp,0.6109 6,exp,0.1745 9,exp,0.6109 12,exp,0.1745 15,exp,0.6109 18,exp,0.1745 21,exp,0.6109 24,exp,0.1745 27,exp,0.6109 30,exp,0.1745 33,exp,0.6109 36,exp,0.1745 40,out,0.3491 43,back,1.6581 48,io,1.5708");
        Anims.k(b.rightArm.bend, "0,io,-0 3,exp,-0.6981 6,exp,-0.1745 9,exp,-0.6981 12,exp,-0.1745 15,exp,-0.6981 18,exp,-0.1745 21,exp,-0.6981 24,exp,-0.1745 27,exp,-0.6981 30,exp,-0.1745 33,exp,-0.6981 36,exp,-0.1745 40,out,-1.9199 43,back,-0 48,io,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 3,exp,-2.618 6,exp,-0.3491 9,exp,-2.618 12,exp,-0.3491 15,exp,-2.618 18,exp,-0.3491 21,exp,-2.618 24,exp,-0.3491 27,exp,-2.618 30,exp,-0.3491 33,exp,-2.618 36,exp,-0.3491 40,out,-1.0472 43,back,0.3491 48,io,0.3491");
        Anims.k(b.leftArm.yaw, "0,io,0 3,exp,0.9599 6,exp,-0.9599 9,exp,0.9599 12,exp,-0.9599 15,exp,0.9599 18,exp,-0.9599 21,exp,0.9599 24,exp,-0.9599 27,exp,0.9599 30,exp,-0.9599 33,exp,0.9599 36,exp,-0.9599 40,out,-1.2217 43,back,0 48,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 3,exp,-0.1745 6,exp,-0.6109 9,exp,-0.1745 12,exp,-0.6109 15,exp,-0.1745 18,exp,-0.6109 21,exp,-0.1745 24,exp,-0.6109 27,exp,-0.1745 30,exp,-0.6109 33,exp,-0.1745 36,exp,-0.6109 40,out,-0.3491 43,back,-1.6581 48,io,-1.5708");
        Anims.k(b.leftArm.bend, "0,io,-0 3,exp,-0.1745 6,exp,-0.6981 9,exp,-0.1745 12,exp,-0.6981 15,exp,-0.1745 18,exp,-0.6981 21,exp,-0.1745 24,exp,-0.6981 27,exp,-0.1745 30,exp,-0.6981 33,exp,-0.1745 36,exp,-0.6981 40,out,-1.9199 43,back,-0 48,io,-0");
        Anims.k(b.rightLeg.pitch, "0,io,0 3,exp,0.5236 6,exp,-0.9599 9,exp,0.5236 12,exp,-0.9599 15,exp,0.5236 18,exp,-0.9599 21,exp,0.5236 24,exp,-0.9599 27,exp,0.5236 30,exp,-0.9599 33,exp,0.5236 36,exp,-0.9599 40,out,-0.9599 43,back,-0.3491 48,io,-0.2618");
        Anims.k(b.rightLeg.yaw, "0,io,0 3,exp,0 6,exp,0 9,exp,0 12,exp,0 15,exp,0 18,exp,0 21,exp,0 24,exp,0 27,exp,0 30,exp,0 33,exp,0 36,exp,0 40,out,0 43,back,0 48,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 3,exp,0.1396 6,exp,0.1396 9,exp,0.1396 12,exp,0.1396 15,exp,0.1396 18,exp,0.1396 21,exp,0.1396 24,exp,0.1396 27,exp,0.1396 30,exp,0.1396 33,exp,0.1396 36,exp,0.1396 40,out,0.2443 43,back,0.3491 48,io,0.3142");
        Anims.k(b.rightLeg.bend, "0,io,0 3,exp,0.4363 6,exp,1.0472 9,exp,0.4363 12,exp,1.0472 15,exp,0.4363 18,exp,1.0472 21,exp,0.4363 24,exp,1.0472 27,exp,0.4363 30,exp,1.0472 33,exp,0.4363 36,exp,1.0472 40,out,1.3963 43,back,0.3491 48,io,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 3,exp,-0.9599 6,exp,0.5236 9,exp,-0.9599 12,exp,0.5236 15,exp,-0.9599 18,exp,0.5236 21,exp,-0.9599 24,exp,0.5236 27,exp,-0.9599 30,exp,0.5236 33,exp,-0.9599 36,exp,0.5236 40,out,-0.9599 43,back,-0.3491 48,io,-0.2618");
        Anims.k(b.leftLeg.yaw, "0,io,0 3,exp,0 6,exp,0 9,exp,0 12,exp,0 15,exp,0 18,exp,0 21,exp,0 24,exp,0 27,exp,0 30,exp,0 33,exp,0 36,exp,0 40,out,0 43,back,0 48,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 3,exp,-0.1396 6,exp,-0.1396 9,exp,-0.1396 12,exp,-0.1396 15,exp,-0.1396 18,exp,-0.1396 21,exp,-0.1396 24,exp,-0.1396 27,exp,-0.1396 30,exp,-0.1396 33,exp,-0.1396 36,exp,-0.1396 40,out,-0.2443 43,back,-0.3491 48,io,-0.3142");
        Anims.k(b.leftLeg.bend, "0,io,0 3,exp,1.0472 6,exp,0.4363 9,exp,1.0472 12,exp,0.4363 15,exp,1.0472 18,exp,0.4363 21,exp,1.0472 24,exp,0.4363 27,exp,1.0472 30,exp,0.4363 33,exp,1.0472 36,exp,0.4363 40,out,1.3963 43,back,0.3491 48,io,0");
        Anims.k(b.torso.pitch, "0,io,0 3,exp,0 6,exp,0 9,exp,0 12,exp,0 15,exp,0 18,exp,0 21,exp,0 24,exp,0 27,exp,0 30,exp,0 33,exp,0 36,exp,0 40,out,0 43,back,0 48,io,0");
        Anims.k(b.torso.yaw, "0,io,0 3,exp,0.7854 6,exp,-0.7854 9,exp,0.7854 12,exp,-0.7854 15,exp,0.7854 18,exp,-0.7854 21,exp,0.7854 24,exp,-0.7854 27,exp,0.7854 30,exp,-0.7854 33,exp,0.7854 36,exp,-0.7854 40,out,0 43,back,0 48,io,0");
        Anims.k(b.torso.roll, "0,io,0 3,exp,0 6,exp,0 9,exp,0 12,exp,0 15,exp,0 18,exp,0 21,exp,0 24,exp,0 27,exp,0 30,exp,0 33,exp,0 36,exp,0 40,out,0 43,back,0 48,io,0");
        Anims.k(b.torso.bend, "0,io,0 3,exp,0.2094 6,exp,0.5236 9,exp,0.2094 12,exp,0.5236 15,exp,0.2094 18,exp,0.5236 21,exp,0.2094 24,exp,0.5236 27,exp,0.2094 30,exp,0.5236 33,exp,0.2094 36,exp,0.5236 40,out,0.6981 43,back,-0.2618 48,io,-0.2094");
        Anims.k(b.head.pitch, "0,io,0 3,exp,0 6,exp,0 9,exp,0 12,exp,0 15,exp,0 18,exp,0 21,exp,0 24,exp,0 27,exp,0 30,exp,0 33,exp,0 36,exp,0 40,out,0 43,back,-0.2094 48,io,-0.1745");
        Anims.k(b.head.yaw, "0,io,0 3,exp,0 6,exp,0 9,exp,0 12,exp,0 15,exp,0 18,exp,0 21,exp,0 24,exp,0 27,exp,0 30,exp,0 33,exp,0 36,exp,0 40,out,0 43,back,0 48,io,0");
        Anims.k(b.body.y, "0,io,0 3,exp,-0.3 6,exp,-0.3 9,exp,-0.3 12,exp,-0.3 15,exp,-0.3 18,exp,-0.3 21,exp,-0.3 24,exp,-0.3 27,exp,-0.3 30,exp,-0.3 33,exp,-0.3 36,exp,-0.3 40,out,-0.5 43,back,0 48,io,0");
        Anims.k(b.body.yaw, "0,io,0 3,exp,0 6,exp,0 9,exp,0 12,exp,0 15,exp,6.2832 18,exp,6.2832 21,exp,6.2832 24,exp,6.2832 27,exp,12.5664 30,exp,12.5664 33,exp,12.5664 36,exp,12.5664 40,out,18.8496 43,back,18.8496 48,io,18.8496");
    }

    static void a16(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 12;
        b.stopTick = 16;
        Anims.k(b.rightArm.pitch, "0,io,0 3,back,-0.7854 8,io,-0.7854 12,io,-0.7854");
        Anims.k(b.rightArm.yaw, "0,io,0 3,back,-0.3491 8,io,-0.3491 12,io,-0.3491");
        Anims.k(b.rightArm.roll, "0,io,0 3,back,0.2618 8,io,0.2618 12,io,0.2618");
        Anims.k(b.rightArm.bend, "0,io,-0 3,back,-2.0071 8,io,-2.0071 12,io,-2.0071");
        Anims.k(b.leftArm.pitch, "0,io,0 3,back,-1.1345 8,io,-1.1345 12,io,-1.1345");
        Anims.k(b.leftArm.yaw, "0,io,0 3,back,0.5236 8,io,0.5236 12,io,0.5236");
        Anims.k(b.leftArm.roll, "0,io,0 3,back,-0.1745 8,io,-0.1745 12,io,-0.1745");
        Anims.k(b.leftArm.bend, "0,io,-0 3,back,-1.7453 8,io,-1.7453 12,io,-1.7453");
        Anims.k(b.rightLeg.pitch, "0,io,0 3,back,-0.5236 8,io,-0.5236 12,io,-0.5236");
        Anims.k(b.rightLeg.yaw, "0,io,0 3,back,0 8,io,0 12,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 3,back,0.1745 8,io,0.1745 12,io,0.1745");
        Anims.k(b.rightLeg.bend, "0,io,0 3,back,0.6981 8,io,0.6981 12,io,0.6981");
        Anims.k(b.leftLeg.pitch, "0,io,0 3,back,0.4363 8,io,0.4363 12,io,0.4363");
        Anims.k(b.leftLeg.yaw, "0,io,0 3,back,0 8,io,0 12,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 3,back,-0.1745 8,io,-0.1745 12,io,-0.1745");
        Anims.k(b.leftLeg.bend, "0,io,0 3,back,0.5236 8,io,0.5236 12,io,0.5236");
        Anims.k(b.torso.pitch, "0,io,0 3,back,0 8,io,0 12,io,0");
        Anims.k(b.torso.yaw, "0,io,0 3,back,0.6109 8,io,0.5236 12,io,0.6109");
        Anims.k(b.torso.roll, "0,io,0 3,back,0 8,io,0 12,io,0");
        Anims.k(b.torso.bend, "0,io,0 3,back,0.2618 8,io,0.3142 12,io,0.2618");
        Anims.k(b.body.y, "0,io,0 3,back,-0.18 8,io,-0.18 12,io,-0.18");
    }

    static void a17(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 32;
        b.stopTick = 36;
        Anims.k(b.rightArm.pitch, "0,io,0 4,out,-1.8326 7,io,-1.8326 8,lin,-1.9548 9,lin,-1.4661 10,lin,-1.9548 11,lin,-1.4661 12,lin,-1.9548 15,exp,-3.1067 18,out,-1.5708 20,back,-1.6755 32,io,-1.6406");
        Anims.k(b.rightArm.yaw, "0,io,0 4,out,-0.5585 7,io,-0.5585 8,lin,-0.5585 9,lin,-0.5585 10,lin,-0.5585 11,lin,-0.5585 12,lin,-0.5585 15,exp,0 18,out,0.0698 20,back,0.1047 32,io,0.1047");
        Anims.k(b.rightArm.roll, "0,io,0 4,out,0 7,io,0 8,lin,0 9,lin,0 10,lin,0 11,lin,0 12,lin,0 15,exp,0.4887 18,out,0.2094 20,back,0.1745 32,io,0.1745");
        Anims.k(b.rightArm.bend, "0,io,-0 4,out,-2.2689 7,io,-2.2689 8,lin,-2.234 9,lin,-2.234 10,lin,-2.234 11,lin,-2.234 12,lin,-2.234 15,exp,-0.4363 18,out,-0 20,back,-0 32,io,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 4,out,0.4363 7,io,0.4363 8,lin,0.4363 9,lin,-0.1745 10,lin,0.4363 11,lin,-0.1745 12,lin,0.4363 15,exp,0.6109 18,out,0.5236 20,back,0.6632 32,io,0.6632");
        Anims.k(b.leftArm.yaw, "0,io,0 4,out,0 7,io,0 8,lin,0 9,lin,0 10,lin,0 11,lin,0 12,lin,0 15,exp,0 18,out,0 20,back,0.3491 32,io,0.3491");
        Anims.k(b.leftArm.roll, "0,io,0 4,out,-0.6109 7,io,-0.6632 8,lin,-0.5236 9,lin,-1.309 10,lin,-0.5236 11,lin,-1.309 12,lin,-0.5236 15,exp,-0.9599 18,out,-0.733 20,back,-0.3142 32,io,-0.3142");
        Anims.k(b.leftArm.bend, "0,io,-0 4,out,-0.5236 7,io,-0.5236 8,lin,-1.6581 9,lin,-0.2618 10,lin,-1.6581 11,lin,-0.2618 12,lin,-1.6581 15,exp,-0.1745 18,out,-0.3491 20,back,-1.8326 32,io,-1.8326");
        Anims.k(b.rightLeg.pitch, "0,io,0 4,out,-0.4887 7,io,-0.4887 8,lin,-0.3142 9,lin,-0.3142 10,lin,-0.3142 11,lin,-0.3142 12,lin,-0.3142 15,exp,-0.6109 18,out,-0.1047 20,back,-0.0698 32,io,-0.0698");
        Anims.k(b.rightLeg.yaw, "0,io,0 4,out,0 7,io,0 8,lin,0 9,lin,0 10,lin,0 11,lin,0 12,lin,0 15,exp,0 18,out,0 20,back,0 32,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 4,out,0.2094 7,io,0.2094 8,lin,0.2443 9,lin,0.2443 10,lin,0.2443 11,lin,0.2443 12,lin,0.2443 15,exp,0.1396 18,out,0.3142 20,back,0.3491 32,io,0.3491");
        Anims.k(b.rightLeg.bend, "0,io,0 4,out,0.7854 7,io,0.7854 8,lin,0.3491 9,lin,0.6632 10,lin,0.3491 11,lin,0.6632 12,lin,0.3491 15,exp,1.2217 18,out,0 20,back,0 32,io,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 4,out,0.384 7,io,0.384 8,lin,0.2443 9,lin,0.2443 10,lin,0.2443 11,lin,0.2443 12,lin,0.2443 15,exp,0.1396 18,out,0.2094 20,back,0.2443 32,io,0.2443");
        Anims.k(b.leftLeg.yaw, "0,io,0 4,out,0 7,io,0 8,lin,0 9,lin,0 10,lin,0 11,lin,0 12,lin,0 15,exp,0 18,out,0 20,back,0 32,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 4,out,-0.2094 7,io,-0.2094 8,lin,-0.2443 9,lin,-0.2443 10,lin,-0.2443 11,lin,-0.2443 12,lin,-0.2443 15,exp,-0.1745 18,out,-0.3491 20,back,-0.384 32,io,-0.384");
        Anims.k(b.leftLeg.bend, "0,io,0 4,out,0.4363 7,io,0.4363 8,lin,0.5585 9,lin,0.2443 10,lin,0.5585 11,lin,0.2443 12,lin,0.5585 15,exp,0 18,out,0.1745 20,back,0.2094 32,io,0.2094");
        Anims.k(b.torso.pitch, "0,io,0 4,out,0 7,io,0 8,lin,0 9,lin,0 10,lin,0 11,lin,0 12,lin,0 15,exp,0 18,out,0 20,back,0 32,io,0");
        Anims.k(b.torso.yaw, "0,io,0 4,out,0.4887 7,io,0.5236 8,lin,-0.3142 9,lin,0.384 10,lin,-0.1396 11,lin,0.4887 12,lin,-0.4189 15,exp,0 18,out,-0.9076 20,back,-1.0123 32,io,-0.9774");
        Anims.k(b.torso.roll, "0,io,0 4,out,0 7,io,0 8,lin,0.2094 9,lin,-0.2443 10,lin,0.1047 11,lin,-0.3142 12,lin,0.2793 15,exp,0 18,out,0 20,back,0.0698 32,io,0.0698");
        Anims.k(b.torso.bend, "0,io,0 4,out,0.4887 7,io,0.5236 8,lin,0.1047 9,lin,0.384 10,lin,0.1047 11,lin,0.384 12,lin,0.1047 15,exp,-0.3142 18,out,0.1047 20,back,-0.1047 32,io,-0.0873");
        Anims.k(b.head.pitch, "0,io,0 4,out,0.5585 7,io,0.5934 8,lin,0.2618 9,lin,-0.1745 10,lin,0.4887 11,lin,0.0873 12,lin,-0.3142 15,exp,-0.4189 18,out,0.1396 20,back,-0.1047 32,io,-0.1745");
        Anims.k(b.head.yaw, "0,io,0 4,out,-0.1396 7,io,-0.1396 8,lin,-0.6109 9,lin,0.5236 10,lin,-0.2618 11,lin,0.733 12,lin,-0.6981 15,exp,0 18,out,0.8378 20,back,0.9774 32,io,0.9076");
        Anims.k(b.body.y, "0,io,0 4,out,-0.3 7,io,-0.32 8,lin,-0.1 9,lin,-0.22 10,lin,-0.1 11,lin,-0.22 12,lin,-0.1 15,exp,0.35 18,out,-0.08 20,back,-0.08 32,io,-0.08");
        Anims.k(b.body.yaw, "0,io,0 4,out,0 7,io,0 8,lin,0 9,lin,0 10,lin,0 11,lin,0 12,lin,0 15,exp,3.1416 18,out,6.2832 20,back,6.2832 32,io,6.2832");
    }

    static void a18(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 22;
        b.stopTick = 26;
        Anims.k(b.rightArm.pitch, "0,io,0 2,lin,-1.1345 4,lin,-1.3963 6,lin,-1.1345 8,lin,-1.3963 10,lin,-1.1345 13,back,-1.6057 22,io,-1.6581");
        Anims.k(b.rightArm.yaw, "0,io,0 2,lin,-0.3142 4,lin,-0.3142 6,lin,-0.3142 8,lin,-0.3142 10,lin,-0.3142 13,back,-0.1396 22,io,-0.1396");
        Anims.k(b.rightArm.roll, "0,io,0 2,lin,0 4,lin,0 6,lin,0 8,lin,0 10,lin,0 13,back,0 22,io,0");
        Anims.k(b.rightArm.bend, "0,io,-0 2,lin,-1.2217 4,lin,-1.2217 6,lin,-1.2217 8,lin,-1.2217 10,lin,-1.2217 13,back,-0 22,io,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 2,lin,-1.3963 4,lin,-1.1345 6,lin,-1.3963 8,lin,-1.1345 10,lin,-1.3963 13,back,0.2618 22,io,0.2618");
        Anims.k(b.leftArm.yaw, "0,io,0 2,lin,0.3142 4,lin,0.3142 6,lin,0.3142 8,lin,0.3142 10,lin,0.3142 13,back,0 22,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 2,lin,0 4,lin,0 6,lin,0 8,lin,0 10,lin,0 13,back,-0.6109 22,io,-0.6109");
        Anims.k(b.leftArm.bend, "0,io,-0 2,lin,-1.2217 4,lin,-1.2217 6,lin,-1.2217 8,lin,-1.2217 10,lin,-1.2217 13,back,-1.7453 22,io,-1.7453");
        Anims.k(b.rightLeg.pitch, "0,io,0 2,lin,-0.1745 4,lin,-0.1745 6,lin,-0.1745 8,lin,-0.1745 10,lin,-0.1745 13,back,-0.4363 22,io,-0.4363");
        Anims.k(b.rightLeg.yaw, "0,io,0 2,lin,0 4,lin,0 6,lin,0 8,lin,0 10,lin,0 13,back,0 22,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 2,lin,0.1396 4,lin,0.1396 6,lin,0.1396 8,lin,0.1396 10,lin,0.1396 13,back,0.1745 22,io,0.1745");
        Anims.k(b.rightLeg.bend, "0,io,0 2,lin,0 4,lin,0 6,lin,0 8,lin,0 10,lin,0 13,back,0.3491 22,io,0.3491");
        Anims.k(b.leftLeg.pitch, "0,io,0 2,lin,0.1745 4,lin,0.1745 6,lin,0.1745 8,lin,0.1745 10,lin,0.1745 13,back,0.3491 22,io,0.3491");
        Anims.k(b.leftLeg.yaw, "0,io,0 2,lin,0 4,lin,0 6,lin,0 8,lin,0 10,lin,0 13,back,0 22,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 2,lin,-0.1396 4,lin,-0.1396 6,lin,-0.1396 8,lin,-0.1396 10,lin,-0.1396 13,back,-0.1745 22,io,-0.1745");
        Anims.k(b.leftLeg.bend, "0,io,0 2,lin,0 4,lin,0 6,lin,0 8,lin,0 10,lin,0 13,back,0 22,io,0");
        Anims.k(b.torso.pitch, "0,io,0 2,lin,0 4,lin,0 6,lin,0 8,lin,0 10,lin,0 13,back,0 22,io,0");
        Anims.k(b.torso.yaw, "0,io,0 2,lin,0 4,lin,0 6,lin,0 8,lin,0 10,lin,0 13,back,-0.5236 22,io,-0.5236");
        Anims.k(b.torso.roll, "0,io,0 2,lin,0 4,lin,0 6,lin,0 8,lin,0 10,lin,0 13,back,0 22,io,0");
        Anims.k(b.torso.bend, "0,io,0 2,lin,0.3491 4,lin,0.3491 6,lin,0.3491 8,lin,0.3491 10,lin,0.3491 13,back,-0.0873 22,io,-0.0873");
        Anims.k(b.head.pitch, "0,io,0 2,lin,0.384 4,lin,0.384 6,lin,0.384 8,lin,0.384 10,lin,0.384 13,back,-0.0873 22,io,-0.0873");
        Anims.k(b.head.yaw, "0,io,0 2,lin,0 4,lin,0 6,lin,0 8,lin,0 10,lin,0 13,back,0 22,io,0");
    }

    static void a19(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 84;
        b.stopTick = 88;
        Anims.k(b.rightArm.pitch, "0,io,0 5,io,-1.2217 9,out,-1.6581 13,io,-1.2217 20,in,-1.2217 26,back,-1.6581 56,io,-1.6057 62,in,0.5236 68,back,-3.1416 84,io,-3.0892");
        Anims.k(b.rightArm.yaw, "0,io,0 5,io,-0.5236 9,out,-0.7854 13,io,0.1745 20,in,-0.6981 26,back,-0.1745 56,io,-0.1745 62,in,0 68,back,0 84,io,0");
        Anims.k(b.rightArm.roll, "0,io,0 5,io,0 9,out,0 13,io,0 20,in,0 26,back,0 56,io,0 62,in,0.4363 68,back,0.1047 84,io,0.1396");
        Anims.k(b.rightArm.bend, "0,io,-0 5,io,-1.3963 9,out,-0.6981 13,io,-1.3963 20,in,-1.5708 26,back,-0 56,io,-0 62,in,-1.7453 68,back,-0 84,io,-0.0873");
        Anims.k(b.leftArm.pitch, "0,io,0 5,io,-1.2217 9,out,-1.2217 13,io,-1.2217 20,in,-1.2217 26,back,0.2618 56,io,0.2618 62,in,-0.5236 68,back,0.4363 84,io,0.4363");
        Anims.k(b.leftArm.yaw, "0,io,0 5,io,0.5236 9,out,0.5236 13,io,0.5236 20,in,0.5236 26,back,0 56,io,0 62,in,0.3491 68,back,0 84,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 5,io,0 9,out,0 13,io,0 20,in,0 26,back,-0.6109 56,io,-0.6109 62,in,0 68,back,-0.5236 84,io,-0.5236");
        Anims.k(b.leftArm.bend, "0,io,-0 5,io,-1.3963 9,out,-1.3963 13,io,-1.3963 20,in,-1.3963 26,back,-1.9199 56,io,-1.9199 62,in,-1.7453 68,back,-1.2217 84,io,-1.2217");
        Anims.k(b.rightLeg.pitch, "0,io,0 5,io,-0.1396 9,out,-0.1396 13,io,-0.1396 20,in,-0.1396 26,back,-0.5236 56,io,-0.5236 62,in,-0.9599 68,back,-0.1745 84,io,-0.1745");
        Anims.k(b.rightLeg.yaw, "0,io,0 5,io,0 9,out,0 13,io,0 20,in,0 26,back,0 56,io,0 62,in,0 68,back,0 84,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 5,io,0.1047 9,out,0.1047 13,io,0.1047 20,in,0.1047 26,back,0.2094 56,io,0.2094 62,in,0.2443 68,back,0.2443 84,io,0.2443");
        Anims.k(b.rightLeg.bend, "0,io,0 5,io,0 9,out,0 13,io,0 20,in,0 26,back,0.5236 56,io,0.5236 62,in,1.4835 68,back,0 84,io,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 5,io,0.1396 9,out,0.1396 13,io,0.1396 20,in,0.1396 26,back,0.4363 56,io,0.4363 62,in,-0.6109 68,back,0.2618 84,io,0.2618");
        Anims.k(b.leftLeg.yaw, "0,io,0 5,io,0 9,out,0 13,io,0 20,in,0 26,back,0 56,io,0 62,in,0 68,back,0 84,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 5,io,-0.1047 9,out,-0.1047 13,io,-0.1047 20,in,-0.1047 26,back,-0.2094 56,io,-0.2094 62,in,-0.2443 68,back,-0.2443 84,io,-0.2443");
        Anims.k(b.leftLeg.bend, "0,io,0 5,io,0 9,out,0 13,io,0 20,in,0 26,back,0 56,io,0 62,in,1.2217 68,back,0 84,io,0");
        Anims.k(b.torso.pitch, "0,io,0 5,io,0 9,out,0 13,io,0 20,in,0 26,back,0 56,io,0 62,in,0 68,back,0 84,io,0");
        Anims.k(b.torso.yaw, "0,io,0 5,io,0 9,out,0 13,io,0 20,in,0 26,back,-0.6109 56,io,-0.576 62,in,0.5236 68,back,-0.3491 84,io,-0.3142");
        Anims.k(b.torso.roll, "0,io,0 5,io,0 9,out,0 13,io,0 20,in,0 26,back,0 56,io,0 62,in,0 68,back,0 84,io,0");
        Anims.k(b.torso.bend, "0,io,0 5,io,0.2094 9,out,0.2094 13,io,0.2094 20,in,0.2618 26,back,-0.1396 56,io,-0.0873 62,in,0.6109 68,back,-0.3142 84,io,-0.2094");
        Anims.k(b.head.pitch, "0,io,0 5,io,0.6109 9,out,0.6109 13,io,0.6109 20,in,0.6109 26,back,-0.0873 56,io,0 62,in,0.3491 68,back,-0.5236 84,io,-0.4363");
        Anims.k(b.head.yaw, "0,io,0 5,io,0.0873 9,out,0.0873 13,io,0.0873 20,in,0.0873 26,back,0 56,io,0 62,in,0 68,back,0 84,io,0");
        Anims.k(b.body.y, "0,io,0 5,io,0 9,out,0 13,io,0 20,in,0 26,back,-0.1 56,io,-0.1 62,in,-0.45 68,back,0.25 84,io,0");
    }

    static void a20(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 11;
        b.stopTick = 15;
        Anims.k(b.rightArm.pitch, "0,io,0 2,out,0.6109 5,exp,-3.0543 11,io,-2.9671");
        Anims.k(b.rightArm.yaw, "0,io,0 2,out,0 5,exp,-0.1745 11,io,-0.0873");
        Anims.k(b.rightArm.roll, "0,io,0 2,out,0.3491 5,exp,0 11,io,0.0873");
        Anims.k(b.rightArm.bend, "0,io,-0 2,out,-1.9199 5,exp,-0.5236 11,io,-0.3491");
        Anims.k(b.leftArm.pitch, "0,io,0 2,out,-1.2217 5,exp,0.5236 11,io,0.5236");
        Anims.k(b.leftArm.yaw, "0,io,0 2,out,0.5236 5,exp,0 11,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 2,out,0 5,exp,-0.5236 11,io,-0.5236");
        Anims.k(b.leftArm.bend, "0,io,-0 2,out,-1.9199 5,exp,-1.7453 11,io,-1.5708");
        Anims.k(b.rightLeg.pitch, "0,io,0 2,out,-0.9599 5,exp,0.0873 11,io,0");
        Anims.k(b.rightLeg.yaw, "0,io,0 2,out,0 5,exp,0 11,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 2,out,0.1745 5,exp,0.0873 11,io,0");
        Anims.k(b.rightLeg.bend, "0,io,0 2,out,1.4835 5,exp,0 11,io,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 2,out,-0.3491 5,exp,-1.0472 11,io,-0.5236");
        Anims.k(b.leftLeg.yaw, "0,io,0 2,out,0 5,exp,0 11,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 2,out,-0.1745 5,exp,-0.0873 11,io,-0.0873");
        Anims.k(b.leftLeg.bend, "0,io,0 2,out,1.0472 5,exp,1.5708 11,io,0.8727");
        Anims.k(b.torso.pitch, "0,io,0 2,out,0 5,exp,0 11,io,0");
        Anims.k(b.torso.yaw, "0,io,0 2,out,0.7854 5,exp,-0.6109 11,io,-0.4363");
        Anims.k(b.torso.roll, "0,io,0 2,out,0 5,exp,0 11,io,0");
        Anims.k(b.torso.bend, "0,io,0 2,out,0.6109 5,exp,-0.384 11,io,-0.2094");
        Anims.k(b.head.pitch, "0,io,0 2,out,0 5,exp,-0.5236 11,io,-0.3491");
        Anims.k(b.head.yaw, "0,io,0 2,out,0 5,exp,0 11,io,0");
        Anims.k(b.body.y, "0,io,0 2,out,-0.5 5,exp,0.55 11,io,0.1");
        Anims.k(b.body.yaw, "0,io,0 2,out,0 5,exp,-6.2832 11,io,-6.2832");
    }

    static void a21(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 10;
        b.stopTick = 14;
        Anims.k(b.rightArm.pitch, "0,io,0 3,out,0.1745 5,exp,-1.5359 10,io,-1.8326");
        Anims.k(b.rightArm.yaw, "0,io,0 3,out,0.5236 5,exp,-0.3142 10,io,-0.3142");
        Anims.k(b.rightArm.roll, "0,io,0 3,out,0.1745 5,exp,0 10,io,0");
        Anims.k(b.rightArm.bend, "0,io,-0 3,out,-1.4835 5,exp,-0 10,io,-0.4363");
        Anims.k(b.leftArm.pitch, "0,io,0 3,out,-0.6109 5,exp,-1.5359 10,io,-1.8326");
        Anims.k(b.leftArm.yaw, "0,io,0 3,out,1.1345 5,exp,0.3142 10,io,0.3142");
        Anims.k(b.leftArm.roll, "0,io,0 3,out,0 5,exp,0 10,io,0");
        Anims.k(b.leftArm.bend, "0,io,-0 3,out,-1.309 5,exp,-0 10,io,-0.4363");
        Anims.k(b.rightLeg.pitch, "0,io,0 3,out,0.4363 5,exp,0.6109 10,io,0.6109");
        Anims.k(b.rightLeg.yaw, "0,io,0 3,out,0 5,exp,0 10,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 3,out,0.1745 5,exp,0.1745 10,io,0.1745");
        Anims.k(b.rightLeg.bend, "0,io,0 3,out,0.6109 5,exp,0.2618 10,io,0.2618");
        Anims.k(b.leftLeg.pitch, "0,io,0 3,out,-0.6109 5,exp,-0.7854 10,io,-0.6109");
        Anims.k(b.leftLeg.yaw, "0,io,0 3,out,0 5,exp,0 10,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 3,out,-0.1745 5,exp,-0.1745 10,io,-0.1745");
        Anims.k(b.leftLeg.bend, "0,io,0 3,out,0.7854 5,exp,0.9599 10,io,0.6981");
        Anims.k(b.torso.pitch, "0,io,0 3,out,0 5,exp,0 10,io,0");
        Anims.k(b.torso.yaw, "0,io,0 3,out,0.9599 5,exp,0 10,io,0");
        Anims.k(b.torso.roll, "0,io,0 3,out,0 5,exp,0 10,io,0");
        Anims.k(b.torso.bend, "0,io,0 3,out,0.3491 5,exp,0.384 10,io,-0.1745");
        Anims.k(b.body.y, "0,io,0 3,out,-0.3 5,exp,-0.25 10,io,-0.2");
    }

    static void a22(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 10;
        b.stopTick = 14;
        Anims.k(b.rightArm.pitch, "0,io,0 2,out,0.3491 4,exp,-1.4835 10,io,-1.4835");
        Anims.k(b.rightArm.yaw, "0,io,0 2,out,0 4,exp,-0.6981 10,io,-0.6981");
        Anims.k(b.rightArm.roll, "0,io,0 2,out,0.2618 4,exp,0 10,io,0");
        Anims.k(b.rightArm.bend, "0,io,-0 2,out,-2.2689 4,exp,-2.4435 10,io,-2.4435");
        Anims.k(b.leftArm.pitch, "0,io,0 2,out,-1.3963 4,exp,1.1345 10,io,1.1345");
        Anims.k(b.leftArm.yaw, "0,io,0 2,out,0.3491 4,exp,0 10,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 2,out,0 4,exp,-0.3491 10,io,-0.3491");
        Anims.k(b.leftArm.bend, "0,io,-0 2,out,-0.5236 4,exp,-0.1745 10,io,-0.1745");
        Anims.k(b.rightLeg.pitch, "0,io,0 2,out,-0.3491 4,exp,-1.309 10,io,-1.309");
        Anims.k(b.rightLeg.yaw, "0,io,0 2,out,0 4,exp,0 10,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 2,out,0.1047 4,exp,0.0698 10,io,0.0698");
        Anims.k(b.rightLeg.bend, "0,io,0 2,out,1.0472 4,exp,1.2217 10,io,1.2217");
        Anims.k(b.leftLeg.pitch, "0,io,0 2,out,0.5236 4,exp,1.1345 10,io,1.1345");
        Anims.k(b.leftLeg.yaw, "0,io,0 2,out,0 4,exp,0 10,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 2,out,-0.1047 4,exp,-0.0698 10,io,-0.0698");
        Anims.k(b.leftLeg.bend, "0,io,0 2,out,1.0472 4,exp,0.3491 10,io,0.3491");
        Anims.k(b.torso.pitch, "0,io,0 2,out,0 4,exp,0 10,io,0");
        Anims.k(b.torso.yaw, "0,io,0 2,out,0.5236 4,exp,-0.9599 10,io,-0.9599");
        Anims.k(b.torso.roll, "0,io,0 2,out,0 4,exp,0 10,io,0");
        Anims.k(b.torso.bend, "0,io,0 2,out,0.5236 4,exp,0.733 10,io,0.6632");
        Anims.k(b.head.pitch, "0,io,0 2,out,0 4,exp,-0.3491 10,io,-0.3491");
        Anims.k(b.head.yaw, "0,io,0 2,out,0 4,exp,0 10,io,0");
        Anims.k(b.body.y, "0,io,0 2,out,-0.3 4,exp,-0.35 10,io,-0.35");
    }

    static void a23(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 24;
        b.stopTick = 28;
        Anims.k(b.rightArm.pitch, "0,io,0 3,out,0.3491 8,io,-3.4034 11,exp,-0.6109 20,io,-0.6109 24,io,0.1745");
        Anims.k(b.rightArm.yaw, "0,io,0 3,out,0 8,io,0 11,exp,-0.2094 20,io,-0.2094 24,io,0");
        Anims.k(b.rightArm.roll, "0,io,0 3,out,0.5236 8,io,-0.1396 11,exp,0 20,io,0 24,io,0.6981");
        Anims.k(b.rightArm.bend, "0,io,-0 3,out,-1.5708 8,io,-0.7854 11,exp,-0.1745 20,io,-0.1745 24,io,-0.5236");
        Anims.k(b.leftArm.pitch, "0,io,0 3,out,0.3491 8,io,-3.4034 11,exp,-0.6109 20,io,-0.6109 24,io,0.1745");
        Anims.k(b.leftArm.yaw, "0,io,0 3,out,0 8,io,0 11,exp,0.2094 20,io,0.2094 24,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 3,out,-0.5236 8,io,0.1396 11,exp,0 20,io,0 24,io,-0.6981");
        Anims.k(b.leftArm.bend, "0,io,-0 3,out,-1.5708 8,io,-0.7854 11,exp,-0.1745 20,io,-0.1745 24,io,-0.5236");
        Anims.k(b.rightLeg.pitch, "0,io,0 3,out,-0.9599 8,io,0.2618 11,exp,-1.309 20,io,-1.309 24,io,0");
        Anims.k(b.rightLeg.yaw, "0,io,0 3,out,0 8,io,0 11,exp,0 20,io,0 24,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 3,out,0.1396 8,io,0.1047 11,exp,0.2443 20,io,0.2443 24,io,0");
        Anims.k(b.rightLeg.bend, "0,io,0 3,out,1.5708 8,io,1.3963 11,exp,1.7453 20,io,1.7453 24,io,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 3,out,-0.9599 8,io,-0.3491 11,exp,0.1745 20,io,0.1745 24,io,0");
        Anims.k(b.leftLeg.yaw, "0,io,0 3,out,0 8,io,0 11,exp,0 20,io,0 24,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 3,out,-0.1396 8,io,-0.1047 11,exp,-0.2443 20,io,-0.2443 24,io,0");
        Anims.k(b.leftLeg.bend, "0,io,0 3,out,1.5708 8,io,1.0472 11,exp,1.8326 20,io,1.8326 24,io,0");
        Anims.k(b.torso.pitch, "0,io,0 3,out,0 8,io,0 11,exp,0 20,io,0 24,io,0");
        Anims.k(b.torso.yaw, "0,io,0 3,out,0 8,io,0 11,exp,0 20,io,0 24,io,0");
        Anims.k(b.torso.roll, "0,io,0 3,out,0 8,io,0 11,exp,0 20,io,0 24,io,0");
        Anims.k(b.torso.bend, "0,io,0 3,out,0.6981 8,io,-0.6109 11,exp,1.0472 20,io,0.9599 24,io,0.0873");
        Anims.k(b.head.pitch, "0,io,0 3,out,0 8,io,-0.4363 11,exp,0.1745 20,io,-0.2618 24,io,0");
        Anims.k(b.head.yaw, "0,io,0 3,out,0 8,io,0 11,exp,0 20,io,0 24,io,0");
        Anims.k(b.body.y, "0,io,0 3,out,-0.5 8,io,0.9 11,exp,-0.6 20,io,-0.6 24,io,0");
        Anims.k(b.body.yaw, "0,io,0 3,out,0 8,io,6.2832 11,exp,6.2832 20,io,6.2832 24,io,6.2832");
    }

    static void a24(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 32;
        b.stopTick = 36;
        Anims.k(b.rightArm.pitch, "0,io,0 2,exp,-3.1067 8,out,-3.1416 12,back,-3.7525 14,exp,-0.6632 18,exp,-0.5236 25,io,-0.4887 32,back,-3.0543");
        Anims.k(b.rightArm.yaw, "0,io,0 2,exp,0 8,out,0 12,back,0 14,exp,-0.1745 18,exp,-0.1047 25,io,-0.1047 32,back,0");
        Anims.k(b.rightArm.roll, "0,io,0 2,exp,0.1396 8,out,0.3142 12,back,-0.2443 14,exp,0.1047 18,exp,0.384 25,io,0.4189 32,back,0.3491");
        Anims.k(b.rightArm.bend, "0,io,-0 2,exp,-0 8,out,-0.0873 12,back,-0.6109 14,exp,-0 18,exp,-0 25,io,-0 32,back,-0.1745");
        Anims.k(b.leftArm.pitch, "0,io,0 2,exp,0.6109 8,out,0.1745 12,back,-3.7525 14,exp,-0.6632 18,exp,-0.5236 25,io,-0.4887 32,back,0.1396");
        Anims.k(b.leftArm.yaw, "0,io,0 2,exp,0 8,out,0 12,back,0 14,exp,0.1745 18,exp,0.1047 25,io,0.1047 32,back,0");
        Anims.k(b.leftArm.roll, "0,io,0 2,exp,-0.5236 8,out,-1.6581 12,back,0.2443 14,exp,-0.1047 18,exp,-0.384 25,io,-0.4189 32,back,-0.6981");
        Anims.k(b.leftArm.bend, "0,io,-0 2,exp,-1.6581 8,out,-0.3491 12,back,-0.6109 14,exp,-0 18,exp,-0 25,io,-0 32,back,-1.7453");
        Anims.k(b.rightLeg.pitch, "0,io,0 2,exp,-1.3963 8,out,-0.6981 12,back,0.6981 14,exp,-1.1345 18,exp,-1.2566 25,io,-1.2566 32,back,-0.1745");
        Anims.k(b.rightLeg.yaw, "0,io,0 2,exp,0 8,out,0 12,back,0 14,exp,0 18,exp,0 25,io,0 32,back,0");
        Anims.k(b.rightLeg.roll, "0,io,0 2,exp,0.1396 8,out,0.1745 12,back,0.2094 14,exp,0.2094 18,exp,0.3142 25,io,0.3142 32,back,0.2793");
        Anims.k(b.rightLeg.bend, "0,io,0 2,exp,1.9199 8,out,1.2217 12,back,1.6581 14,exp,0.7854 18,exp,1.8326 25,io,1.8326 32,back,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 2,exp,0.3491 8,out,0.2618 12,back,0.4363 14,exp,0.6109 18,exp,0.6632 25,io,0.6632 32,back,0.1745");
        Anims.k(b.leftLeg.yaw, "0,io,0 2,exp,0 8,out,0 12,back,0 14,exp,0 18,exp,0 25,io,0 32,back,0");
        Anims.k(b.leftLeg.roll, "0,io,0 2,exp,-0.1047 8,out,-0.1396 12,back,-0.2094 14,exp,-0.1745 18,exp,-0.2443 25,io,-0.2443 32,back,-0.2793");
        Anims.k(b.leftLeg.bend, "0,io,0 2,exp,0.1745 8,out,0.5236 12,back,1.8326 14,exp,1.2217 18,exp,1.7453 25,io,1.7453 32,back,0");
        Anims.k(b.torso.pitch, "0,io,0 2,exp,0 8,out,0 12,back,0 14,exp,0 18,exp,0 25,io,0 32,back,0");
        Anims.k(b.torso.yaw, "0,io,0 2,exp,0 8,out,0 12,back,0 14,exp,0 18,exp,0 25,io,0 32,back,0");
        Anims.k(b.torso.roll, "0,io,0 2,exp,0 8,out,0 12,back,0 14,exp,0 18,exp,0 25,io,0 32,back,0");
        Anims.k(b.torso.bend, "0,io,0 2,exp,-0.3142 8,out,-0.1745 12,back,-0.733 14,exp,1.2566 18,exp,1.0123 25,io,0.9599 32,back,-0.2094");
        Anims.k(b.head.pitch, "0,io,0 2,exp,-0.6109 8,out,-0.4363 12,back,-0.2618 14,exp,-0.6981 18,exp,-0.733 25,io,-0.6981 32,back,-0.3491");
        Anims.k(b.head.yaw, "0,io,0 2,exp,0 8,out,0 12,back,0 14,exp,0 18,exp,0 25,io,0 32,back,0");
        Anims.k(b.body.y, "0,io,0 2,exp,0.2 8,out,0.2 12,back,0.3 14,exp,0.1 18,exp,-0.6 25,io,-0.6 32,back,0");
        Anims.k(b.body.yaw, "0,io,0 2,exp,0 8,out,6.2832 12,back,6.2832 14,exp,6.2832 18,exp,6.2832 25,io,6.2832 32,back,6.2832");
    }

    static void a25(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 46;
        b.stopTick = 50;
        Anims.k(b.rightArm.pitch, "0,io,0 4,out,-1.4312 10,lin,-1.6057 16,lin,-1.7453 22,lin,-1.9548 23,exp,-2.4086 27,out,-2.1991 30,io,-2.4435 36,back,-2.618 46,io,-2.618");
        Anims.k(b.rightArm.yaw, "0,io,0 4,out,-0.2793 10,lin,-0.2443 16,lin,-0.2443 22,lin,-0.2443 23,exp,0 27,out,0 30,io,0 36,back,-0.733 46,io,-0.733");
        Anims.k(b.rightArm.roll, "0,io,0 4,out,0 10,lin,0 16,lin,0 22,lin,0 23,exp,0.1745 27,out,0.2443 30,io,0.2443 36,back,0 46,io,0");
        Anims.k(b.rightArm.bend, "0,io,-0 4,out,-0.1745 10,lin,-0 16,lin,-0 22,lin,-0 23,exp,-0 27,out,-0 30,io,-0.1745 36,back,-1.8326 46,io,-1.8326");
        Anims.k(b.leftArm.pitch, "0,io,0 4,out,-1.4312 10,lin,-1.6057 16,lin,-1.7453 22,lin,-1.9548 23,exp,-2.4086 27,out,-2.1991 30,io,-0.5236 36,back,0.0873 46,io,0.0873");
        Anims.k(b.leftArm.yaw, "0,io,0 4,out,0.2793 10,lin,0.2443 16,lin,0.2443 22,lin,0.2443 23,exp,0 27,out,0 30,io,0 36,back,0 46,io,0");
        Anims.k(b.leftArm.roll, "0,io,0 4,out,0 10,lin,0 16,lin,0 22,lin,0 23,exp,-0.1745 27,out,-0.2443 30,io,-0.5236 36,back,-0.733 46,io,-0.733");
        Anims.k(b.leftArm.bend, "0,io,-0 4,out,-0.1745 10,lin,-0 16,lin,-0 22,lin,-0 23,exp,-0 27,out,-0 30,io,-0.3491 36,back,-1.7453 46,io,-1.7453");
        Anims.k(b.rightLeg.pitch, "0,io,0 4,out,-0.7854 10,lin,-0.3491 16,lin,0.3491 22,lin,-0.3491 23,exp,-1.1519 27,out,-1.1868 30,io,-0.9599 36,back,-0.3142 46,io,-0.3142");
        Anims.k(b.rightLeg.yaw, "0,io,0 4,out,0 10,lin,0 16,lin,0 22,lin,0 23,exp,0 27,out,0 30,io,0 36,back,0 46,io,0");
        Anims.k(b.rightLeg.roll, "0,io,0 4,out,0.2793 10,lin,0.4189 16,lin,0.4189 22,lin,0.4189 23,exp,0.2094 27,out,0.2094 30,io,0.1745 36,back,0.1745 46,io,0.1745");
        Anims.k(b.rightLeg.bend, "0,io,0 4,out,0.9599 10,lin,0.6109 16,lin,0.6109 22,lin,0.6109 23,exp,0.9599 27,out,1.0123 30,io,0.7854 36,back,0.3491 46,io,0.3491");
        Anims.k(b.leftLeg.pitch, "0,io,0 4,out,0.6109 10,lin,0.1745 16,lin,-0.5236 22,lin,0.1745 23,exp,0.8727 27,out,0.9076 30,io,0.6981 36,back,0.1396 46,io,0.1396");
        Anims.k(b.leftLeg.yaw, "0,io,0 4,out,0 10,lin,0 16,lin,0 22,lin,0 23,exp,0 27,out,0 30,io,0 36,back,0 46,io,0");
        Anims.k(b.leftLeg.roll, "0,io,0 4,out,-0.2793 10,lin,-0.4189 16,lin,-0.4189 22,lin,-0.4189 23,exp,-0.1745 27,out,-0.1745 30,io,-0.1745 36,back,-0.1745 46,io,-0.1745");
        Anims.k(b.leftLeg.bend, "0,io,0 4,out,0.5236 10,lin,0.6109 16,lin,0.6109 22,lin,0.6109 23,exp,0.5236 27,out,0.5585 30,io,0.5236 36,back,0 46,io,0");
        Anims.k(b.torso.pitch, "0,io,0 4,out,0 10,lin,0 16,lin,0 22,lin,0 23,exp,0 27,out,0 30,io,0 36,back,0 46,io,0");
        Anims.k(b.torso.yaw, "0,io,0 4,out,0 10,lin,0 16,lin,0 22,lin,0 23,exp,0 27,out,0 30,io,0 36,back,0 46,io,0");
        Anims.k(b.torso.roll, "0,io,0 4,out,0 10,lin,0 16,lin,0 22,lin,0 23,exp,0 27,out,0 30,io,0 36,back,0 46,io,0");
        Anims.k(b.torso.bend, "0,io,0 4,out,0.6109 10,lin,-0.2094 16,lin,-0.3142 22,lin,-0.384 23,exp,1.0123 27,out,1.117 30,io,0.5236 36,back,-0.2094 46,io,-0.2094");
        Anims.k(b.head.pitch, "0,io,0 4,out,-0.4363 10,lin,-0.1745 16,lin,-0.2094 22,lin,-0.2618 23,exp,-0.6981 27,out,-0.7679 30,io,-0.5236 36,back,-0.4887 46,io,-0.4887");
        Anims.k(b.head.yaw, "0,io,0 4,out,0 10,lin,0 16,lin,0 22,lin,0 23,exp,0 27,out,0 30,io,0 36,back,0 46,io,0");
        Anims.k(b.body.y, "0,io,0 4,out,-0.3 10,lin,-0.25 16,lin,-0.25 22,lin,-0.2 23,exp,-0.38 27,out,-0.42 30,io,-0.2 36,back,0 46,io,0");
        Anims.k(b.body.yaw, "0,io,0 4,out,0 10,lin,6.2832 16,lin,12.5664 22,lin,18.8496 23,exp,18.8496 27,out,18.8496 30,io,18.8496 36,back,18.8496 46,io,18.8496");
    }

    static void a26(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 19;
        b.stopTick = 23;
        Anims.k(b.rightArm.pitch, "0,io,0 2,exp,-0.6109 4,out,-0.5236 7,back,-0.6109 13,lin,-0.6109 19,back,0");
        Anims.k(b.rightArm.yaw, "0,io,0 2,exp,-0.1396 4,out,-0.1396 7,back,-0.1396 13,lin,-0.1396 19,back,0");
        Anims.k(b.rightArm.roll, "0,io,0 2,exp,0.1047 4,out,0.1396 7,back,0.1047 13,lin,0.1047 19,back,0.1745");
        Anims.k(b.rightArm.bend, "0,io,-0 2,exp,-0 4,out,-0 7,back,-0 13,lin,-0 19,back,-0.1745");
        Anims.k(b.leftArm.pitch, "0,io,0 2,exp,0.5236 4,out,0.733 7,back,0.5236 13,lin,0.5236 19,back,0");
        Anims.k(b.leftArm.yaw, "0,io,0 2,exp,0 4,out,0 7,back,0 13,lin,0 19,back,0");
        Anims.k(b.leftArm.roll, "0,io,0 2,exp,-0.9599 4,out,-1.2217 7,back,-0.9599 13,lin,-0.9599 19,back,-0.1745");
        Anims.k(b.leftArm.bend, "0,io,-0 2,exp,-0.5236 4,out,-0.3491 7,back,-0.5236 13,lin,-0.5236 19,back,-0.1745");
        Anims.k(b.rightLeg.pitch, "0,io,-0.5236 2,exp,-1.3614 4,out,-1.501 7,back,-1.3614 13,lin,-1.3614 19,back,0");
        Anims.k(b.rightLeg.yaw, "0,io,0 2,exp,0 4,out,0 7,back,0 13,lin,0 19,back,0");
        Anims.k(b.rightLeg.roll, "0,io,0.1745 2,exp,0.2793 4,out,0.3142 7,back,0.2793 13,lin,0.2793 19,back,0.0698");
        Anims.k(b.rightLeg.bend, "0,io,0.6981 2,exp,1.885 4,out,2.1293 7,back,1.885 13,lin,1.885 19,back,0");
        Anims.k(b.leftLeg.pitch, "0,io,-0.5236 2,exp,0.6632 4,out,0.8029 7,back,0.6632 13,lin,0.6632 19,back,0");
        Anims.k(b.leftLeg.yaw, "0,io,0 2,exp,0 4,out,0 7,back,0 13,lin,0 19,back,0");
        Anims.k(b.leftLeg.roll, "0,io,-0.1745 2,exp,-0.2443 4,out,-0.2793 7,back,-0.2443 13,lin,-0.2443 19,back,-0.0698");
        Anims.k(b.leftLeg.bend, "0,io,0.6981 2,exp,1.885 4,out,2.1293 7,back,1.885 13,lin,1.885 19,back,0");
        Anims.k(b.torso.pitch, "0,io,0 2,exp,0 4,out,0 7,back,0 13,lin,0 19,back,0");
        Anims.k(b.torso.yaw, "0,io,0 2,exp,0 4,out,0 7,back,0 13,lin,0 19,back,0");
        Anims.k(b.torso.roll, "0,io,0 2,exp,0 4,out,0 7,back,0 13,lin,0 19,back,0");
        Anims.k(b.torso.bend, "0,io,0 2,exp,1.0472 4,out,1.2915 7,back,1.0123 13,lin,1.0123 19,back,0");
        Anims.k(b.head.pitch, "0,io,0 2,exp,-0.1396 4,out,-0.1396 7,back,-0.1396 13,lin,-0.1396 19,back,0");
        Anims.k(b.head.yaw, "0,io,0 2,exp,0 4,out,0 7,back,0 13,lin,0 19,back,0");
        Anims.k(b.body.y, "0,io,0 2,exp,-0.65 4,out,-0.8 7,back,-0.65 13,lin,-0.65 19,back,0");
    }

    static void a27(KeyframeAnimation.AnimationBuilder b) {
        b.endTick = 200;
        b.stopTick = 204;
        Anims.k(b.rightArm.pitch, "0,io,0 4,out,-3.1416 200,lin,-3.1416");
        Anims.k(b.rightArm.yaw, "0,io,0 4,out,0 200,lin,0");
        Anims.k(b.rightArm.roll, "0,io,0 4,out,0.1047 200,lin,0.1047");
        Anims.k(b.rightArm.bend, "0,io,-0 4,out,-0 200,lin,-0");
        Anims.k(b.leftArm.pitch, "0,io,0 4,out,0.2094 200,lin,0.2094");
        Anims.k(b.leftArm.yaw, "0,io,0 4,out,0 200,lin,0");
        Anims.k(b.leftArm.roll, "0,io,0 4,out,-0.1745 200,lin,-0.1745");
        Anims.k(b.leftArm.bend, "0,io,-0 4,out,-0 200,lin,-0");
        Anims.k(b.rightLeg.pitch, "0,io,0 4,out,0 200,lin,0");
        Anims.k(b.rightLeg.yaw, "0,io,0 4,out,0 200,lin,0");
        Anims.k(b.rightLeg.roll, "0,io,0 4,out,0.0524 200,lin,0.0524");
        Anims.k(b.rightLeg.bend, "0,io,0 4,out,0 200,lin,0");
        Anims.k(b.leftLeg.pitch, "0,io,0 4,out,0.1745 200,lin,0.1745");
        Anims.k(b.leftLeg.yaw, "0,io,0 4,out,0 200,lin,0");
        Anims.k(b.leftLeg.roll, "0,io,0 4,out,-0.0524 200,lin,-0.0524");
        Anims.k(b.leftLeg.bend, "0,io,0 4,out,0.2094 200,lin,0.2094");
        Anims.k(b.torso.pitch, "0,io,0 4,out,0 200,lin,0");
        Anims.k(b.torso.yaw, "0,io,0 4,out,0 200,lin,0");
        Anims.k(b.torso.roll, "0,io,0 4,out,0 200,lin,0");
        Anims.k(b.torso.bend, "0,io,0 4,out,0 200,lin,0");
    }
}
