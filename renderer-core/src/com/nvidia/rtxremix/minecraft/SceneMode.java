/*
 * SPDX-FileCopyrightText: Copyright (c) 2026 NVIDIA CORPORATION & AFFILIATES. All rights reserved.
 * SPDX-License-Identifier: Apache-2.0
 */
package com.nvidia.rtxremix.minecraft;

/** Only the benchmark launcher supplies a recording path and a matching temporary RTX config. */
public enum SceneMode {
    PER_FRAME, GPU;

    public static final String REQUESTED = System.getProperty("rtxremix.benchmark.jfrPath", "").isBlank()
            ? null : System.getenv("RTXREMIX_SCENE_MODE");
    public static final SceneMode CURRENT = parse(REQUESTED);

    static SceneMode parse(String mode) {
        return switch (mode) {
            case null -> GPU;
            case "gpu" -> GPU;
            case "per-frame" -> PER_FRAME;
            default -> throw new IllegalArgumentException("Unknown RTXREMIX_SCENE_MODE: " + mode);
        };
    }

    public void verifyResidency(String resolved) {
        if (!Boolean.toString(this == GPU).equalsIgnoreCase(resolved)) {
            throw new IllegalStateException("Scene mode " + this + " conflicts with resolved "
                    + "rtx.gpuResidentScene=" + resolved + ". Check user.conf and startup overrides.");
        }
    }
}
