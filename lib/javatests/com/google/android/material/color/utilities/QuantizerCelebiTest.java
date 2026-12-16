/*
 * Copyright (C) 2026 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.google.android.material.color.utilities;

import static com.google.common.truth.Truth.assertThat;

import java.util.Map;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;

@RunWith(JUnit4.class)
public final class QuantizerCelebiTest {
  private static final int RED = 0xffff0000;
  private static final int GREEN = 0xff00ff00;
  private static final int BLUE = 0xff0000ff;
  private static final int BLACK = 0xff000000;
  private static final int WHITE = 0xffffffff;
  private static final int MAX_COLORS = 256;

  @Test
  public void quantize_1R() {
    Map<Integer, Integer> answer = QuantizerCelebi.quantize(new int[] {RED}, MAX_COLORS);

    assertThat(answer).containsExactly(RED, 1);
  }

  @Test
  public void quantize_1G() {
    Map<Integer, Integer> answer = QuantizerCelebi.quantize(new int[] {GREEN}, MAX_COLORS);

    assertThat(answer).containsExactly(GREEN, 1);
  }

  @Test
  public void quantize_1B() {
    Map<Integer, Integer> answer = QuantizerCelebi.quantize(new int[] {BLUE}, MAX_COLORS);

    assertThat(answer).containsExactly(BLUE, 1);
  }

  @Test
  public void quantize_5B() {
    Map<Integer, Integer> answer =
        QuantizerCelebi.quantize(new int[] {BLUE, BLUE, BLUE, BLUE, BLUE}, MAX_COLORS);

    assertThat(answer).containsExactly(BLUE, 5);
  }

  @Test
  public void quantize_1R1G1B() {
    Map<Integer, Integer> answer =
        QuantizerCelebi.quantize(new int[] {RED, GREEN, BLUE}, MAX_COLORS);

    assertThat(answer).containsExactly(RED, 1, GREEN, 1, BLUE, 1);
  }

  @Test
  public void quantize_2R3G() {
    Map<Integer, Integer> answer =
        QuantizerCelebi.quantize(new int[] {RED, RED, GREEN, GREEN, GREEN}, MAX_COLORS);

    assertThat(answer).containsExactly(RED, 2, GREEN, 3);
  }

  /**
   * Regression test for b/586564515.
   */
  @Test
  public void quantize_blackAndWhiteCheckerboard_keepsBothColors() {
    int[] pixels = new int[256];
    for (int i = 0; i < pixels.length; i++) {
      pixels[i] = (i % 16 + i / 16) % 2 == 0 ? BLACK : WHITE;
    }

    Map<Integer, Integer> answer = QuantizerCelebi.quantize(pixels, 128);

    assertThat(answer).containsExactly(BLACK, 128, WHITE, 128);
  }

  @Test
  public void quantize_nonOpaquePixel_ignoresAlpha() {
    Map<Integer, Integer> answer = QuantizerCelebi.quantize(new int[] {0x00ff0000}, 128);

    assertThat(answer).containsExactly(RED, 1);
  }
}
