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

import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Toolkit;

public class TestAwt {
    public static void main(String[] args) {
        Toolkit.getDefaultToolkit();
        if (!Boolean.getBoolean("java.awt.headless")) {
            if (GraphicsEnvironment.isHeadless()) {
                throw new AssertionError("GraphicsEnvironment.isHeadless() returned true");
            }
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            if (ge.isHeadlessInstance()) {
                throw new AssertionError("GraphicsEnvironment.isHeadlessInstance() returned true");
            }
            GraphicsDevice[] screens = ge.getScreenDevices();
            if (screens.length == 0) {
                throw new AssertionError("No screen devices detected");
            }
            if (ge.getDefaultScreenDevice() == null) {
                throw new AssertionError("Default screen device is null");
            }
        }
        System.out.println("success");
    }
}
