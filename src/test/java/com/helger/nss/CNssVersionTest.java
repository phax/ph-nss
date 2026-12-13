/*
 * Copyright (C) 2026 Philip Helger (www.helger.com)
 * philip[at]helger[dot]com
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.helger.nss;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Test;

/**
 * Test class for class {@link CNssVersion}.
 *
 * @author Philip Helger
 */
public final class CNssVersionTest
{
  @Test
  public void testBasic ()
  {
    assertNotNull (CNssVersion.BUILD_VERSION);
    assertNotEquals ("undefined", CNssVersion.BUILD_VERSION);
    assertFalse (CNssVersion.BUILD_VERSION.contains ("${"));
    assertNotNull (CNssVersion.BUILD_TIMESTAMP);
    assertNotEquals ("undefined", CNssVersion.BUILD_TIMESTAMP);
    assertFalse (CNssVersion.BUILD_TIMESTAMP.contains ("${"));
  }
}
