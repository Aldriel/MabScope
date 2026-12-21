/*
 * Copyright 2026 Maxime Ethier - Consultant en Bioinformatique/Biocomputing Consultant
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.bioinfo.mabscope.desktop.i18n;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import com.bioinfo.mabscope.desktop.FxThread;

import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.Tooltip;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Locale;

class ViewTranslatorTest {

    @BeforeAll
    static void startJavaFx() {
        FxThread.start();
    }

    @Test
    void tabTooltipsFollowTheLanguage() {
        I18n i18n = new I18n(Locale.ENGLISH);
        Tab tab = new Tab("tab.antibody");
        tab.setTooltip(new Tooltip("tip.tabHelp"));
        TabPane tabs = new TabPane(tab);

        FxThread.run(() -> new ViewTranslator(i18n).translate(tabs));
        assertEquals("Antibody", tab.getText());
        String english = tab.getTooltip().getText();

        i18n.setLocale(Locale.FRENCH);
        assertEquals("Anticorps", tab.getText());
        assertNotEquals(english, tab.getTooltip().getText());
    }

    @Test
    void nodesThatAreNotParentsAreLeftAsTheyAre() {
        I18n i18n = new I18n(Locale.ENGLISH);
        Label label = new Label("tab.antibody");
        VBox root = new VBox(label, new ImageView());

        FxThread.run(() -> new ViewTranslator(i18n).translate(root));
        assertEquals("Antibody", label.getText());
    }
}
