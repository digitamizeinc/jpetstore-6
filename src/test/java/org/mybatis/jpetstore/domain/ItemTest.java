/*
 *    Copyright 2010-2026 the original author or authors.
 *
 *    Licensed under the Apache License, Version 2.0 (the "License");
 *    you may not use this file except in compliance with the License.
 *    You may obtain a copy of the License at
 *
 *       https://www.apache.org/licenses/LICENSE-2.0
 *
 *    Unless required by applicable law or agreed to in writing, software
 *    distributed under the License is distributed on an "AS IS" BASIS,
 *    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *    See the License for the specific language governing permissions and
 *    limitations under the License.
 */
package org.mybatis.jpetstore.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

/**
 * The Class ItemTest.
 */
class ItemTest {

  /**
   * Back ordered item is not low stock.
   */
  @Test
  void zeroQuantityIsNotLowStock() {
    Item item = new Item();
    item.setQuantity(0);

    assertThat(item.isLowStock()).isFalse();
  }

  /**
   * One unit left is low stock.
   */
  @Test
  void oneUnitIsLowStock() {
    Item item = new Item();
    item.setQuantity(1);

    assertThat(item.isLowStock()).isTrue();
  }

  /**
   * Four units left is still low stock.
   */
  @Test
  void fourUnitsIsLowStock() {
    Item item = new Item();
    item.setQuantity(4);

    assertThat(item.isLowStock()).isTrue();
  }

  /**
   * Five units meets the threshold and is no longer low stock.
   */
  @Test
  void fiveUnitsIsNotLowStock() {
    Item item = new Item();
    item.setQuantity(5);

    assertThat(item.isLowStock()).isFalse();
  }

  /**
   * Six units is well stocked.
   */
  @Test
  void sixUnitsIsNotLowStock() {
    Item item = new Item();
    item.setQuantity(6);

    assertThat(item.isLowStock()).isFalse();
  }

}
